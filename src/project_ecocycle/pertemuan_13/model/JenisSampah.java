package project_ecocycle.pertemuan_13.model;

// Satu pilihan pada katalog, misalnya "Kardus" di kategori Kertas
public class JenisSampah {

    private static final long HARGA_MAKSIMAL = 10_000_000;

    private final KategoriSampah kategori;
    private String nama;
    private long hargaPerKg;
    private boolean aktif;  // Jenis nonaktif tidak muncul di form setoran

    public JenisSampah(KategoriSampah kategori, String nama,
                       long hargaPerKg, boolean aktif) {

        if (kategori == null) {
            throw new IllegalArgumentException("Pilih kategori sampah.");
        }

        this.kategori = kategori;
        ubah(nama, hargaPerKg, aktif);
    }

    // Semua nilai diperiksa lebih dulu, baru disimpan. Dengan begitu, data
    // lama tetap utuh jika salah satu nilainya ditolak.
    public final void ubah(String nama, long hargaPerKg, boolean aktif) {

        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama jenis sampah tidak boleh kosong.");
        }

        if (nama.trim().length() > 60) {
            throw new IllegalArgumentException("Nama jenis sampah maksimal 60 karakter.");
        }

        this.hargaPerKg = periksaHarga(hargaPerKg);
        this.nama = nama.trim().replaceAll("\\s+", " ");
        this.aktif = aktif;
    }

    // Dipakai juga oleh SetoranSampah, karena aturannya sama
    static long periksaHarga(long harga) {

        if (harga < 0) {
            throw new IllegalArgumentException("Harga per kilogram tidak boleh negatif.");
        }

        if (harga > HARGA_MAKSIMAL) {
            throw new IllegalArgumentException("Harga per kilogram maksimal Rp10.000.000.");
        }

        return harga;
    }

    public KategoriSampah getKategori() {
        return kategori;
    }

    public String getNama() {
        return nama;
    }

    public long getHargaPerKg() {
        return hargaPerKg;
    }

    public boolean isAktif() {
        return aktif;
    }

    @Override
    public String toString() {
        return nama;
    }
}
