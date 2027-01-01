-- =====================================================================
-- EcoCycle - data contoh untuk latihan dan demonstrasi
--
-- Dijalankan melalui tombol "Isi data contoh" di halaman Beranda, yang
-- hanya muncul ketika database masih kosong. Semua nomor HP fiktif.
-- Tanggal dihitung mundur dari hari ini agar grafik selalu terisi.
-- =====================================================================

INSERT INTO nasabah (nama, no_hp, alamat, tanggal_daftar) VALUES
    ('Ilham Firmansyah', '081200000001', 'Kabupaten Tangerang, Banten', CURRENT_DATE - 160),
    ('Siti Aminah',      '081200000002', 'Jl. Kenanga No. 4',           CURRENT_DATE - 155),
    ('Andi Pratama',     '081200000003', 'Jl. Anggrek No. 21',          CURRENT_DATE - 130),
    ('Dewi Lestari',     '081200000004', 'Jl. Mawar No. 8',             CURRENT_DATE - 95),
    ('Rudi Hartono',     '081200000005', 'Perum Asri Blok C2',          CURRENT_DATE - 60),
    ('Maya Sari',        NULL,           'Jl. Flamboyan No. 17',        CURRENT_DATE - 20);

-- VALUES dipakai sebagai tabel sementara, lalu JOIN mencari id-nya
INSERT INTO setoran
    (nasabah_id, jenis_sampah_id, berat, harga_per_kg, status, tanggal, tanggal_proses)
SELECT n.id, j.id, d.berat, j.harga_per_kg, d.status,
       LOCALTIMESTAMP - d.hari * INTERVAL '1 day' - d.menit * INTERVAL '1 minute',
       CASE WHEN d.status = 'SELESAI'
            -- LEAST mencegah waktu proses setoran hari ini melewati sekarang
            THEN LEAST(LOCALTIMESTAMP,
                       LOCALTIMESTAMP - d.hari * INTERVAL '1 day' + INTERVAL '2 hours')
       END
FROM (VALUES
    ('Ilham Firmansyah', 'KERTAS',    'Kardus',                          14.50, 'SELESAI',  150, 0),
    ('Siti Aminah',      'BOTOL_PET', 'Bening',                           6.25, 'SELESAI',  148, 0),
    ('Ilham Firmansyah', 'PLASTIK',   'HDPE - Botol Sampo, Jeriken',      8.00, 'SELESAI',  122, 0),
    ('Andi Pratama',     'KERTAS',    'Koran',                           11.75, 'SELESAI',  118, 0),
    ('Siti Aminah',      'BOTOL_PET', 'Biru Muda',                        9.50, 'SELESAI',  112, 0),
    ('Andi Pratama',     'PLASTIK',   'Plastik Campur',                  15.00, 'SELESAI',   92, 0),
    ('Dewi Lestari',     'KERTAS',    'HVS / Kertas Putih',              10.00, 'SELESAI',   88, 0),
    ('Ilham Firmansyah', 'BOTOL_PET', 'Bening',                           7.20, 'SELESAI',   84, 0),
    ('Dewi Lestari',     'PLASTIK',   'PP - Gelas Plastik, Tutup Botol',  6.40, 'SELESAI',   61, 0),
    ('Siti Aminah',      'KERTAS',    'Buku Bekas',                      18.00, 'SELESAI',   57, 0),
    ('Rudi Hartono',     'BOTOL_PET', 'Hijau',                           12.30, 'SELESAI',   52, 0),
    ('Ilham Firmansyah', 'KERTAS',    'Kardus',                          22.00, 'SELESAI',   33, 0),
    ('Rudi Hartono',     'PLASTIK',   'HDPE - Botol Sampo, Jeriken',      9.10, 'SELESAI',   27, 0),
    ('Andi Pratama',     'BOTOL_PET', 'Bening',                          10.50, 'SELESAI',   24, 0),
    ('Maya Sari',        'KERTAS',    'Majalah',                          7.80, 'SELESAI',   15, 0),
    ('Dewi Lestari',     'BOTOL_PET', 'Campur',                          13.00, 'SELESAI',    9, 0),
    ('Siti Aminah',      'PLASTIK',   'PP - Gelas Plastik, Tutup Botol',  5.60, 'SELESAI',    0, 50),
    ('Ilham Firmansyah', 'KERTAS',    'Kardus',                          16.40, 'MENUNGGU',   0, 40),
    ('Maya Sari',        'BOTOL_PET', 'Bening',                           8.75, 'MENUNGGU',   0, 30),
    ('Rudi Hartono',     'PLASTIK',   'LDPE - Kantong Plastik',           3.20, 'MENUNGGU',   0, 20),
    ('Dewi Lestari',     'KERTAS',    'HVS / Kertas Putih',               6.00, 'MENUNGGU',   0, 10)
) AS d (nama, kategori, jenis, berat, status, hari, menit)
JOIN nasabah n      ON n.nama = d.nama
JOIN jenis_sampah j ON j.kategori = d.kategori AND j.nama = d.jenis;

INSERT INTO penarikan (nasabah_id, jumlah, keterangan, tanggal)
SELECT n.id, d.jumlah, d.keterangan, LOCALTIMESTAMP - d.hari * INTERVAL '1 day'
FROM (VALUES
    ('Ilham Firmansyah', 50000, 'Ditarik tunai',         70),
    ('Siti Aminah',      40000, 'Bayar iuran lingkungan', 45),
    ('Andi Pratama',     25000, 'Ditarik tunai',         12)
) AS d (nama, jumlah, keterangan, hari)
JOIN nasabah n ON n.nama = d.nama;

INSERT INTO penjemputan (nasabah_id, tanggal_jemput, jam, alamat, catatan, status)
SELECT n.id, CURRENT_DATE + d.hari, d.jam::TIME, n.alamat, d.catatan, d.status
FROM (VALUES
    ('Andi Pratama',     -6, '09:00', 'Kardus dua ikat',           'SELESAI'),
    ('Maya Sari',         0, '15:30', 'Hubungi sebelum berangkat', 'DIJADWALKAN'),
    ('Ilham Firmansyah',  1, '09:00', NULL,                        'DIJADWALKAN'),
    ('Rudi Hartono',      3, '13:00', 'Plastik sekitar 10 kg',     'DIJADWALKAN')
) AS d (nama, hari, jam, catatan, status)
JOIN nasabah n ON n.nama = d.nama;
