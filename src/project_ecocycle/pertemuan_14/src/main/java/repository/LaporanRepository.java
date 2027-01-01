package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import model.KategoriSampah;
import model.RingkasanBulanan;
import model.RingkasanKategori;
import model.RingkasanNasabah;
import model.StatistikBeranda;

// Query ringkasan. Penjumlahan dikerjakan PostgreSQL dengan SUM, COUNT, dan
// GROUP BY, sehingga Java tidak perlu mengambil seluruh data setoran.
public class LaporanRepository {

    public StatistikBeranda ambilStatistik(Connection koneksi) throws SQLException {

        // FILTER membatasi baris yang dihitung oleh satu fungsi saja
        String sql = """
            SELECT
                (SELECT COUNT(*) FROM nasabah) AS jumlah_nasabah,
                COALESCE(SUM(berat) FILTER (WHERE bulan_ini), 0) AS berat,
                COALESCE(SUM(nilai) FILTER (WHERE bulan_ini), 0) AS nilai,
                COUNT(*) FILTER (WHERE bulan_ini)                AS setoran,
                COUNT(*) FILTER (WHERE status = 'MENUNGGU')      AS menunggu,
                (SELECT COUNT(*) FROM penjemputan
                 WHERE status = 'DIJADWALKAN'
                   AND tanggal_jemput = CURRENT_DATE)            AS jemput,
                (SELECT COUNT(*) FROM penjemputan
                 WHERE status = 'DIJADWALKAN'
                   AND tanggal_jemput < CURRENT_DATE)            AS terlambat,
                (SELECT COALESCE(SUM(saldo), 0) FROM v_saldo_nasabah) AS saldo
            FROM (
                SELECT berat, nilai, status,
                       tanggal >= DATE_TRUNC('month', LOCALTIMESTAMP) AS bulan_ini
                FROM setoran
            ) s
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql);
             ResultSet baris = perintah.executeQuery()) {

            baris.next();

            return new StatistikBeranda(
                baris.getInt("jumlah_nasabah"),
                baris.getBigDecimal("berat"),
                baris.getBigDecimal("nilai"),
                baris.getInt("setoran"),
                baris.getInt("menunggu"),
                baris.getInt("jemput"),
                baris.getInt("terlambat"),
                baris.getBigDecimal("saldo")
            );
        }
    }

    // generate_series membuat daftar bulan. LEFT JOIN menjaga agar bulan
    // tanpa setoran tetap muncul dengan nilai 0.
    public List<RingkasanBulanan> ambilBulanan(Connection koneksi, int jumlahBulan)
            throws SQLException {

        String sql = """
            SELECT b.bulan::DATE AS bulan, COALESCE(SUM(s.nilai), 0) AS nilai
            FROM generate_series(
                     DATE_TRUNC('month', LOCALTIMESTAMP) - (? - 1) * INTERVAL '1 month',
                     DATE_TRUNC('month', LOCALTIMESTAMP),
                     INTERVAL '1 month'
                 ) AS b (bulan)
            LEFT JOIN setoran s ON s.tanggal >= b.bulan
                               AND s.tanggal <  b.bulan + INTERVAL '1 month'
            GROUP BY b.bulan
            ORDER BY b.bulan
            """;

        List<RingkasanBulanan> hasil = new ArrayList<>();

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, jumlahBulan);

            try (ResultSet baris = perintah.executeQuery()) {
                while (baris.next()) {
                    hasil.add(new RingkasanBulanan(
                        YearMonth.from(baris.getObject("bulan", LocalDate.class)),
                        baris.getBigDecimal("nilai")
                    ));
                }
            }
        }

        return hasil;
    }

    // Map menyimpan pasangan key-value, seperti HashMap di Pertemuan 12.
    // EnumMap adalah Map khusus enum yang urutannya selalu tetap.
    public Map<KategoriSampah, RingkasanKategori> ambilPerKategori(
            Connection koneksi, LocalDate dari, LocalDate sampai) throws SQLException {

        Map<KategoriSampah, RingkasanKategori> hasil =
            new EnumMap<>(KategoriSampah.class);

        // Semua kategori diisi 0 dulu agar tetap tampil walau belum ada setoran
        for (KategoriSampah kategori : KategoriSampah.values()) {
            hasil.put(kategori, new RingkasanKategori(
                kategori, 0, BigDecimal.ZERO, BigDecimal.ZERO
            ));
        }

        String sql = """
            SELECT j.kategori, COUNT(*) AS jumlah,
                   SUM(s.berat) AS berat, SUM(s.nilai) AS nilai
            FROM setoran s
            JOIN jenis_sampah j ON j.id = s.jenis_sampah_id
            WHERE s.tanggal >= ? AND s.tanggal < ?
            GROUP BY j.kategori
            """;

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setObject(1, dari);
            perintah.setObject(2, sampai.plusDays(1));

            try (ResultSet baris = perintah.executeQuery()) {
                while (baris.next()) {
                    KategoriSampah kategori =
                        KategoriSampah.valueOf(baris.getString("kategori"));

                    hasil.put(kategori, new RingkasanKategori(
                        kategori,
                        baris.getInt("jumlah"),
                        baris.getBigDecimal("berat"),
                        baris.getBigDecimal("nilai")
                    ));
                }
            }
        }

        return hasil;
    }

    public List<RingkasanNasabah> ambilPerNasabah(
            Connection koneksi, LocalDate dari, LocalDate sampai) throws SQLException {

        String sql = """
            SELECT n.nama, COUNT(*) AS jumlah,
                   SUM(s.berat) AS berat, SUM(s.nilai) AS nilai
            FROM setoran s
            JOIN nasabah n ON n.id = s.nasabah_id
            WHERE s.tanggal >= ? AND s.tanggal < ?
            GROUP BY n.id, n.nama
            ORDER BY berat DESC, n.nama
            """;

        List<RingkasanNasabah> hasil = new ArrayList<>();

        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setObject(1, dari);
            perintah.setObject(2, sampai.plusDays(1));

            try (ResultSet baris = perintah.executeQuery()) {
                while (baris.next()) {
                    hasil.add(new RingkasanNasabah(
                        baris.getString("nama"),
                        baris.getInt("jumlah"),
                        baris.getBigDecimal("berat"),
                        baris.getBigDecimal("nilai")
                    ));
                }
            }
        }

        return hasil;
    }
}
