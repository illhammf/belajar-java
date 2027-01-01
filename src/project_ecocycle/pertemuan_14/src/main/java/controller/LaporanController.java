package controller;

import java.io.File;
import java.math.BigDecimal;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import model.DataLaporan;
import model.KategoriSampah;
import model.RingkasanKategori;
import model.RingkasanNasabah;
import util.FormatData;
import util.GrafikKategori;
import util.KolomTabel;

// Halaman Laporan: ringkasan setoran per periode dan ekspor ke CSV
public class LaporanController extends HalamanController {

    private static final String BULAN_INI = "Bulan ini";
    private static final String TIGA_BULAN = "3 bulan terakhir";
    private static final String ENAM_BULAN = "6 bulan terakhir";
    private static final String TAHUN_INI = "Tahun ini";

    @FXML private ComboBox<String> comboPeriode;
    @FXML private DatePicker pilihDari;
    @FXML private DatePicker pilihSampai;
    @FXML private Label labelPesan;

    @FXML private Label labelBerat;
    @FXML private Label labelNilai;
    @FXML private Label labelJumlah;
    @FXML private VBox grafikKategori;

    @FXML private TableView<RingkasanKategori> tabelKategori;
    @FXML private TableColumn<RingkasanKategori, KategoriSampah> kolomKategori;
    @FXML private TableColumn<RingkasanKategori, Integer> kolomKategoriJumlah;
    @FXML private TableColumn<RingkasanKategori, BigDecimal> kolomKategoriBerat;
    @FXML private TableColumn<RingkasanKategori, BigDecimal> kolomKategoriNilai;

    @FXML private TableView<RingkasanNasabah> tabelNasabah;
    @FXML private TableColumn<RingkasanNasabah, String> kolomNasabah;
    @FXML private TableColumn<RingkasanNasabah, Integer> kolomNasabahJumlah;
    @FXML private TableColumn<RingkasanNasabah, BigDecimal> kolomNasabahBerat;
    @FXML private TableColumn<RingkasanNasabah, BigDecimal> kolomNasabahNilai;

    @FXML
    private void initialize() {

        KolomTabel.kategori(kolomKategori, RingkasanKategori::kategori);
        KolomTabel.angka(
            kolomKategoriJumlah, RingkasanKategori::jumlahSetoran, String::valueOf);
        KolomTabel.angka(
            kolomKategoriBerat, RingkasanKategori::totalBerat, FormatData::berat);
        KolomTabel.angka(
            kolomKategoriNilai, RingkasanKategori::totalNilai, FormatData::rupiah);

        KolomTabel.teks(kolomNasabah, RingkasanNasabah::nama);
        KolomTabel.angka(
            kolomNasabahJumlah, RingkasanNasabah::jumlahSetoran, String::valueOf);
        KolomTabel.angka(
            kolomNasabahBerat, RingkasanNasabah::totalBerat, FormatData::berat);
        KolomTabel.angka(
            kolomNasabahNilai, RingkasanNasabah::totalNilai, FormatData::rupiah);

        comboPeriode.getItems().setAll(BULAN_INI, TIGA_BULAN, ENAM_BULAN, TAHUN_INI);
        comboPeriode.setValue(ENAM_BULAN);
        isiTanggal();

        // Aksi dipasang terakhir agar tidak ikut berjalan selama persiapan,
        // karena pada saat itu layanan database belum tersedia.
        comboPeriode.setOnAction(event -> gantiPeriode());
    }

    // Mengisi kedua tanggal berdasarkan pilihan periode
    private void isiTanggal() {

        LocalDate hariIni = LocalDate.now();
        LocalDate awalBulan = hariIni.withDayOfMonth(1);

        pilihSampai.setValue(hariIni);
        pilihDari.setValue(switch (comboPeriode.getValue()) {
            case BULAN_INI -> awalBulan;
            case TIGA_BULAN -> awalBulan.minusMonths(2);
            case ENAM_BULAN -> awalBulan.minusMonths(5);
            default -> hariIni.withDayOfYear(1);
        });
    }

    private void gantiPeriode() {
        isiTanggal();
        muatData();
    }

    @Override
    @FXML
    public void muatData() {

        LocalDate dari = pilihDari.getValue();
        LocalDate sampai = pilihSampai.getValue();

        muat(
            () -> layanan.laporan().ambilLaporan(dari, sampai),
            this::tampilkan,
            labelPesan
        );
    }

    private void tampilkan(DataLaporan data) {

        BigDecimal berat = BigDecimal.ZERO;
        BigDecimal nilai = BigDecimal.ZERO;
        int jumlah = 0;

        for (RingkasanKategori item : data.perKategori()) {
            berat = berat.add(item.totalBerat());
            nilai = nilai.add(item.totalNilai());
            jumlah += item.jumlahSetoran();
        }

        labelBerat.setText(FormatData.beratTimbangan(berat));
        labelNilai.setText(FormatData.rupiah(nilai));
        labelJumlah.setText(
            jumlah + " setoran dari " + data.perNasabah().size() + " nasabah"
        );

        GrafikKategori.isi(grafikKategori, data.perKategori());
        tabelKategori.getItems().setAll(data.perKategori());
        tabelNasabah.getItems().setAll(data.perNasabah());
    }

    @FXML
    private void eksporCsv() {

        LocalDate dari = pilihDari.getValue();
        LocalDate sampai = pilihSampai.getValue();

        if (dari == null || sampai == null) {
            aturPesan(labelPesan, "Tanggal awal dan akhir harus diisi.", true);
            return;
        }

        FileChooser pemilih = new FileChooser();
        pemilih.setTitle("Simpan laporan setoran");
        pemilih.setInitialFileName("setoran-" + dari + "-sampai-" + sampai + ".csv");
        pemilih.getExtensionFilters().add(new ExtensionFilter("File CSV", "*.csv"));

        File tujuan = pemilih.showSaveDialog(jendela());

        // null berarti pengguna menutup jendela pemilihan file
        if (tujuan == null) {
            return;
        }

        simpan(
            () -> layanan.laporan().eksporCsv(tujuan.toPath(), dari, sampai),
            jumlah -> utama.beriTahu(
                jumlah + " setoran disimpan ke " + tujuan.getName() + "."
            ),
            labelPesan
        );
    }
}
