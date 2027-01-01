package model;

import java.math.BigDecimal;

import exception.ValidasiException;

// Satu pilihan pada katalog, misalnya "Kardus" di kategori Kertas.
// Pada Pertemuan 12 katalog ditulis di kode. Sekarang disimpan di database,
// sehingga harga dapat diubah dari aplikasi.
public class JenisSampah {

    private final int id;
    private final KategoriSampah kategori;
    private final String nama;
    private final BigDecimal hargaPerKg;
    private final boolean aktif;  // Jenis nonaktif tidak muncul di form setoran

    public JenisSampah(int id, KategoriSampah kategori, String nama,
                       BigDecimal hargaPerKg, boolean aktif) {

        if (kategori == null) {
            throw new ValidasiException("Pilih kategori sampah.");
        }

        if (nama == null || nama.isBlank()) {
            throw new ValidasiException("Nama jenis sampah tidak boleh kosong.");
        }

        if (nama.trim().length() > 60) {
            throw new ValidasiException("Nama jenis sampah maksimal 60 karakter.");
        }

        this.id = id;
        this.kategori = kategori;
        this.nama = nama.trim().replaceAll("\\s+", " ");
        this.hargaPerKg = SetoranSampah.periksaHarga(hargaPerKg);
        this.aktif = aktif;
    }

    public int getId() {
        return id;
    }

    public KategoriSampah getKategori() {
        return kategori;
    }

    public String getNama() {
        return nama;
    }

    public BigDecimal getHargaPerKg() {
        return hargaPerKg;
    }

    public boolean isAktif() {
        return aktif;
    }

    @Override
    public boolean equals(Object objek) {
        return this == objek
            || objek instanceof JenisSampah lain && id != 0 && id == lain.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return nama;
    }
}
