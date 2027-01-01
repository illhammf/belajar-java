package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.JenisSampah;
import model.KategoriSampah;

// Perintah SQL untuk tabel jenis_sampah (katalog harga)
public class JenisSampahRepository implements Repository<JenisSampah> {

    private static final String TIDAK_ADA =
        "Jenis sampah tidak ditemukan. Buka ulang halaman ini untuk memuat data terbaru.";

    @Override
    public List<JenisSampah> ambilSemua(Connection koneksi) throws SQLException {

        String sql = """
            SELECT id, kategori, nama, harga_per_kg, aktif
            FROM jenis_sampah
            ORDER BY CASE kategori
                         WHEN 'KERTAS' THEN 1
                         WHEN 'PLASTIK' THEN 2
                         ELSE 3
                     END, LOWER(nama)
            """;

        List<JenisSampah> hasil = new ArrayList<>();

        try (PreparedStatement perintah = koneksi.prepareStatement(sql);
             ResultSet baris = perintah.executeQuery()) {

            while (baris.next()) {
                hasil.add(new JenisSampah(
                    baris.getInt("id"),
                    // valueOf() mengubah teks "KERTAS" menjadi enum KERTAS
                    KategoriSampah.valueOf(baris.getString("kategori")),
                    baris.getString("nama"),
                    baris.getBigDecimal("harga_per_kg"),
                    baris.getBoolean("aktif")
                ));
            }
        }

        return hasil;
    }

    @Override
    public void simpan(Connection koneksi, JenisSampah data) throws SQLException {

        String sql = """
            INSERT INTO jenis_sampah (kategori, nama, harga_per_kg, aktif)
            VALUES (?, ?, ?, ?)
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            isiKolom(perintah, data);
            perintah.executeUpdate();
        }
    }

    @Override
    public void ubah(Connection koneksi, JenisSampah data) throws SQLException {

        String sql = """
            UPDATE jenis_sampah
            SET kategori = ?, nama = ?, harga_per_kg = ?, aktif = ?
            WHERE id = ?
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            isiKolom(perintah, data);
            perintah.setInt(5, data.getId());
            pastikanBerubah(perintah.executeUpdate(), TIDAK_ADA);
        }
    }

    // Empat kolom pertama pada INSERT dan UPDATE sama urutannya
    private void isiKolom(PreparedStatement perintah, JenisSampah data)
            throws SQLException {

        perintah.setString(1, data.getKategori().name());
        perintah.setString(2, data.getNama());
        perintah.setBigDecimal(3, data.getHargaPerKg());
        perintah.setBoolean(4, data.isAktif());
    }

    // Dipakai untuk mencegah kategori diganti ketika jenisnya sudah dipakai
    public boolean sudahDipakai(Connection koneksi, int id) throws SQLException {

        String sql = "SELECT EXISTS (SELECT 1 FROM setoran WHERE jenis_sampah_id = ?)";

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id);

            try (ResultSet baris = perintah.executeQuery()) {
                baris.next();
                return baris.getBoolean(1);
            }
        }
    }

    @Override
    public void hapus(Connection koneksi, int id) throws SQLException {

        try (PreparedStatement perintah =
                 koneksi.prepareStatement("DELETE FROM jenis_sampah WHERE id = ?")) {
            perintah.setInt(1, id);
            pastikanBerubah(perintah.executeUpdate(), TIDAK_ADA);
        }
    }
}
