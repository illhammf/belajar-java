package model;

// enum membatasi status pada pilihan yang tersedia, sehingga status yang
// salah ketik sudah ditolak ketika program dikompilasi.
public enum StatusPenjemputan {

    DIJADWALKAN("Dijadwalkan"),
    SELESAI("Selesai"),
    DIBATALKAN("Dibatalkan");

    private final String label;

    StatusPenjemputan(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
