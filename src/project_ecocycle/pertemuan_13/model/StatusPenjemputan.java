package project_ecocycle.pertemuan_13.model;

// Keadaan sebuah jadwal. Urutannya dipakai untuk mengurutkan tabel, sehingga
// jadwal yang masih berlaku tampil paling atas.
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
