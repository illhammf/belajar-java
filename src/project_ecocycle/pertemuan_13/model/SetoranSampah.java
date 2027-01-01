package project_ecocycle.pertemuan_13.model;

import java.time.LocalDateTime;

// Class induk semua setoran.
// abstract berarti class ini tidak dapat dibuat objeknya secara langsung.
// Yang dibuat adalah turunannya: SetoranKertas, SetoranPlastik, SetoranBotolPET.
public abstract class SetoranSampah implements DapatDidaurUlang {

    private static final double BERAT_MAKSIMAL = 10_000;

    private final Nasabah nasabah;
    private final LocalDateTime tanggal;

    private JenisSampah jenis;
    private double berat;
    private long hargaPerKg;  // Rupiah selalu bilangan bulat, jadi memakai long
    private boolean selesaiDiproses;

    protected SetoranSampah(Nasabah nasabah, JenisSampah jenis, double berat,
                            long hargaPerKg, LocalDateTime tanggal) {

        if (nasabah == null) {
            throw new IllegalArgumentException("Pilih nasabah terlebih dahulu.");
        }

        this.nasabah = nasabah;
        this.tanggal = tanggal;
        this.jenis = jenis;
        ubah(jenis, berat, hargaPerKg);
    }

    // Membuat objek sesuai kategori jenis sampahnya (factory method).
    // Class lain cukup memanggil method ini tanpa memilih turunannya sendiri.
    public static SetoranSampah buat(Nasabah nasabah, JenisSampah jenis,
                                     double berat, long harga, LocalDateTime tanggal) {

        if (jenis == null) {
            throw new IllegalArgumentException("Pilih jenis sampah terlebih dahulu.");
        }

        return switch (jenis.getKategori()) {
            case KERTAS -> new SetoranKertas(nasabah, jenis, berat, harga, tanggal);
            case PLASTIK -> new SetoranPlastik(nasabah, jenis, berat, harga, tanggal);
            case BOTOL_PET -> new SetoranBotolPET(nasabah, jenis, berat, harga, tanggal);
        };
    }

    // Kategori tidak dapat diganti, karena kategori menentukan class objeknya.
    // Semua nilai diperiksa dulu sebelum ada yang disimpan.
    public final void ubah(JenisSampah jenis, double berat, long hargaPerKg) {

        if (jenis == null) {
            throw new IllegalArgumentException("Pilih jenis sampah terlebih dahulu.");
        }

        if (jenis.getKategori() != this.jenis.getKategori()) {
            throw new IllegalArgumentException("Kategori setoran tidak dapat diganti.");
        }

        // isFinite() menolak nilai khusus seperti NaN dan Infinity
        if (!Double.isFinite(berat) || berat <= 0) {
            throw new IllegalArgumentException("Berat sampah harus lebih dari 0.");
        }

        if (berat > BERAT_MAKSIMAL) {
            throw new IllegalArgumentException(
                "Berat sampah maksimal 10.000 kg per setoran."
            );
        }

        this.hargaPerKg = JenisSampah.periksaHarga(hargaPerKg);
        this.jenis = jenis;
        this.berat = berat;
    }

    public void tandaiSelesai() {
        selesaiDiproses = true;
    }

    public long hitungNilaiSetoran() {
        return hitungNilai(berat, hargaPerKg);
    }

    // Dibulatkan ke rupiah terdekat. Form setoran memakai method yang sama,
    // sehingga nilai di timbangan selalu sama dengan nilai yang disimpan.
    public static long hitungNilai(double berat, long hargaPerKg) {
        return Math.round(berat * hargaPerKg);
    }

    // Setiap turunan menjelaskan sendiri rincian jenisnya (polymorphism)
    public abstract String getRincian();

    public Nasabah getNasabah() {
        return nasabah;
    }

    public JenisSampah getJenis() {
        return jenis;
    }

    public KategoriSampah getKategori() {
        return jenis.getKategori();
    }

    public double getBerat() {
        return berat;
    }

    public long getHargaPerKg() {
        return hargaPerKg;
    }

    public LocalDateTime getTanggal() {
        return tanggal;
    }

    public boolean isMenunggu() {
        return !selesaiDiproses;
    }

    public String getStatus() {
        return selesaiDiproses ? "Selesai" : "Menunggu";
    }
}
