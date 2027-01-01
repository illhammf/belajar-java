package controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.Nasabah;
import util.FormatData;
import util.KolomTabel;

// Halaman Nasabah: menambah, mencari, mengubah, dan menghapus nasabah
public class NasabahController extends HalamanController {

    @FXML private Label labelJudulForm;
    @FXML private TextField fieldNama;
    @FXML private TextField fieldNoHp;
    @FXML private TextArea areaAlamat;
    @FXML private Label labelPesan;
    @FXML private Button tombolSimpan;
    @FXML private Button tombolBatal;

    @FXML private TextField fieldCari;
    @FXML private TableView<Nasabah> tabel;
    @FXML private TableColumn<Nasabah, String> kolomNama;
    @FXML private TableColumn<Nasabah, String> kolomNoHp;
    @FXML private TableColumn<Nasabah, String> kolomAlamat;
    @FXML private TableColumn<Nasabah, Integer> kolomSetoran;
    @FXML private TableColumn<Nasabah, BigDecimal> kolomSaldo;
    @FXML private Label labelRingkasan;
    @FXML private Button tombolUbah;
    @FXML private Button tombolHapus;
    @FXML private Button tombolSaldo;

    private final ObservableList<Nasabah> daftar = FXCollections.observableArrayList();
    private final FilteredList<Nasabah> tersaring = new FilteredList<>(daftar);

    private int idDiubah;  // 0 berarti form dalam mode tambah

    @FXML
    private void initialize() {

        KolomTabel.teks(kolomNama, Nasabah::getNama);
        KolomTabel.teks(kolomNoHp, n -> FormatData.atauKosong(n.getNoHp()));
        KolomTabel.teks(kolomAlamat, n -> FormatData.atauKosong(n.getAlamat()));
        KolomTabel.angka(kolomSetoran, Nasabah::getJumlahSetoran, String::valueOf);
        KolomTabel.angka(kolomSaldo, Nasabah::getSaldo, FormatData::rupiah);

        SortedList<Nasabah> terurut = new SortedList<>(tersaring);
        terurut.comparatorProperty().bind(tabel.comparatorProperty());
        tabel.setItems(terurut);

        fieldCari.textProperty().addListener((nilai, lama, baru) -> saring());
        hapusPesanSaatDiisi(
            labelPesan, fieldNama.textProperty(), fieldNoHp.textProperty()
        );

        // Tombol hanya aktif ketika ada baris yang dipilih
        var belumDipilih = tabel.getSelectionModel().selectedItemProperty().isNull();
        tombolUbah.disableProperty().bind(belumDipilih);
        tombolHapus.disableProperty().bind(belumDipilih);
        tombolSaldo.disableProperty().bind(belumDipilih);

        bersihkanForm();
    }

    @Override
    public void muatData() {
        muat(layanan.nasabah()::ambilSemua, this::tampilkan);
    }

    private void tampilkan(List<Nasabah> data) {
        daftar.setAll(data);
        perbaruiRingkasan();
    }

    private void saring() {

        String kata = fieldCari.getText().trim().toLowerCase(Locale.ROOT);

        tersaring.setPredicate(nasabah ->
            (nasabah.getNama() + " " + nasabah.getNoHp() + " " + nasabah.getAlamat())
                .toLowerCase(Locale.ROOT).contains(kata)
        );

        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {

        BigDecimal saldo = tersaring.stream()
            .map(Nasabah::getSaldo)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        labelRingkasan.setText(
            tersaring.size() + " nasabah, total saldo " + FormatData.rupiah(saldo)
        );
    }

    @FXML
    private void simpanNasabah() {

        int id = idDiubah;
        String nama = fieldNama.getText();
        String noHp = fieldNoHp.getText();
        String alamat = areaAlamat.getText();

        simpan(
            () -> layanan.nasabah().simpan(id, nama, noHp, alamat),
            nasabah -> {
                utama.beriTahu(
                    "Data " + nasabah.getNama() + (id == 0 ? " disimpan." : " diubah.")
                );
                bersihkanForm();
                muatData();
            },
            labelPesan
        );
    }

    @FXML
    private void ubahNasabah() {

        Nasabah nasabah = tabel.getSelectionModel().getSelectedItem();
        idDiubah = nasabah.getId();

        labelJudulForm.setText("Ubah nasabah");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        fieldNama.setText(nasabah.getNama());
        fieldNoHp.setText(nasabah.getNoHp());
        areaAlamat.setText(nasabah.getAlamat());

        aturPesan(labelPesan, "", false);
        fieldNama.requestFocus();
    }

    @FXML
    private void hapusNasabah() {

        Nasabah nasabah = tabel.getSelectionModel().getSelectedItem();

        boolean setuju = konfirmasi(
            "Hapus nasabah " + nasabah.getNama() + "?",
            "Nasabah yang sudah memiliki setoran, penarikan, atau jadwal "
                + "penjemputan tidak dapat dihapus.",
            "Hapus"
        );

        if (!setuju) {
            return;
        }

        simpan(
            () -> {
                layanan.nasabah().hapus(nasabah);
                return null;
            },
            hasil -> {
                utama.beriTahu("Nasabah " + nasabah.getNama() + " dihapus.");

                if (idDiubah == nasabah.getId()) {
                    bersihkanForm();
                }
                muatData();
            },
            null
        );
    }

    // Membuka halaman Saldo dengan nasabah yang sama sudah terpilih
    @FXML
    private void lihatSaldo() {

        Nasabah nasabah = tabel.getSelectionModel().getSelectedItem();

        utama.buka("saldo", halaman ->
            ((SaldoController) halaman).pilihNasabah(nasabah)
        );
    }

    @FXML
    private void bersihkanForm() {

        idDiubah = 0;

        labelJudulForm.setText("Tambah nasabah");
        tombolSimpan.setText("Simpan nasabah");
        tombolBatal.setText("Bersihkan");

        fieldNama.clear();
        fieldNoHp.clear();
        areaAlamat.clear();

        aturPesan(labelPesan, "", false);
    }
}
