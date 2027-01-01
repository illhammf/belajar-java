package database;

import exception.ValidasiException;

// Alamat dan akun untuk masuk ke PostgreSQL.
// record otomatis membuat constructor, getter, equals(), dan hashCode().
public record PengaturanDatabase(
        String host,
        int port,
        String namaDatabase,
        String pengguna,
        String password) {

    // Constructor ringkas milik record, dipakai untuk memeriksa nilainya
    public PengaturanDatabase {

        if (host == null || !host.matches("[A-Za-z0-9.-]+")) {
            throw new ValidasiException(
                "Host hanya boleh berisi huruf, angka, titik, dan tanda hubung."
            );
        }

        if (port < 1 || port > 65535) {
            throw new ValidasiException("Port harus di antara 1 dan 65535.");
        }

        // Aturan ini juga membuat namanya aman dipakai pada CREATE DATABASE
        if (namaDatabase == null || !namaDatabase.matches("[a-z_][a-z0-9_]{0,62}")) {
            throw new ValidasiException(
                "Nama database hanya boleh berisi huruf kecil, angka, dan garis bawah."
            );
        }

        if (pengguna == null || pengguna.isBlank()) {
            throw new ValidasiException("Nama pengguna tidak boleh kosong.");
        }

        password = password == null ? "" : password;
    }

    // Nilai awal yang umum dipakai pada PostgreSQL di komputer sendiri
    public static PengaturanDatabase bawaan() {
        return new PengaturanDatabase("localhost", 5432, "ecocycle", "postgres", "");
    }

    // Alamat JDBC, misalnya jdbc:postgresql://localhost:5432/ecocycle
    public String url() {
        return "jdbc:postgresql://" + host + ":" + port + "/" + namaDatabase;
    }

    public PengaturanDatabase denganDatabase(String nama) {
        return new PengaturanDatabase(host, port, nama, pengguna, password);
    }

    public PengaturanDatabase tanpaPassword() {
        return new PengaturanDatabase(host, port, namaDatabase, pengguna, "");
    }

    // toString() bawaan record akan ikut mencetak password, jadi diganti
    @Override
    public String toString() {
        return pengguna + "@" + host + ":" + port + "/" + namaDatabase;
    }
}
