package project_ecocycle.pertemuan_13.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

// Jadwal petugas menjemput sampah ke alamat nasabah
public class Penjemputan {

    private Nasabah nasabah;
    private LocalDateTime jadwal;
    private String alamat;
    private String catatan;
    private StatusPenjemputan status = StatusPenjemputan.DIJADWALKAN;

    public Penjemputan(Nasabah nasabah, LocalDateTime jadwal,
                       String alamat, String catatan) {
        ubah(nasabah, jadwal, alamat, catatan);
    }

    public final void ubah(Nasabah nasabah, LocalDateTime jadwal,
                           String alamat, String catatan) {

        String alamatBaru = alamat == null ? "" : alamat.trim();
        String catatanBaru = catatan == null ? "" : catatan.trim();

        if (nasabah == null) {
            throw new IllegalArgumentException("Pilih nasabah terlebih dahulu.");
        }

        if (jadwal == null) {
            throw new IllegalArgumentException("Tanggal dan jam penjemputan harus diisi.");
        }

        if (alamatBaru.isEmpty()) {
            throw new IllegalArgumentException("Alamat penjemputan harus diisi.");
        }

        if (alamatBaru.length() > 255) {
            throw new IllegalArgumentException("Alamat maksimal 255 karakter.");
        }

        if (catatanBaru.length() > 150) {
            throw new IllegalArgumentException("Catatan maksimal 150 karakter.");
        }

        this.nasabah = nasabah;
        this.jadwal = jadwal;
        this.alamat = alamatBaru;
        this.catatan = catatanBaru;
    }

    public Nasabah getNasabah() {
        return nasabah;
    }

    public LocalDateTime getJadwal() {
        return jadwal;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getCatatan() {
        return catatan;
    }

    public StatusPenjemputan getStatus() {
        return status;
    }

    public void setStatus(StatusPenjemputan status) {
        this.status = status;
    }

    public boolean isDijadwalkan() {
        return status == StatusPenjemputan.DIJADWALKAN;
    }

    // Jadwal yang tanggalnya sudah lewat tetapi belum dikerjakan
    public boolean isTerlambat() {
        return isDijadwalkan() && jadwal.toLocalDate().isBefore(LocalDate.now());
    }
}
