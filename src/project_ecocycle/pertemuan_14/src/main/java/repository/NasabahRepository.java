package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Nasabah;

// Perintah SQL untuk tabel nasabah
public class NasabahRepository implements Repository<Nasabah> {

    private static final String TIDAK_ADA =
        "Nasabah tidak ditemukan. Buka ulang halaman ini untuk memuat data terbaru.";

    @Override
    public List<Nasabah> ambilSemua(Connection koneksi) throws SQLException {

        // Text block (""") membuat SQL panjang tetap mudah dibaca
        String sql = """
            SELECT n.id, n.nama, n.no_hp, n.alamat, v.saldo, v.jumlah_setoran
            FROM nasabah n
            JOIN v_saldo_nasabah v ON v.nasabah_id = n.id
            ORDER BY LOWER(n.nama)
            """;

        List<Nasabah> hasil = new ArrayList<>();

        try (PreparedStatement perintah = koneksi.prepareStatement(sql);
             ResultSet baris = perintah.executeQuery()) {

            // next() berpindah ke baris berikutnya, false jika sudah habis
            while (baris.next()) {
                hasil.add(new Nasabah(
                    baris.getInt("id"),
                    baris.getString("nama"),
                    baris.getString("no_hp"),
                    baris.getString("alamat"),
                    baris.getBigDecimal("saldo"),
                    baris.getInt("jumlah_setoran")
                ));
            }
        }

        return hasil;
    }

    // Tanda ? diisi melalui setString(). Input pengguna tidak pernah digabung
    // langsung ke teks SQL, sehingga aman dari SQL injection.
    @Override
    public void simpan(Connection koneksi, Nasabah data) throws SQLException {

        String sql = """
            INSERT INTO nasabah (nama, no_hp, alamat)
            VALUES (?, NULLIF(?, ''), NULLIF(?, ''))
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, data.getNama());
            perintah.setString(2, data.getNoHp());
            perintah.setString(3, data.getAlamat());
            perintah.executeUpdate();
        }
    }

    @Override
    public void ubah(Connection koneksi, Nasabah data) throws SQLException {

        String sql = """
            UPDATE nasabah
            SET nama = ?, no_hp = NULLIF(?, ''), alamat = NULLIF(?, '')
            WHERE id = ?
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, data.getNama());
            perintah.setString(2, data.getNoHp());
            perintah.setString(3, data.getAlamat());
            perintah.setInt(4, data.getId());
            pastikanBerubah(perintah.executeUpdate(), TIDAK_ADA);
        }
    }

    @Override
    public void hapus(Connection koneksi, int id) throws SQLException {

        try (PreparedStatement perintah =
                 koneksi.prepareStatement("DELETE FROM nasabah WHERE id = ?")) {
            perintah.setInt(1, id);
            pastikanBerubah(perintah.executeUpdate(), TIDAK_ADA);
        }
    }
}
