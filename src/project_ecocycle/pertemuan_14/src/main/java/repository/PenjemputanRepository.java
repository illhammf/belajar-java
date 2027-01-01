package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import model.Nasabah;
import model.Penjemputan;
import model.StatusPenjemputan;

// Perintah SQL untuk tabel penjemputan
public class PenjemputanRepository implements Repository<Penjemputan> {

    private static final String TERKUNCI =
        "Penjemputan sudah selesai, dibatalkan, atau dihapus, sehingga tidak dapat diubah.";

    private static final String SELECT_DASAR = """
        SELECT p.id, p.tanggal_jemput, p.jam, p.alamat AS alamat_jemput,
               p.catatan, p.status,
               n.id AS nasabah_id, n.nama, n.no_hp, n.alamat
        FROM penjemputan p
        JOIN nasabah n ON n.id = p.nasabah_id
        """;

    // Jadwal yang masih berjalan ditampilkan lebih dulu, lalu yang terdekat
    @Override
    public List<Penjemputan> ambilSemua(Connection koneksi) throws SQLException {
        return ambil(koneksi, """
            ORDER BY (p.status = 'DIJADWALKAN') DESC,
                     CASE WHEN p.status = 'DIJADWALKAN' THEN p.tanggal_jemput END,
                     p.tanggal_jemput DESC, p.jam, p.id
            """);
    }

    public List<Penjemputan> ambilTerdekat(Connection koneksi, int jumlah)
            throws SQLException {
        return ambil(koneksi, """
            WHERE p.status = 'DIJADWALKAN'
            ORDER BY p.tanggal_jemput, p.jam, p.id
            LIMIT ?
            """, jumlah);
    }

    private List<Penjemputan> ambil(
            Connection koneksi, String lanjutan, Object... nilai) throws SQLException {

        List<Penjemputan> hasil = new ArrayList<>();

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

    private Penjemputan ubahMenjadiObjek(ResultSet baris) throws SQLException {

        Nasabah nasabah = new Nasabah(
            baris.getInt("nasabah_id"),
            baris.getString("nama"),
            baris.getString("no_hp"),
            baris.getString("alamat")
        );

        return new Penjemputan(
            baris.getInt("id"),
            nasabah,
            baris.getObject("tanggal_jemput", LocalDate.class),
            baris.getObject("jam", LocalTime.class),
            baris.getString("alamat_jemput"),
            baris.getString("catatan"),
            StatusPenjemputan.valueOf(baris.getString("status"))
        );
    }

    @Override
    public void simpan(Connection koneksi, Penjemputan data) throws SQLException {

        String sql = """
            INSERT INTO penjemputan
                (nasabah_id, tanggal_jemput, jam, alamat, catatan)
            VALUES (?, ?, ?, ?, NULLIF(?, ''))
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            isiKolom(perintah, data);
            perintah.executeUpdate();
        }
    }

    @Override
    public void ubah(Connection koneksi, Penjemputan data) throws SQLException {

        String sql = """
            UPDATE penjemputan
            SET nasabah_id = ?, tanggal_jemput = ?, jam = ?, alamat = ?,
                catatan = NULLIF(?, '')
            WHERE id = ? AND status = 'DIJADWALKAN'
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            isiKolom(perintah, data);
            perintah.setInt(6, data.getId());
            pastikanBerubah(perintah.executeUpdate(), TERKUNCI);
        }
    }

    private void isiKolom(PreparedStatement perintah, Penjemputan data)
            throws SQLException {

        perintah.setInt(1, data.getNasabah().getId());
        perintah.setObject(2, data.getTanggal());
        perintah.setObject(3, data.getJam());
        perintah.setString(4, data.getAlamat());
        perintah.setString(5, data.getCatatan());
    }

    public void ubahStatus(Connection koneksi, int id, StatusPenjemputan status)
            throws SQLException {

        String sql = """
            UPDATE penjemputan SET status = ?
            WHERE id = ? AND status = 'DIJADWALKAN'
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, status.name());
            perintah.setInt(2, id);
            pastikanBerubah(perintah.executeUpdate(), TERKUNCI);
        }
    }

    @Override
    public void hapus(Connection koneksi, int id) throws SQLException {

        try (PreparedStatement perintah =
                 koneksi.prepareStatement("DELETE FROM penjemputan WHERE id = ?")) {
            perintah.setInt(1, id);
            pastikanBerubah(perintah.executeUpdate(), "Penjemputan tidak ditemukan.");
        }
    }
}
