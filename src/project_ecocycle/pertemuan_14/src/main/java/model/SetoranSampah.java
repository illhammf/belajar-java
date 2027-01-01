package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import exception.ValidasiException;

// Class induk semua setoran.
// abstract berarti class ini tidak dapat dibuat objeknya secara langsung.
// Yang dibuat adalah turunannya: SetoranKertas, SetoranPlastik, SetoranBotolPET.
public abstract class SetoranSampah implements DapatDidaurUlang {

    private static final BigDecimal BERAT_MAKSIMAL = new BigDecimal("10000");
    private static final BigDecimal HARGA_MAKSIMAL = new BigDecimal("10000000");

    private final int id;
    private final Nasabah nasabah;
    private final JenisSampah jenis;

    // BigDecimal dipakai karena double tidak dapat menyimpan semua angka
    // desimal dengan tepat, sedangkan perhitungan uang harus tepat.
    private final BigDecimal berat;
    private final BigDecimal hargaPerKg;

    private StatusSetoran status = StatusSetoran.MENUNGGU;
    private LocalDateTime tanggal;

    protected SetoranSampah(int id, Nasabah nasabah, JenisSampah jenis,
                            BigDecimal berat, BigDecimal hargaPerKg) {

        if (nasabah == null) {
            throw new ValidasiException("Pilih nasabah terlebih dahulu.");
        }

        this.id = id;
        this.nasabah = nasabah;
        this.jenis = jenis;
        this.berat = periksaBerat(berat);
        this.hargaPerKg = periksaHarga(hargaPerKg);
    }

    // Membuat objek sesuai kategori jenis sampahnya (factory method).
    // Class lain cukup memanggil method ini tanpa memilih turunannya sendiri.
    public static SetoranSampah buat(int id, Nasabah nasabah, JenisSampah jenis,
                                     BigDecimal berat, BigDecimal hargaPerKg) {

        if (jenis == null) {
            throw new ValidasiException("Pilih jenis sampah terlebih dahulu.");
        }

        return switch (jenis.getKategori()) {
            case KERTAS -> new SetoranKertas(id, nasabah, jenis, berat, hargaPerKg);
            case PLASTIK -> new SetoranPlastik(id, nasabah, jenis, berat, hargaPerKg);
            case BOTOL_PET -> new SetoranBotolPET(id, nasabah, jenis, berat, hargaPerKg);
        };
    }

    private static BigDecimal periksaBerat(BigDecimal berat) {

        // signum() bernilai 1 jika positif, 0 jika nol, dan -1 jika negatif
        if (berat == null || berat.signum() <= 0) {
            throw new ValidasiException("Berat sampah harus lebih dari 0.");
        }

        if (berat.compareTo(BERAT_MAKSIMAL) > 0) {
            throw new ValidasiException("Berat sampah maksimal 10.000 kg per setoran.");
        }

        return berat;
    }

    static BigDecimal periksaHarga(BigDecimal harga) {

        if (harga == null || harga.signum() < 0) {
            throw new ValidasiException("Harga per kilogram tidak boleh negatif.");
        }

        if (harga.compareTo(HARGA_MAKSIMAL) > 0) {
            throw new ValidasiException("Harga per kilogram maksimal Rp10.000.000.");
        }

        return harga;
    }

    // Dipakai repository untuk melengkapi data yang dibaca dari database
    public SetoranSampah denganStatus(StatusSetoran status, LocalDateTime tanggal) {
        this.status = status;
        this.tanggal = tanggal;
        return this;
    }

    // Dibulatkan ke rupiah terdekat, sama seperti kolom nilai di database
    public BigDecimal hitungNilaiSetoran() {
        return berat.multiply(hargaPerKg).setScale(0, RoundingMode.HALF_UP);
    }

    // Setiap turunan menjelaskan sendiri rincian jenisnya (polymorphism)
    public abstract String getRincian();

    public int getId() {
        return id;
    }

    public Nasabah getNasabah() {
        return nasabah;
    }

    public JenisSampah getJenis() {
        return jenis;
    }

    public KategoriSampah getKategori() {
        return jenis.getKategori();
    }

    public BigDecimal getBerat() {
        return berat;
    }

    public BigDecimal getHargaPerKg() {
        return hargaPerKg;
    }

    public StatusSetoran getStatus() {
        return status;
    }

    public LocalDateTime getTanggal() {
        return tanggal;
    }

    public boolean isMenunggu() {
        return status == StatusSetoran.MENUNGGU;
    }
}
