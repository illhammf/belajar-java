package project_ecocycle.pertemuan_13.model;

// Tiga kategori sampah yang diterima bank sampah.
// Pada Pertemuan 12 kategori ditulis sebagai String. enum membatasi pilihannya,
// sehingga kategori yang salah ketik sudah ditolak saat kompilasi.
public enum KategoriSampah {

    KERTAS("Kertas"),
    PLASTIK("Plastik"),
    BOTOL_PET("Botol PET");

    private final String label;

    KategoriSampah(String label) {
        this.label = label;
    }

    // JComboBox dan tabel memakai toString() untuk teks yang ditampilkan
    @Override
    public String toString() {
        return label;
    }
}
