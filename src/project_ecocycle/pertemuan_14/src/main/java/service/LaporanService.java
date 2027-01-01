package service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import database.Database;
import exception.ValidasiException;
import model.DataBeranda;
import model.DataLaporan;
import model.SetoranSampah;
import repository.LaporanRepository;
import repository.PenjemputanRepository;
import repository.SetoranRepository;

// Menyiapkan data Beranda dan Laporan, serta mengekspor laporan ke CSV
public class LaporanService {

    private static final int JUMLAH_BULAN = 6;

    private final Database database;
    private final LaporanRepository repository = new LaporanRepository();
    private final SetoranRepository setoranRepository = new SetoranRepository();
    private final PenjemputanRepository penjemputanRepository =
        new PenjemputanRepository();

    public LaporanService(Database database) {
        this.database = database;
    }

    // Beberapa repository memakai koneksi yang sama dalam satu transaksi
    public DataBeranda ambilBeranda() {

        LocalDate hariIni = LocalDate.now();
        LocalDate awal = hariIni.withDayOfMonth(1).minusMonths(JUMLAH_BULAN - 1);

        return database.jalankan(koneksi -> new DataBeranda(
            repository.ambilStatistik(koneksi),
            repository.ambilBulanan(koneksi, JUMLAH_BULAN),
            repository.ambilPerKategori(koneksi, awal, hariIni).values(),
            setoranRepository.ambilTerbaru(koneksi, 5),
            penjemputanRepository.ambilTerdekat(koneksi, 4)
        ));
    }

    public DataLaporan ambilLaporan(LocalDate dari, LocalDate sampai) {

        periksaPeriode(dari, sampai);

        return database.jalankan(koneksi -> new DataLaporan(
            repository.ambilPerKategori(koneksi, dari, sampai).values(),
            repository.ambilPerNasabah(koneksi, dari, sampai)
        ));
    }

    private void periksaPeriode(LocalDate dari, LocalDate sampai) {

        if (dari == null || sampai == null) {
            throw new ValidasiException("Tanggal awal dan akhir harus diisi.");
        }

        if (dari.isAfter(sampai)) {
            throw new ValidasiException(
                "Tanggal awal tidak boleh melewati tanggal akhir."
            );
        }
    }

    // ==========================================
    // EKSPOR CSV
    // ==========================================

    // Menulis rincian setoran ke file CSV yang dapat dibuka di Excel.
    // Mengembalikan jumlah setoran yang ditulis.
    public int eksporCsv(Path tujuan, LocalDate dari, LocalDate sampai)
            throws IOException {

        periksaPeriode(dari, sampai);

        List<SetoranSampah> data = database.jalankan(
            koneksi -> setoranRepository.ambilPeriode(koneksi, dari, sampai)
        );

        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        try (BufferedWriter penulis =
                 Files.newBufferedWriter(tujuan, StandardCharsets.UTF_8)) {

            penulis.write('\uFEFF');  // Penanda UTF-8 agar Excel membaca dengan benar
            tulisBaris(penulis, "Tanggal", "Nasabah", "Kategori", "Jenis",
                "Berat (kg)", "Harga per kg", "Nilai", "Status");

            for (SetoranSampah setoran : data) {
                tulisBaris(
                    penulis,
                    setoran.getTanggal().format(format),
                    setoran.getNasabah().getNama(),
                    setoran.getKategori().toString(),
                    setoran.getJenis().getNama(),
                    setoran.getBerat().toPlainString().replace('.', ','),
                    setoran.getHargaPerKg().toPlainString(),
                    setoran.hitungNilaiSetoran().toPlainString(),
                    setoran.getStatus().toString()
                );
            }
        }

        return data.size();
    }

    // Pemisah titik koma dipakai Excel dengan pengaturan wilayah Indonesia
    private void tulisBaris(BufferedWriter penulis, String... kolom)
            throws IOException {

        for (int i = 0; i < kolom.length; i++) {
            if (i > 0) {
                penulis.write(';');
            }

            penulis.write(amankan(kolom[i]));
        }

        penulis.write("\r\n");
    }

    // Tanda kutip membuat titik koma di dalam teks tidak dianggap pemisah.
    // Teks berawalan = + - @ diberi tanda ' agar Excel tidak menjalankannya
    // sebagai rumus.
    private String amankan(String teks) {

        String hasil = teks.matches("[=+\\-@].*") ? "'" + teks : teks;

        return "\"" + hasil.replace("\"", "\"\"") + "\"";
    }
}
