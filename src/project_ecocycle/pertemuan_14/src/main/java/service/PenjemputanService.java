package service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import database.Database;
import exception.ValidasiException;
import model.Nasabah;
import model.Penjemputan;
import model.StatusPenjemputan;
import repository.PenjemputanRepository;

// Aturan untuk jadwal penjemputan sampah
public class PenjemputanService {

    private final Database database;
    private final PenjemputanRepository repository = new PenjemputanRepository();

    public PenjemputanService(Database database) {
        this.database = database;
    }

    public List<Penjemputan> ambilSemua() {
        return database.jalankan(repository::ambilSemua);
    }

    // id bernilai 0 ketika membuat jadwal baru
    public Penjemputan simpan(int id, Nasabah nasabah, LocalDate tanggal,
                              LocalTime jam, String alamat, String catatan) {

        Penjemputan jadwal = new Penjemputan(
            id, nasabah, tanggal, jam, alamat, catatan,
            StatusPenjemputan.DIJADWALKAN
        );

        if (tanggal.isBefore(LocalDate.now())) {
            throw new ValidasiException("Tanggal penjemputan sudah lewat.");
        }

        return database.jalankan(koneksi -> {
            if (id == 0) {
                repository.simpan(koneksi, jadwal);
            } else {
                repository.ubah(koneksi, jadwal);
            }

            return jadwal;
        });
    }

    public void selesaikan(Penjemputan jadwal) {
        ubahStatus(jadwal, StatusPenjemputan.SELESAI);
    }

    public void batalkan(Penjemputan jadwal) {
        ubahStatus(jadwal, StatusPenjemputan.DIBATALKAN);
    }

    private void ubahStatus(Penjemputan jadwal, StatusPenjemputan status) {
        database.jalankan(koneksi -> {
            repository.ubahStatus(koneksi, jadwal.getId(), status);
            return null;
        });
    }
}
