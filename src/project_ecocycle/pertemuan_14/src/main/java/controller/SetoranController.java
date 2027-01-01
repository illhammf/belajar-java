package controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import exception.ValidasiException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import model.JenisSampah;
import model.KategoriSampah;
import model.Nasabah;
import model.SetoranSampah;
import model.StatusSetoran;
import util.FormatData;
import util.KolomTabel;
import util.PilihanCombo;

// Halaman Setoran: mencatat, mencari, mengubah, dan menghapus setoran
public class SetoranController extends HalamanController {

    private static final String SEMUA_KATEGORI = "Semua kategori";
    private static final String SEMUA_STATUS = "Semua status";

    // Panel timbangan
    @FXML private Label labelBerat;
    @FXML private Label labelHarga;
    @FXML private Label labelNilai;

    // Form
    @FXML private Label labelJudulForm;
    @FXML private ComboBox<Nasabah> comboNasabah;
    @FXML private ToggleGroup grupKategori;
    @FXML private ToggleButton toggleKertas;
    @FXML private ToggleButton togglePlastik;
    @FXML private ToggleButton togglePet;
    @FXML private ComboBox<JenisSampah> comboJenis;
    @FXML private TextField fieldBerat;
    @FXML private TextField fieldHarga;
    @FXML private Label labelPesan;
    @FXML private Button tombolSimpan;
    @FXML private Button tombolBatal;

    // Tabel
    @FXML private TextField fieldCari;
    @FXML private ComboBox<String> comboKategori;
    @FXML private ComboBox<String> comboStatus;
    @FXML private TableView<SetoranSampah> tabel;
    @FXML private TableColumn<SetoranSampah, SetoranSampah> kolomNasabah;
    @FXML private TableColumn<SetoranSampah, SetoranSampah> kolomSampah;
    @FXML private TableColumn<SetoranSampah, BigDecimal> kolomBerat;
    @FXML private TableColumn<SetoranSampah, BigDecimal> kolomNilai;
    @FXML private TableColumn<SetoranSampah, StatusSetoran> kolomStatus;
    @FXML private Label labelRingkasan;
    @FXML private Button tombolUbah;
    @FXML private Button tombolHapus;

    private final ObservableList<SetoranSampah> daftar =
        FXCollections.observableArrayList();

    // FilteredList menampilkan sebagian isi daftar tanpa menghapus sisanya
    private final FilteredList<SetoranSampah> tersaring = new FilteredList<>(daftar);

    private List<JenisSampah> katalog = List.of();
    private SetoranSampah sedangDiubah;  // null berarti form dalam mode tambah

    private record DataHalaman(
            List<Nasabah> nasabah,
            List<JenisSampah> katalog,
            List<SetoranSampah> setoran) {
    }

    // ==========================================
    // PERSIAPAN
    // ==========================================

    @FXML
    private void initialize() {
        siapkanForm();
        siapkanTabel();
        siapkanPenyaring();
        bersihkanForm();
    }

    private void siapkanForm() {

        // userData menghubungkan setiap tombol dengan kategorinya
        toggleKertas.setUserData(KategoriSampah.KERTAS);
        togglePlastik.setUserData(KategoriSampah.PLASTIK);
        togglePet.setUserData(KategoriSampah.BOTOL_PET);

        grupKategori.selectedToggleProperty().addListener((nilai, lama, baru) -> {
            if (baru == null) {
                lama.setSelected(true);  // Selalu ada satu kategori yang dipilih
            } else {
                isiPilihanJenis(null);
            }
        });

        // Memilih jenis otomatis mengisi harga dari katalog
        comboJenis.valueProperty().addListener((nilai, lama, baru) -> {
            if (baru != null) {
                fieldHarga.setText(baru.getHargaPerKg().toPlainString());
            }
        });

        // Timbangan dihitung ulang setiap kali berat atau harga diketik
        fieldBerat.textProperty().addListener((nilai, lama, baru) -> perbaruiTimbangan());
        fieldHarga.textProperty().addListener((nilai, lama, baru) -> perbaruiTimbangan());

        PilihanCombo.siapkan(comboNasabah);
        PilihanCombo.siapkan(comboJenis);

        hapusPesanSaatDiisi(
            labelPesan, comboNasabah.valueProperty(), comboJenis.valueProperty(),
            fieldBerat.textProperty(), fieldHarga.textProperty()
        );
    }

    private void siapkanTabel() {

        KolomTabel.duaBaris(
            kolomNasabah,
            setoran -> setoran.getNasabah().getNama(),
            setoran -> FormatData.waktu(setoran.getTanggal())
        );
        KolomTabel.duaBaris(
            kolomSampah,
            setoran -> setoran.getJenis().getNama(),
            setoran -> setoran.getKategori().toString(),
            SetoranSampah::getKategori
        );
        KolomTabel.angka(kolomBerat, SetoranSampah::getBerat, FormatData::berat);
        KolomTabel.angka(kolomNilai, SetoranSampah::hitungNilaiSetoran, FormatData::rupiah);
        KolomTabel.status(kolomStatus, SetoranSampah::getStatus);

        // SortedList membuat tabel tetap dapat diurutkan walaupun disaring
        SortedList<SetoranSampah> terurut = new SortedList<>(tersaring);
        terurut.comparatorProperty().bind(tabel.comparatorProperty());
        tabel.setItems(terurut);

        // Setoran yang sudah selesai dikunci, jadi tombolnya dinonaktifkan
        tabel.getSelectionModel().selectedItemProperty().addListener(
            (nilai, lama, baru) -> {
                boolean terkunci = baru == null || !baru.isMenunggu();
                tombolUbah.setDisable(terkunci);
                tombolHapus.setDisable(terkunci);
            }
        );
    }

    private void siapkanPenyaring() {

        comboKategori.getItems().add(SEMUA_KATEGORI);
        for (KategoriSampah kategori : KategoriSampah.values()) {
            comboKategori.getItems().add(kategori.toString());
        }

        comboStatus.getItems().add(SEMUA_STATUS);
        for (StatusSetoran status : StatusSetoran.values()) {
            comboStatus.getItems().add(status.toString());
        }

        comboKategori.setValue(SEMUA_KATEGORI);
        comboStatus.setValue(SEMUA_STATUS);

        fieldCari.textProperty().addListener((nilai, lama, baru) -> saring());
        comboKategori.valueProperty().addListener((nilai, lama, baru) -> saring());
        comboStatus.valueProperty().addListener((nilai, lama, baru) -> saring());
    }

    // ==========================================
    // MEMUAT DAN MENYARING DATA
    // ==========================================

    @Override
    public void muatData() {
        muat(
            () -> new DataHalaman(
                layanan.nasabah().ambilSemua(),
                layanan.jenisSampah().ambilSemua(),
                layanan.setoran().ambilSemua()
            ),
            this::tampilkan
        );
    }

    private void tampilkan(DataHalaman data) {

        // Isian pengguna diingat dulu karena mengganti isi ComboBox menghapusnya
        JenisSampah jenisDipilih = comboJenis.getValue();
        String hargaDiketik = fieldHarga.getText();

        PilihanCombo.isi(comboNasabah, data.nasabah(), comboNasabah.getValue());

        katalog = data.katalog();
        isiPilihanJenis(jenisDipilih);

        // Harga yang sudah diketik tidak ditimpa selama jenisnya tidak berganti
        if (jenisDipilih != null && Objects.equals(comboJenis.getValue(), jenisDipilih)) {
            fieldHarga.setText(hargaDiketik);
        }

        daftar.setAll(data.setoran());
        perbaruiRingkasan();
    }

    private void isiPilihanJenis(JenisSampah dipilih) {

        KategoriSampah kategori =
            (KategoriSampah) grupKategori.getSelectedToggle().getUserData();

        // Jenis nonaktif disembunyikan, kecuali yang sedang dipakai setoran ini
        List<JenisSampah> pilihan = katalog.stream()
            .filter(jenis -> jenis.getKategori() == kategori)
            .filter(jenis -> jenis.isAktif() || jenis.equals(dipilih))
            .toList();

        PilihanCombo.isi(comboJenis, pilihan, dipilih);

        if (comboJenis.getValue() == null) {
            fieldHarga.clear();
        }
    }

    private void saring() {

        String kata = fieldCari.getText().trim().toLowerCase(Locale.ROOT);
        String kategori = comboKategori.getValue();
        String status = comboStatus.getValue();

        // Predicate: fungsi yang menjawab apakah sebuah baris ditampilkan
        tersaring.setPredicate(setoran ->
            (setoran.getNasabah().getNama() + " " + setoran.getJenis().getNama())
                .toLowerCase(Locale.ROOT).contains(kata)
            && (kategori.equals(SEMUA_KATEGORI)
                || kategori.equals(setoran.getKategori().toString()))
            && (status.equals(SEMUA_STATUS)
                || status.equals(setoran.getStatus().toString()))
        );

        perbaruiRingkasan();
    }

    // Dihitung dari baris yang sedang tampil
    private void perbaruiRingkasan() {

        BigDecimal berat = BigDecimal.ZERO;
        BigDecimal nilai = BigDecimal.ZERO;

        for (SetoranSampah setoran : tersaring) {
            berat = berat.add(setoran.getBerat());
            nilai = nilai.add(setoran.hitungNilaiSetoran());
        }

        labelRingkasan.setText(
            tersaring.size() + " setoran, " + FormatData.berat(berat)
            + ", " + FormatData.rupiah(nilai)
        );
    }

    // ==========================================
    // PANEL TIMBANGAN
    // ==========================================

    private void perbaruiTimbangan() {

        BigDecimal berat = BigDecimal.ZERO;
        BigDecimal harga = BigDecimal.ZERO;

        // Ketika angkanya belum lengkap diketik, timbangan menampilkan nol
        try {
            berat = FormatData.bacaBerat(fieldBerat.getText());
        } catch (ValidasiException e) {
            // Dibiarkan. Pesannya baru ditampilkan ketika tombol simpan diklik.
        }

        try {
            harga = FormatData.bacaRupiah(fieldHarga.getText(), "Harga");
        } catch (ValidasiException e) {
            // Dibiarkan, sama seperti berat
        }

        labelBerat.setText(FormatData.beratTimbangan(berat));
        labelHarga.setText("x " + FormatData.rupiah(harga) + " per kg");
        labelNilai.setText(FormatData.rupiah(
            berat.multiply(harga).setScale(0, RoundingMode.HALF_UP)
        ));
    }

    // ==========================================
    // SIMPAN, UBAH, HAPUS
    // ==========================================

    @FXML
    private void simpanSetoran() {

        // Nilai form dibaca di thread JavaFX, sebelum pekerjaan database dimulai
        Nasabah nasabah = comboNasabah.getValue();
        JenisSampah jenis = comboJenis.getValue();
        SetoranSampah lama = sedangDiubah;
        BigDecimal berat;
        BigDecimal harga;

        try {
            if (nasabah == null) {
                throw new ValidasiException("Pilih nasabah terlebih dahulu.");
            }

            if (jenis == null) {
                throw new ValidasiException("Pilih jenis sampah terlebih dahulu.");
            }

            berat = FormatData.bacaBerat(fieldBerat.getText());
            harga = FormatData.bacaRupiah(fieldHarga.getText(), "Harga per kg");

        } catch (ValidasiException e) {
            aturPesan(labelPesan, e.getMessage(), true);
            return;
        }

        simpan(
            () -> lama == null
                ? layanan.setoran().tambah(nasabah, jenis, berat, harga)
                : layanan.setoran().ubah(lama, jenis, berat, harga),
            setoran -> {
                utama.beriTahu(
                    "Setoran " + setoran.getNasabah().getNama() + " senilai "
                    + FormatData.rupiah(setoran.hitungNilaiSetoran())
                    + (lama == null ? " disimpan." : " diubah.")
                );
                bersihkanForm();
                muatData();
            },
            labelPesan
        );
    }

    @FXML
    private void ubahSetoran() {

        SetoranSampah setoran = tabel.getSelectionModel().getSelectedItem();
        sedangDiubah = setoran;

        labelJudulForm.setText("Ubah setoran");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        // Pemilik setoran tidak boleh diganti
        comboNasabah.setValue(setoran.getNasabah());
        comboNasabah.setDisable(true);

        for (var toggle : grupKategori.getToggles()) {
            if (toggle.getUserData() == setoran.getKategori()) {
                toggle.setSelected(true);
            }
        }

        isiPilihanJenis(setoran.getJenis());
        fieldBerat.setText(setoran.getBerat().toPlainString().replace('.', ','));
        fieldHarga.setText(setoran.getHargaPerKg().toPlainString());

        aturPesan(labelPesan, "", false);
        fieldBerat.requestFocus();
        fieldBerat.selectAll();
    }

    @FXML
    private void hapusSetoran() {

        SetoranSampah setoran = tabel.getSelectionModel().getSelectedItem();

        boolean setuju = konfirmasi(
            "Hapus setoran " + setoran.getNasabah().getNama() + "?",
            setoran.getJenis().getNama() + " seberat "
                + FormatData.berat(setoran.getBerat()) + " senilai "
                + FormatData.rupiah(setoran.hitungNilaiSetoran())
                + " akan dihapus dan saldo nasabah berkurang.",
            "Hapus"
        );

        if (!setuju) {
            return;
        }

        simpan(
            () -> {
                layanan.setoran().hapus(setoran);
                return null;
            },
            hasil -> {
                utama.beriTahu("Setoran " + setoran.getNasabah().getNama() + " dihapus.");

                // Jika setoran yang dihapus sedang dibuka di form, tutup formnya
                if (sedangDiubah != null && sedangDiubah.getId() == setoran.getId()) {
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

        labelJudulForm.setText("Catat setoran");
        tombolSimpan.setText("Simpan setoran");
        tombolBatal.setText("Bersihkan");

        comboNasabah.setDisable(false);
        comboNasabah.setValue(null);
        comboJenis.setValue(null);
        fieldBerat.clear();
        fieldHarga.clear();

        aturPesan(labelPesan, "", false);
        perbaruiTimbangan();
    }
}
