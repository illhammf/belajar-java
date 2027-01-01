package controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
import model.DataBeranda;
import model.Penjemputan;
import model.RingkasanBulanan;
import model.SetoranSampah;
import model.StatistikBeranda;
import util.FormatData;
import util.GrafikKategori;
import util.KolomTabel;

// Halaman Beranda: gambaran kegiatan bank sampah (beranda.fxml)
public class BerandaController extends HalamanController {

    private static final int LEBAR_BATANG = 24;

    @FXML private Label labelBerat;
    @FXML private Label labelJumlahSetoran;
    @FXML private Label labelNilai;
    @FXML private Label labelMenunggu;
    @FXML private Label labelSaldo;
    @FXML private Label labelNasabah;

    @FXML private VBox panelKosong;
    @FXML private Label labelPeringatan;

    @FXML private BarChart<String, Number> grafikBulanan;
    @FXML private CategoryAxis sumbuBulan;
    @FXML private NumberAxis sumbuNilai;
    @FXML private VBox grafikKategori;
    @FXML private VBox daftarSetoran;
    @FXML private VBox daftarJadwal;

    @FXML
    private void initialize() {

        // Jarak antarbatang dihitung dari lebar grafik, sehingga tebal batang
        // tetap sama walaupun jendelanya diperbesar.
        grafikBulanan.categoryGapProperty().bind(Bindings.max(
            4, sumbuBulan.categorySpacingProperty().subtract(LEBAR_BATANG)
        ));

        // 50000 pada sumbu ditulis 50 rb agar singkat
        sumbuNilai.setTickLabelFormatter(new StringConverter<>() {
            @Override
            public String toString(Number nilai) {
                return singkat(nilai.longValue());
            }

            @Override
            public Number fromString(String teks) {
                throw new UnsupportedOperationException("Sumbu hanya ditampilkan.");
            }
        });
    }

    @Override
    public void muatData() {
        muat(layanan.laporan()::ambilBeranda, this::tampilkan);
    }

    private void tampilkan(DataBeranda data) {

        StatistikBeranda angka = data.statistik();

        labelBerat.setText(FormatData.beratTimbangan(angka.beratBulanIni()));
        labelJumlahSetoran.setText("dari " + angka.setoranBulanIni() + " setoran");
        labelNilai.setText(FormatData.rupiah(angka.nilaiBulanIni()));
        labelMenunggu.setText(angka.setoranMenunggu() + " setoran");
        labelSaldo.setText(FormatData.rupiah(angka.totalSaldo()));
        labelNasabah.setText(angka.jumlahNasabah() + " orang");

        aturTampil(panelKosong, angka.jumlahNasabah() == 0);
        tampilkanPeringatan(angka);

        isiGrafikBulanan(data.bulanan());
        GrafikKategori.isi(grafikKategori, data.perKategori());
        isiSetoranTerbaru(data.setoranTerbaru());
        isiJadwal(data.jadwalTerdekat());
    }

    private void tampilkanPeringatan(StatistikBeranda angka) {

        String pesan = "";

        if (angka.penjemputanTerlambat() > 0) {
            pesan = angka.penjemputanTerlambat()
                + " penjemputan sudah melewati jadwal dan belum diselesaikan.";
        } else if (angka.penjemputanHariIni() > 0) {
            pesan = angka.penjemputanHariIni() + " penjemputan dijadwalkan hari ini.";
        }

        labelPeringatan.setText(pesan);
        aturTampil(labelPeringatan.getParent(), !pesan.isEmpty());
    }

    // setManaged(false) membuat komponen tersembunyi tidak memakan tempat
    private void aturTampil(Node komponen, boolean tampil) {
        komponen.setVisible(tampil);
        komponen.setManaged(tampil);
    }

    private void isiGrafikBulanan(List<RingkasanBulanan> bulanan) {

        DateTimeFormatter format =
            DateTimeFormatter.ofPattern("MMM yy", FormatData.INDONESIA);
        XYChart.Series<String, Number> seri = new XYChart.Series<>();

        for (RingkasanBulanan item : bulanan) {
            seri.getData().add(new XYChart.Data<>(
                item.bulan().format(format), item.totalNilai()
            ));
        }

        grafikBulanan.getData().setAll(List.of(seri));

        // Batang baru memiliki Node setelah dimasukkan ke grafik
        for (XYChart.Data<String, Number> batang : seri.getData()) {
            Tooltip.install(batang.getNode(), new Tooltip(
                batang.getXValue() + ": "
                + FormatData.rupiah((BigDecimal) batang.getYValue())
            ));
        }
    }

    private static String singkat(long nilai) {

        if (nilai >= 1_000_000) {
            return String.format(FormatData.INDONESIA, "%.1f jt", nilai / 1_000_000.0)
                .replace(",0", "");
        }

        return nilai >= 1_000 ? nilai / 1_000 + " rb" : String.valueOf(nilai);
    }

    // ==========================================
    // DAFTAR RINGKAS
    // ==========================================

    private void isiSetoranTerbaru(List<SetoranSampah> data) {

        daftarSetoran.getChildren().clear();

        for (SetoranSampah setoran : data) {
            daftarSetoran.getChildren().add(buatBaris(
                KolomTabel.kotakWarna(setoran.getKategori()),
                setoran.getNasabah().getNama(),
                setoran.getJenis().getNama() + ", "
                    + FormatData.berat(setoran.getBerat()),
                FormatData.rupiah(setoran.hitungNilaiSetoran())
            ));
        }

        tambahkanPesanKosong(daftarSetoran, "Belum ada setoran yang dicatat.");
    }

    private void isiJadwal(List<Penjemputan> data) {

        daftarJadwal.getChildren().clear();

        for (Penjemputan jadwal : data) {
            daftarJadwal.getChildren().add(buatBaris(
                null,
                jadwal.getNasabah().getNama(),
                jadwal.getAlamat(),
                namaHari(jadwal) + ", " + FormatData.jam(jadwal.getJam())
            ));
        }

        tambahkanPesanKosong(daftarJadwal, "Tidak ada penjemputan yang dijadwalkan.");
    }

    private String namaHari(Penjemputan jadwal) {

        LocalDate hariIni = LocalDate.now();

        if (jadwal.isTerlambat()) {
            return "Terlambat";
        } else if (jadwal.getTanggal().equals(hariIni)) {
            return "Hari ini";
        } else if (jadwal.getTanggal().equals(hariIni.plusDays(1))) {
            return "Besok";
        }

        return FormatData.tanggal(jadwal.getTanggal());
    }

    private HBox buatBaris(Region tanda, String judul, String rincian, String nilai) {

        Label labelJudulBaris = new Label(judul);
        labelJudulBaris.getStyleClass().add("teks-tebal");
        labelJudulBaris.setGraphic(tanda);

        Label labelRincian = new Label(rincian);
        labelRincian.getStyleClass().add("teks-redup");

        VBox kiri = new VBox(2, labelJudulBaris, labelRincian);
        HBox.setHgrow(kiri, Priority.ALWAYS);

        Label labelNilaiBaris = new Label(nilai);
        labelNilaiBaris.setMinWidth(Region.USE_PREF_SIZE);

        HBox baris = new HBox(12, kiri, labelNilaiBaris);
        baris.getStyleClass().add("baris-daftar");
        return baris;
    }

    private void tambahkanPesanKosong(VBox daftar, String pesan) {

        if (daftar.getChildren().isEmpty()) {
            Label label = new Label(pesan);
            label.getStyleClass().add("teks-redup");
            daftar.getChildren().add(label);
        }
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    @FXML
    private void catatSetoran() {
        utama.buka("setoran");
    }

    @FXML
    private void lihatPenjemputan() {
        utama.buka("penjemputan");
    }

    // Tombol ini hanya tampil ketika belum ada nasabah sama sekali
    @FXML
    private void isiDataContoh() {
        simpan(
            () -> {
                layanan.database().isiDataContoh();
                return null;
            },
            hasil -> {
                utama.beriTahu("Data contoh berhasil dimasukkan.");
                muatData();
            },
            null
        );
    }
}
