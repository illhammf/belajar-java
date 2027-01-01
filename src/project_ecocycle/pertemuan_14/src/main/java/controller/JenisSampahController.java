package controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

import exception.ValidasiException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.JenisSampah;
import model.KategoriSampah;
import util.FormatData;
import util.KolomTabel;

// Halaman Harga sampah: mengelola katalog jenis sampah dan harganya
public class JenisSampahController extends HalamanController {

    private static final String SEMUA = "Semua kategori";

    @FXML private Label labelJudulForm;
    @FXML private ComboBox<KategoriSampah> comboKategori;
    @FXML private TextField fieldNama;
    @FXML private TextField fieldHarga;
    @FXML private CheckBox checkAktif;
    @FXML private Label labelPesan;
    @FXML private Button tombolSimpan;
    @FXML private Button tombolBatal;

    @FXML private TextField fieldCari;
    @FXML private ComboBox<String> comboSaring;
    @FXML private TableView<JenisSampah> tabel;
    @FXML private TableColumn<JenisSampah, KategoriSampah> kolomKategori;
    @FXML private TableColumn<JenisSampah, String> kolomNama;
    @FXML private TableColumn<JenisSampah, BigDecimal> kolomHarga;
    @FXML private TableColumn<JenisSampah, String> kolomAktif;
    @FXML private Label labelRingkasan;
    @FXML private Button tombolUbah;
    @FXML private Button tombolHapus;

    private final ObservableList<JenisSampah> daftar =
        FXCollections.observableArrayList();
    private final FilteredList<JenisSampah> tersaring = new FilteredList<>(daftar);

    private JenisSampah sedangDiubah;  // null berarti form dalam mode tambah

    @FXML
    private void initialize() {

        KolomTabel.kategori(kolomKategori, JenisSampah::getKategori);
        KolomTabel.teks(kolomNama, JenisSampah::getNama);
        KolomTabel.angka(kolomHarga, JenisSampah::getHargaPerKg, FormatData::rupiah);
        KolomTabel.teks(kolomAktif, jenis -> jenis.isAktif() ? "Diterima" : "Nonaktif");

        SortedList<JenisSampah> terurut = new SortedList<>(tersaring);
        terurut.comparatorProperty().bind(tabel.comparatorProperty());
        tabel.setItems(terurut);

        comboKategori.getItems().setAll(KategoriSampah.values());

        comboSaring.getItems().add(SEMUA);
        for (KategoriSampah kategori : KategoriSampah.values()) {
            comboSaring.getItems().add(kategori.toString());
        }
        comboSaring.setValue(SEMUA);

        fieldCari.textProperty().addListener((nilai, lama, baru) -> saring());
        comboSaring.valueProperty().addListener((nilai, lama, baru) -> saring());

        hapusPesanSaatDiisi(
            labelPesan, comboKategori.valueProperty(),
            fieldNama.textProperty(), fieldHarga.textProperty()
        );

        var belumDipilih = tabel.getSelectionModel().selectedItemProperty().isNull();
        tombolUbah.disableProperty().bind(belumDipilih);
        tombolHapus.disableProperty().bind(belumDipilih);

        bersihkanForm();
    }

    @Override
    public void muatData() {
        muat(layanan.jenisSampah()::ambilSemua, this::tampilkan);
    }

    private void tampilkan(List<JenisSampah> data) {
        daftar.setAll(data);
        perbaruiRingkasan();
    }

    private void saring() {

        String kata = fieldCari.getText().trim().toLowerCase(Locale.ROOT);
        String kategori = comboSaring.getValue();

        tersaring.setPredicate(jenis ->
            jenis.getNama().toLowerCase(Locale.ROOT).contains(kata)
            && (kategori.equals(SEMUA)
                || kategori.equals(jenis.getKategori().toString()))
        );

        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {
        labelRingkasan.setText(tersaring.size() + " jenis sampah");
    }

    @FXML
    private void simpanJenis() {

        JenisSampah lama = sedangDiubah;
        KategoriSampah kategori = comboKategori.getValue();
        String nama = fieldNama.getText();
        boolean aktif = checkAktif.isSelected();
        BigDecimal harga;

        try {
            harga = FormatData.bacaRupiah(fieldHarga.getText(), "Harga per kg");
        } catch (ValidasiException e) {
            aturPesan(labelPesan, e.getMessage(), true);
            return;
        }

        simpan(
            () -> layanan.jenisSampah().simpan(lama, kategori, nama, harga, aktif),
            jenis -> {
                utama.beriTahu(
                    jenis.getNama() + (lama == null ? " ditambahkan." : " diubah.")
                );
                bersihkanForm();
                muatData();
            },
            labelPesan
        );
    }

    @FXML
    private void ubahJenis() {

        sedangDiubah = tabel.getSelectionModel().getSelectedItem();

        labelJudulForm.setText("Ubah jenis sampah");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        comboKategori.setValue(sedangDiubah.getKategori());
        fieldNama.setText(sedangDiubah.getNama());
        fieldHarga.setText(sedangDiubah.getHargaPerKg().toPlainString());
        checkAktif.setSelected(sedangDiubah.isAktif());

        aturPesan(labelPesan, "", false);
        fieldHarga.requestFocus();
        fieldHarga.selectAll();
    }

    @FXML
    private void hapusJenis() {

        JenisSampah jenis = tabel.getSelectionModel().getSelectedItem();

        boolean setuju = konfirmasi(
            "Hapus " + jenis.getNama() + " dari katalog?",
            "Jenis yang sudah dipakai pada setoran tidak dapat dihapus. "
                + "Jika sudah tidak diterima, nonaktifkan melalui tombol Ubah.",
            "Hapus"
        );

        if (!setuju) {
            return;
        }

        simpan(
            () -> {
                layanan.jenisSampah().hapus(jenis);
                return null;
            },
            hasil -> {
                utama.beriTahu(jenis.getNama() + " dihapus dari katalog.");

                if (jenis.equals(sedangDiubah)) {
                    bersihkanForm();
                }
                muatData();
            },
            null
        );
    }

    @FXML
    private void bersihkanForm() {

        sedangDiubah = null;

        labelJudulForm.setText("Tambah jenis sampah");
        tombolSimpan.setText("Simpan jenis");
        tombolBatal.setText("Bersihkan");

        comboKategori.setValue(KategoriSampah.KERTAS);
        fieldNama.clear();
        fieldHarga.clear();
        checkAktif.setSelected(true);

        aturPesan(labelPesan, "", false);
    }
}
