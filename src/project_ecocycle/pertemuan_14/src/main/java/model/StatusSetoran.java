package model;

// Nama konstanta (MENUNGGU) disimpan di database, sedangkan label (Menunggu)
// ditampilkan kepada pengguna.
public enum StatusSetoran {

    MENUNGGU("Menunggu"),   // Masih berada di antrean daur ulang
    SELESAI("Selesai");     // Sudah diproses dan datanya dikunci

    private final String label;

    StatusSetoran(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
