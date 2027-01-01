-- =====================================================================
-- EcoCycle - struktur database PostgreSQL
--
-- File ini dijalankan otomatis setiap aplikasi terhubung ke database.
-- Aman dijalankan berulang kali: tabel yang sudah ada tidak dibuat ulang
-- dan datanya tidak terhapus (IF NOT EXISTS / OR REPLACE).
-- File ini juga dapat dijalankan sendiri melalui Query Tool di pgAdmin.
-- =====================================================================

-- 1. Nasabah bank sampah
CREATE TABLE IF NOT EXISTS nasabah (
    id             INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nama           VARCHAR(100) NOT NULL CHECK (btrim(nama) <> ''),
    no_hp          VARCHAR(20),
    alamat         VARCHAR(255),
    tanggal_daftar DATE NOT NULL DEFAULT CURRENT_DATE
);

-- Nama tidak boleh kembar. LOWER membuat "Andi" dan "andi" dianggap sama.
CREATE UNIQUE INDEX IF NOT EXISTS nasabah_nama_unik ON nasabah (LOWER(nama));

-- 2. Katalog jenis sampah beserta harga acuannya
CREATE TABLE IF NOT EXISTS jenis_sampah (
    id           INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    kategori     VARCHAR(10) NOT NULL
                 CHECK (kategori IN ('KERTAS', 'PLASTIK', 'BOTOL_PET')),
    nama         VARCHAR(60) NOT NULL CHECK (btrim(nama) <> ''),
    harga_per_kg NUMERIC(9, 0) NOT NULL CHECK (harga_per_kg >= 0),
    aktif        BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE UNIQUE INDEX IF NOT EXISTS jenis_sampah_nama_unik
    ON jenis_sampah (kategori, LOWER(nama));

-- 3. Setoran sampah
--    harga_per_kg disalin dari katalog, sehingga nilai setoran lama tidak
--    ikut berubah ketika harga di katalog diganti.
--    nilai dihitung sendiri oleh PostgreSQL (kolom GENERATED).
CREATE TABLE IF NOT EXISTS setoran (
    id              INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nasabah_id      INTEGER NOT NULL REFERENCES nasabah (id),
    jenis_sampah_id INTEGER NOT NULL REFERENCES jenis_sampah (id),
    berat           NUMERIC(8, 2) NOT NULL CHECK (berat > 0),
    harga_per_kg    NUMERIC(9, 0) NOT NULL CHECK (harga_per_kg >= 0),
    nilai           NUMERIC(18, 0) GENERATED ALWAYS AS
                    (ROUND(berat * harga_per_kg)) STORED,
    status          VARCHAR(10) NOT NULL DEFAULT 'MENUNGGU'
                    CHECK (status IN ('MENUNGGU', 'SELESAI')),
    tanggal         TIMESTAMP NOT NULL DEFAULT LOCALTIMESTAMP,
    tanggal_proses  TIMESTAMP,

    -- Tanggal proses wajib ada hanya jika setoran sudah selesai
    CHECK ((status = 'SELESAI') = (tanggal_proses IS NOT NULL))
);

CREATE INDEX IF NOT EXISTS setoran_nasabah_idx ON setoran (nasabah_id);
CREATE INDEX IF NOT EXISTS setoran_jenis_idx   ON setoran (jenis_sampah_id);
CREATE INDEX IF NOT EXISTS setoran_tanggal_idx ON setoran (tanggal);

-- 4. Penarikan saldo oleh nasabah
CREATE TABLE IF NOT EXISTS penarikan (
    id         INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nasabah_id INTEGER NOT NULL REFERENCES nasabah (id),
    jumlah     NUMERIC(18, 0) NOT NULL CHECK (jumlah > 0),
    keterangan VARCHAR(100),
    tanggal    TIMESTAMP NOT NULL DEFAULT LOCALTIMESTAMP
);

CREATE INDEX IF NOT EXISTS penarikan_nasabah_idx ON penarikan (nasabah_id);

-- 5. Jadwal penjemputan sampah ke rumah nasabah
CREATE TABLE IF NOT EXISTS penjemputan (
    id             INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nasabah_id     INTEGER NOT NULL REFERENCES nasabah (id),
    tanggal_jemput DATE NOT NULL,
    jam            TIME NOT NULL,
    alamat         VARCHAR(255) NOT NULL CHECK (btrim(alamat) <> ''),
    catatan        VARCHAR(150),
    status         VARCHAR(12) NOT NULL DEFAULT 'DIJADWALKAN'
                   CHECK (status IN ('DIJADWALKAN', 'SELESAI', 'DIBATALKAN'))
);

CREATE INDEX IF NOT EXISTS penjemputan_nasabah_idx ON penjemputan (nasabah_id);

-- 6. View saldo: saldo = total setoran - total penarikan.
--    Saldo tidak disimpan sebagai kolom karena selalu dapat dihitung,
--    sehingga tidak mungkin berbeda dengan data transaksinya.
CREATE OR REPLACE VIEW v_saldo_nasabah AS
SELECT n.id AS nasabah_id,
       COALESCE(s.jumlah, 0)                         AS jumlah_setoran,
       COALESCE(s.total, 0)                          AS total_setoran,
       COALESCE(p.total, 0)                          AS total_penarikan,
       COALESCE(s.total, 0) - COALESCE(p.total, 0)   AS saldo
FROM nasabah n
LEFT JOIN (
    SELECT nasabah_id, COUNT(*) AS jumlah, SUM(nilai) AS total
    FROM setoran
    GROUP BY nasabah_id
) s ON s.nasabah_id = n.id
LEFT JOIN (
    SELECT nasabah_id, SUM(jumlah) AS total
    FROM penarikan
    GROUP BY nasabah_id
) p ON p.nasabah_id = n.id;

-- 7. View riwayat: setoran (uang masuk) dan penarikan (uang keluar)
--    digabung dengan UNION ALL. SUM(...) OVER menghitung saldo berjalan.
CREATE OR REPLACE VIEW v_riwayat_saldo AS
SELECT nasabah_id, tanggal, keterangan, masuk, keluar,
       SUM(masuk - keluar) OVER (
           PARTITION BY nasabah_id
           ORDER BY tanggal, urutan, id
           ROWS UNBOUNDED PRECEDING
       ) AS saldo_berjalan,
       urutan, id
FROM (
    SELECT s.nasabah_id, s.tanggal,
           'Setoran ' || j.nama AS keterangan,
           s.nilai AS masuk, 0::NUMERIC AS keluar,
           1 AS urutan, s.id
    FROM setoran s
    JOIN jenis_sampah j ON j.id = s.jenis_sampah_id

    UNION ALL

    SELECT p.nasabah_id, p.tanggal,
           COALESCE(p.keterangan, 'Penarikan saldo'),
           0::NUMERIC, p.jumlah,
           2, p.id
    FROM penarikan p
) transaksi;

-- 8. Isi awal katalog, hanya jika katalog masih kosong.
--    Harga hanya contoh, sesuaikan dengan harga bank sampah setempat.
INSERT INTO jenis_sampah (kategori, nama, harga_per_kg)
SELECT awal.kategori, awal.nama, awal.harga
FROM (VALUES
    ('KERTAS',    'HVS / Kertas Putih',              2500),
    ('KERTAS',    'Kardus',                          2000),
    ('KERTAS',    'Koran',                           2500),
    ('KERTAS',    'Majalah',                         1500),
    ('KERTAS',    'Buku Bekas',                      1800),
    ('KERTAS',    'Duplex (Kotak Kemasan)',           800),
    ('KERTAS',    'Kertas Campur',                   1000),
    ('PLASTIK',   'HDPE - Botol Sampo, Jeriken',     3500),
    ('PLASTIK',   'PVC - Pipa, Talang',              1000),
    ('PLASTIK',   'LDPE - Kantong Plastik',          1000),
    ('PLASTIK',   'PP - Gelas Plastik, Tutup Botol', 3000),
    ('PLASTIK',   'PS - Styrofoam, Sendok Plastik',   500),
    ('PLASTIK',   'Plastik Campur',                  1200),
    ('BOTOL_PET', 'Bening',                          5000),
    ('BOTOL_PET', 'Biru Muda',                       4000),
    ('BOTOL_PET', 'Hijau',                           3000),
    ('BOTOL_PET', 'Warna Lain',                      2000),
    ('BOTOL_PET', 'Campur',                          2500)
) AS awal (kategori, nama, harga)
WHERE NOT EXISTS (SELECT 1 FROM jenis_sampah);
