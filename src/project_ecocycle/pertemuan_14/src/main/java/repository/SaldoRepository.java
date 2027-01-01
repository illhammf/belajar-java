package repository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import exception.ValidasiException;
import model.RincianSaldo;
import model.TransaksiSaldo;

// Perintah SQL untuk tabel penarikan dan kedua view saldo.
// Tidak memakai interface Repository karena penarikan uang yang sudah
// terjadi memang tidak boleh diubah atau dihapus.
public class SaldoRepository {

    // FOR UPDATE mengunci baris nasabah sampai transaksi selesai.
    // Jika dua petugas menarik saldo nasabah yang sama pada waktu bersamaan,
    // petugas kedua menunggu, sehingga saldo tidak mungkin menjadi minus.
    public void kunciNasabah(Connection koneksi, int nasabahId) throws SQLException {

        String sql = "SELECT id FROM nasabah WHERE id = ? FOR UPDATE";

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, nasabahId);

            try (ResultSet baris = perintah.executeQuery()) {
                if (!baris.next()) {
                    throw new ValidasiException("Nasabah tidak ditemukan.");
                }
            }
        }
    }

    public RincianSaldo ambilRincian(Connection koneksi, int nasabahId)
            throws SQLException {

        String sql = """
            SELECT total_setoran, total_penarikan, saldo
            FROM v_saldo_nasabah
            WHERE nasabah_id = ?
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, nasabahId);

            try (ResultSet baris = perintah.executeQuery()) {
                if (!baris.next()) {
                    throw new ValidasiException("Nasabah tidak ditemukan.");
                }

                return new RincianSaldo(
                    baris.getBigDecimal("total_setoran"),
                    baris.getBigDecimal("total_penarikan"),
                    baris.getBigDecimal("saldo")
                );
            }
        }
    }

    public List<TransaksiSaldo> ambilRiwayat(Connection koneksi, int nasabahId)
            throws SQLException {

        String sql = """
            SELECT tanggal, keterangan, masuk, keluar, saldo_berjalan
            FROM v_riwayat_saldo
            WHERE nasabah_id = ?
            ORDER BY tanggal DESC, urutan DESC, id DESC
            """;

        List<TransaksiSaldo> hasil = new ArrayList<>();

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, nasabahId);

            try (ResultSet baris = perintah.executeQuery()) {
                while (baris.next()) {
                    hasil.add(new TransaksiSaldo(
                        baris.getObject("tanggal", LocalDateTime.class),
                        baris.getString("keterangan"),
                        baris.getBigDecimal("masuk"),
                        baris.getBigDecimal("keluar"),
                        baris.getBigDecimal("saldo_berjalan")
                    ));
                }
            }
        }

        return hasil;
    }

    public void simpanPenarikan(Connection koneksi, int nasabahId,
                                BigDecimal jumlah, String keterangan)
            throws SQLException {

        String sql = """
            INSERT INTO penarikan (nasabah_id, jumlah, keterangan)
            VALUES (?, ?, NULLIF(?, ''))
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, nasabahId);
            perintah.setBigDecimal(2, jumlah);
            perintah.setString(3, keterangan);
            perintah.executeUpdate();
        }
    }
}
