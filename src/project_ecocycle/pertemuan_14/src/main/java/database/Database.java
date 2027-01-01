package database;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import exception.DatabaseException;
import exception.ValidasiException;

// Satu-satunya class yang membuka koneksi ke PostgreSQL.
public class Database {

    private final PengaturanDatabase pengaturan;

    public Database(PengaturanDatabase pengaturan) {
        this.pengaturan = pengaturan;
    }

    public PengaturanDatabase getPengaturan() {
        return pengaturan;
    }

    // ==========================================
    // TRANSAKSI
    // ==========================================

    // Setiap pekerjaan dijalankan sebagai satu transaksi database:
    //   - semua perintah berhasil  -> commit   (disimpan permanen)
    //   - ada satu yang gagal      -> rollback (semuanya dibatalkan)
    // Dengan begitu, data tidak pernah tersimpan setengah jadi.
    public <T> T jalankan(OperasiDatabase<T> operasi) {

        // try-with-resources menutup koneksi secara otomatis
        try (Connection koneksi = bukaKoneksi(pengaturan)) {
            koneksi.setAutoCommit(false);

            try {
                T hasil = operasi.jalankan(koneksi);
                koneksi.commit();
                return hasil;

            } catch (SQLException | RuntimeException e) {
                batalkan(koneksi, e);
                throw e;
            }

        } catch (SQLException e) {
            throw terjemahkan(e);
        }
    }

    private void batalkan(Connection koneksi, Exception penyebab) {
        try {
            koneksi.rollback();
        } catch (SQLException e) {
            // Koneksi sudah terputus. Error pertama tetap yang dilaporkan.
            penyebab.addSuppressed(e);
        }
    }

    private Connection bukaKoneksi(PengaturanDatabase tujuan) throws SQLException {

        Properties opsi = new Properties();
        opsi.setProperty("user", tujuan.pengguna());
        opsi.setProperty("password", tujuan.password());
        opsi.setProperty("connectTimeout", "5");  // Detik, agar tidak menunggu lama
        opsi.setProperty("socketTimeout", "30");
        opsi.setProperty("ApplicationName", "EcoCycle");

        return DriverManager.getConnection(tujuan.url(), opsi);
    }

    // ==========================================
    // MENYIAPKAN DATABASE
    // ==========================================

    // Membuat database baru. Perintah ini harus dijalankan dari database
    // lain yang sudah ada, yaitu "postgres", dan tidak boleh di dalam transaksi.
    public void buatDatabase() {

        try (Connection koneksi = bukaKoneksi(pengaturan.denganDatabase("postgres"));
             Statement perintah = koneksi.createStatement()) {

            // Nama tabel dan database tidak dapat memakai tanda tanya (?).
            // Namanya sudah diperiksa di PengaturanDatabase, jadi aman digabung.
            perintah.execute("CREATE DATABASE \"" + pengaturan.namaDatabase() + "\"");

        } catch (SQLException e) {
            throw terjemahkan(e);
        }
    }

    public void siapkanTabel() {
        jalankanBerkas("/database/schema.sql");
    }

    public void isiDataContoh() {
        jalankanBerkas("/database/data_contoh.sql");
    }

    private void jalankanBerkas(String lokasi) {

        String sql = bacaBerkas(lokasi);

        jalankan(koneksi -> {
            try (Statement perintah = koneksi.createStatement()) {
                return perintah.execute(sql);
            }
        });
    }

    private String bacaBerkas(String lokasi) {

        try (InputStream masukan = Database.class.getResourceAsStream(lokasi)) {
            return new String(masukan.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    // ==========================================
    // MENERJEMAHKAN ERROR
    // ==========================================

    // Mengubah kode error PostgreSQL (SQLState) menjadi pesan yang dipahami
    private RuntimeException terjemahkan(SQLException e) {

        String kode = e.getSQLState() == null ? "" : e.getSQLState();

        return switch (kode) {
            // Pelanggaran aturan data, dapat diperbaiki oleh pengguna
            case "23505" -> new ValidasiException(
                "Nama tersebut sudah terdaftar. Gunakan nama lain."
            );
            case "23503" -> new ValidasiException(
                "Data ini masih dipakai pada catatan lain, sehingga tidak dapat dihapus."
            );

            case "28P01", "28000", "08004" -> new DatabaseException(
                "Nama pengguna atau password PostgreSQL salah.", kode, e
            );
            case "3D000" -> new DatabaseException(
                "Database \"" + pengaturan.namaDatabase() + "\" belum ada.", kode, e
            );
            case "42P04" -> new DatabaseException(
                "Database \"" + pengaturan.namaDatabase() + "\" sudah ada.", kode, e
            );
            case "08001", "08006" -> new DatabaseException(
                "PostgreSQL tidak dapat dihubungi di " + pengaturan.host() + ":"
                + pengaturan.port() + ". Pastikan servisnya berjalan, lalu periksa "
                + "host dan port.", kode, e
            );
            default -> new DatabaseException(
                "PostgreSQL menolak perintah: " + e.getMessage(), kode, e
            );
        };
    }
}
