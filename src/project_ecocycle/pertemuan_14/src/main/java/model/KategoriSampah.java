package model;

// Tiga kategori sampah yang diterima. Setiap kategori memiliki class
// setorannya sendiri (lihat SetoranSampah.buat()).
// Nama konstanta sama dengan nilai yang disimpan di PostgreSQL.
public enum KategoriSampah {

    KERTAS("Kertas"),
    PLASTIK("Plastik"),
    BOTOL_PET("Botol PET");

    private final String label;

    KategoriSampah(String label) {
        this.label = label;
    }

    // ComboBox memakai toString() untuk teks yang ditampilkan
    @Override
    public String toString() {
        return label;
    }
}
