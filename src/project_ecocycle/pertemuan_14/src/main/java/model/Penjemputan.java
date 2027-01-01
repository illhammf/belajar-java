package model;

import java.time.LocalDate;
import java.time.LocalTime;

import exception.ValidasiException;

// Jadwal petugas menjemput sampah ke alamat nasabah
public class Penjemputan {

    private final int id;
    private final Nasabah nasabah;
    private final LocalDate tanggal;
    private final LocalTime jam;
    private final String alamat;
    private final String catatan;
    private final StatusPenjemputan status;

    public Penjemputan(int id, Nasabah nasabah, LocalDate tanggal, LocalTime jam,
                       String alamat, String catatan, StatusPenjemputan status) {

        if (nasabah == null) {
            throw new ValidasiException("Pilih nasabah terlebih dahulu.");
        }

        if (tanggal == null || jam == null) {
            throw new ValidasiException("Tanggal dan jam penjemputan harus diisi.");
        }

        if (alamat == null || alamat.isBlank()) {
            throw new ValidasiException("Alamat penjemputan harus diisi.");
        }

        if (alamat.trim().length() > 255) {
            throw new ValidasiException("Alamat maksimal 255 karakter.");
        }

        if (catatan != null && catatan.trim().length() > 150) {
            throw new ValidasiException("Catatan maksimal 150 karakter.");
        }

        this.id = id;
        this.nasabah = nasabah;
        this.tanggal = tanggal;
        this.jam = jam;
        this.alamat = alamat.trim();
        this.catatan = catatan == null ? "" : catatan.trim();
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public Nasabah getNasabah() {
        return nasabah;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public LocalTime getJam() {
        return jam;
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

    public boolean isDijadwalkan() {
        return status == StatusPenjemputan.DIJADWALKAN;
    }

    // Jadwal yang tanggalnya sudah lewat tetapi belum dikerjakan
    public boolean isTerlambat() {
        return isDijadwalkan() && tanggal.isBefore(LocalDate.now());
    }
}
