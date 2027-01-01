package repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import exception.ValidasiException;

// Operasi dasar yang dimiliki setiap tabel (CRUD).
// T adalah generic type: diganti dengan class datanya, misalnya
// Repository<Nasabah>, sehingga interface ini cukup ditulis satu kali.
//
// Koneksi diterima sebagai parameter, bukan dibuka sendiri, agar beberapa
// repository dapat bekerja di dalam satu transaksi yang sama.
public interface Repository<T> {

    List<T> ambilSemua(Connection koneksi) throws SQLException;

    void simpan(Connection koneksi, T data) throws SQLException;

    void ubah(Connection koneksi, T data) throws SQLException;

    void hapus(Connection koneksi, int id) throws SQLException;

    // executeUpdate() mengembalikan jumlah baris yang berubah. Nilai 0 berarti
    // baris tersebut tidak ditemukan, misalnya sudah dihapus pengguna lain.
    default void pastikanBerubah(int jumlahBaris, String pesan) {
        if (jumlahBaris == 0) {
            throw new ValidasiException(pesan);
        }
    }
}
