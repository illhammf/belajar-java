package service;

import java.util.List;

import database.Database;
import model.Nasabah;
import repository.NasabahRepository;

// Service berisi aturan aplikasi. Urutan pemanggilannya selalu:
// Controller (tampilan) -> Service (aturan) -> Repository (SQL) -> PostgreSQL
public class NasabahService {

    private final Database database;
    private final NasabahRepository repository = new NasabahRepository();

    public NasabahService(Database database) {
        this.database = database;
    }

    // repository::ambilSemua adalah method reference, bentuk singkat dari
    // koneksi -> repository.ambilSemua(koneksi)
    public List<Nasabah> ambilSemua() {
        return database.jalankan(repository::ambilSemua);
    }

    // Membuat objek Nasabah otomatis memeriksa datanya. Nama yang sama
    // ditolak oleh indeks unik di PostgreSQL.
    public Nasabah simpan(int id, String nama, String noHp, String alamat) {

        Nasabah nasabah = new Nasabah(id, nama, noHp, alamat);

        return database.jalankan(koneksi -> {
            if (id == 0) {
                repository.simpan(koneksi, nasabah);
            } else {
                repository.ubah(koneksi, nasabah);
            }

            return nasabah;
        });
    }

    // Nasabah yang sudah memiliki setoran, penarikan, atau penjemputan
    // ditolak oleh foreign key agar riwayatnya tidak kehilangan pemilik.
    public void hapus(Nasabah nasabah) {
        database.jalankan(koneksi -> {
            repository.hapus(koneksi, nasabah.getId());
            return null;
        });
    }
}
