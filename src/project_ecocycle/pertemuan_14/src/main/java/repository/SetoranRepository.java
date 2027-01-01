package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import model.JenisSampah;
import model.KategoriSampah;
import model.Nasabah;
import model.SetoranSampah;
import model.StatusSetoran;

// Perintah SQL untuk tabel setoran
public class SetoranRepository implements Repository<SetoranSampah> {

    private static final String TERKUNCI =
        "Setoran sudah diproses atau sudah dihapus, sehingga tidak dapat diubah lagi.";

    // JOIN mengambil data nasabah dan jenis sampah sekaligus.
    // Bagian ini dipakai bersama oleh semua SELECT di class ini.
    private static final String SELECT_DASAR = """
        SELECT s.id, s.berat, s.harga_per_kg, s.status, s.tanggal,
               n.id AS nasabah_id, n.nama AS nasabah_nama, n.no_hp, n.alamat,
               j.id AS jenis_id, j.kategori, j.nama AS jenis_nama,
               j.harga_per_kg AS harga_katalog, j.aktif
        FROM setoran s
        JOIN nasabah n      ON n.id = s.nasabah_id
        JOIN jenis_sampah j ON j.id = s.jenis_sampah_id
        """;

    @Override
    public List<SetoranSampah> ambilSemua(Connection koneksi) throws SQLException {
        return ambil(koneksi, "ORDER BY s.tanggal DESC, s.id DESC");
    }

    public List<SetoranSampah> ambilTerbaru(Connection koneksi, int jumlah)
            throws SQLException {
        return ambil(koneksi, "ORDER BY s.tanggal DESC, s.id DESC LIMIT ?", jumlah);
    }

    // Yang paling lama menunggu berada di urutan pertama (FIFO)
    public List<SetoranSampah> ambilAntrean(Connection koneksi) throws SQLException {
        return ambil(koneksi, "WHERE s.status = 'MENUNGGU' ORDER BY s.tanggal, s.id");
    }

    // Batas akhir memakai < hari berikutnya agar seluruh jam pada tanggal
    // terakhir ikut terhitung.
    public List<SetoranSampah> ambilPeriode(
            Connection koneksi, LocalDate dari, LocalDate sampai) throws SQLException {

        return ambil(
            koneksi,
            "WHERE s.tanggal >= ? AND s.tanggal < ? ORDER BY s.tanggal, s.id",
            dari, sampai.plusDays(1)
        );
    }

    // Object... (varargs) menerima nol, satu, atau banyak nilai parameter
    private List<SetoranSampah> ambil(
            Connection koneksi, String lanjutan, Object... nilai) throws SQLException {

        List<SetoranSampah> hasil = new ArrayList<>();

        try (PreparedStatement perintah =
                 koneksi.prepareStatement(SELECT_DASAR + lanjutan)) {

            for (int i = 0; i < nilai.length; i++) {
                perintah.setObject(i + 1, nilai[i]);
            }

            try (ResultSet baris = perintah.executeQuery()) {
                while (baris.next()) {
                    hasil.add(ubahMenjadiObjek(baris));
                }
            }
        }

        return hasil;
    }

    // Satu baris tabel menjadi satu objek Java. Class turunannya dipilih oleh
    // SetoranSampah.buat() berdasarkan kategori.
    private SetoranSampah ubahMenjadiObjek(ResultSet baris) throws SQLException {

        Nasabah nasabah = new Nasabah(
            baris.getInt("nasabah_id"),
            baris.getString("nasabah_nama"),
            baris.getString("no_hp"),
            baris.getString("alamat")
        );

        JenisSampah jenis = new JenisSampah(
            baris.getInt("jenis_id"),
            KategoriSampah.valueOf(baris.getString("kategori")),
            baris.getString("jenis_nama"),
            baris.getBigDecimal("harga_katalog"),
            baris.getBoolean("aktif")
        );

        return SetoranSampah.buat(
            baris.getInt("id"),
            nasabah,
            jenis,
            baris.getBigDecimal("berat"),
            baris.getBigDecimal("harga_per_kg")
        ).denganStatus(
            StatusSetoran.valueOf(baris.getString("status")),
            baris.getObject("tanggal", LocalDateTime.class)
        );
    }

    // Kolom nilai, status, dan tanggal diisi sendiri oleh PostgreSQL
    @Override
    public void simpan(Connection koneksi, SetoranSampah data) throws SQLException {

        String sql = """
            INSERT INTO setoran (nasabah_id, jenis_sampah_id, berat, harga_per_kg)
            VALUES (?, ?, ?, ?)
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, data.getNasabah().getId());
            perintah.setInt(2, data.getJenis().getId());
            perintah.setBigDecimal(3, data.getBerat());
            perintah.setBigDecimal(4, data.getHargaPerKg());
            perintah.executeUpdate();
        }
    }

    // Syarat status = 'MENUNGGU' mengunci setoran yang sudah diproses
    @Override
    public void ubah(Connection koneksi, SetoranSampah data) throws SQLException {

        String sql = """
            UPDATE setoran
            SET jenis_sampah_id = ?, berat = ?, harga_per_kg = ?
            WHERE id = ? AND status = 'MENUNGGU'
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, data.getJenis().getId());
            perintah.setBigDecimal(2, data.getBerat());
            perintah.setBigDecimal(3, data.getHargaPerKg());
            perintah.setInt(4, data.getId());
            pastikanBerubah(perintah.executeUpdate(), TERKUNCI);
        }
    }

    public void tandaiSelesai(Connection koneksi, int id) throws SQLException {

        String sql = """
            UPDATE setoran
            SET status = 'SELESAI', tanggal_proses = LOCALTIMESTAMP
            WHERE id = ? AND status = 'MENUNGGU'
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id);
            pastikanBerubah(perintah.executeUpdate(), TERKUNCI);
        }
    }

    @Override
    public void hapus(Connection koneksi, int id) throws SQLException {

        String sql = "DELETE FROM setoran WHERE id = ? AND status = 'MENUNGGU'";

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id);
            pastikanBerubah(perintah.executeUpdate(), TERKUNCI);
        }
    }
}
