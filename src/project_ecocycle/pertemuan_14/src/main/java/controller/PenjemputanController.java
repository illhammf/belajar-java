package controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;

import exception.ValidasiException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Nasabah;
import model.Penjemputan;
import model.StatusPenjemputan;
import util.FormatData;
import util.KolomTabel;
import util.PilihanCombo;

// Halaman Penjemputan: mengatur jadwal penjemputan sampah
public class PenjemputanController extends HalamanController {

    private static final String SEMUA = "Semua status";

    @FXML private Label labelJudulForm;
    @FXML private ComboBox<Nasabah> comboNasabah;
    @FXML private DatePicker pilihTanggal;
    @FXML private TextField fieldJam;
    @FXML private TextField fieldAlamat;
    @FXML private TextField fieldCatatan;
    @FXML private Label labelPesan;
    @FXML private Button tombolSimpan;
    @FXML private Button tombolBatal;

    @FXML private ComboBox<String> comboStatus;
    @FXML private TableView<Penjemputan> tabel;
    @FXML private TableColumn<Penjemputan, Penjemputan> kolomJadwal;
    @FXML private TableColumn<Penjemputan, Penjemputan> kolomNasabah;
    @FXML private TableColumn<Penjemputan, String> kolomCatatan;
    @FXML private TableColumn<Penjemputan, StatusPenjemputan> kolomStatus;
    @FXML private Label labelRingkasan;
    @FXML private Button tombolSelesai;
    @FXML private Button tombolUbah;
    @FXML private Button tombolBatalkan;

    private final ObservableList<Penjemputan> daftar =
        FXCollections.observableArrayList();
    private final FilteredList<Penjemputan> tersaring = new FilteredList<>(daftar);

    private int idDiubah;  // 0 berarti membuat jadwal baru

    private record DataHalaman(List<Nasabah> nasabah, List<Penjemputan> jadwal) {
    }

    @FXML
    private void initialize() {
        siapkanForm();
        siapkanTabel();
        bersihkanForm();
    }

    private void siapkanForm() {

        PilihanCombo.siapkan(comboNasabah);

        // Alamat nasabah otomatis disalin, tetapi tetap dapat diganti
        comboNasabah.valueProperty().addListener((nilai, lama, baru) -> {
            if (baru != null && !baru.equals(lama)) {
                fieldAlamat.setText(baru.getAlamat());
            }
        });

        hapusPesanSaatDiisi(
            labelPesan, comboNasabah.valueProperty(), pilihTanggal.valueProperty(),
            fieldJam.textProperty(), fieldAlamat.textProperty()
        );

        // Tanggal yang sudah lewat tidak dapat dipilih di kalender
        pilihTanggal.setDayCellFactory(kalender -> new DateCell() {
            @Override
            public void updateItem(LocalDate tanggal, boolean kosong) {
                super.updateItem(tanggal, kosong);
                setDisable(kosong || tanggal.isBefore(LocalDate.now()));
            }
        });
    }

    private void siapkanTabel() {

        KolomTabel.duaBaris(
            kolomJadwal,
            jadwal -> FormatData.tanggal(jadwal.getTanggal()),
            jadwal -> "pukul " + FormatData.jam(jadwal.getJam())
        );
        KolomTabel.duaBaris(
            kolomNasabah,
            jadwal -> jadwal.getNasabah().getNama(),
            Penjemputan::getAlamat
        );

        // Diurutkan menurut waktunya, bukan menurut teks tanggalnya
        kolomJadwal.setComparator(
            Comparator.comparing(Penjemputan::getTanggal)
                .thenComparing(Penjemputan::getJam)
        );

        KolomTabel.teks(kolomCatatan, jadwal -> FormatData.atauKosong(jadwal.getCatatan()));
        KolomTabel.status(kolomStatus, Penjemputan::getStatus);

        SortedList<Penjemputan> terurut = new SortedList<>(tersaring);
        terurut.comparatorProperty().bind(tabel.comparatorProperty());
        tabel.setItems(terurut);

        // Jadwal yang sudah selesai atau dibatalkan tidak dapat diubah lagi
        tabel.getSelectionModel().selectedItemProperty().addListener(
            (nilai, lama, baru) -> {
                boolean terkunci = baru == null || !baru.isDijadwalkan();
                tombolSelesai.setDisable(terkunci);
                tombolUbah.setDisable(terkunci);
                tombolBatalkan.setDisable(terkunci);
            }
        );

        comboStatus.getItems().add(SEMUA);
        for (StatusPenjemputan status : StatusPenjemputan.values()) {
            comboStatus.getItems().add(status.toString());
        }
        comboStatus.setValue(SEMUA);
        comboStatus.valueProperty().addListener((nilai, lama, baru) -> saring());
    }

    @Override
    public void muatData() {
        muat(
            () -> new DataHalaman(
                layanan.nasabah().ambilSemua(),
                layanan.penjemputan().ambilSemua()
            ),
            this::tampilkan
        );
    }

    private void tampilkan(DataHalaman data) {

        // Mengisi ulang ComboBox ikut menyalin alamat nasabah, sehingga alamat
        // yang sudah diketik diingat dulu lalu dikembalikan.
        String alamat = fieldAlamat.getText();
        PilihanCombo.isi(comboNasabah, data.nasabah(), comboNasabah.getValue());
        fieldAlamat.setText(alamat);

        daftar.setAll(data.jadwal());
        perbaruiRingkasan();
    }

    private void saring() {

        String status = comboStatus.getValue();

        tersaring.setPredicate(jadwal ->
            status.equals(SEMUA) || status.equals(jadwal.getStatus().toString())
        );

        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {

        long terlambat = tersaring.stream().filter(Penjemputan::isTerlambat).count();

        labelRingkasan.setText(
            tersaring.size() + " penjemputan"
            + (terlambat == 0 ? "" : ", " + terlambat + " melewati jadwal")
        );
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    @FXML
    private void simpanJadwal() {

        int id = idDiubah;
        Nasabah nasabah = comboNasabah.getValue();
        LocalDate tanggal = pilihTanggal.getValue();
        String alamat = fieldAlamat.getText();
        String catatan = fieldCatatan.getText();
        LocalTime jam;

        try {
            if (nasabah == null) {
                throw new ValidasiException("Pilih nasabah terlebih dahulu.");
            }

            jam = FormatData.bacaJam(fieldJam.getText());

        } catch (ValidasiException e) {
            aturPesan(labelPesan, e.getMessage(), true);
            return;
        }

        simpan(
            () -> layanan.penjemputan()
                .simpan(id, nasabah, tanggal, jam, alamat, catatan),
            jadwal -> {
                utama.beriTahu(
                    "Penjemputan " + jadwal.getNasabah().getNama() + " pada "
                    + FormatData.tanggal(jadwal.getTanggal())
                    + (id == 0 ? " dijadwalkan." : " diubah.")
                );
                bersihkanForm();
                muatData();
            },
            labelPesan
        );
    }

    @FXML
    private void ubahJadwal() {

        Penjemputan jadwal = tabel.getSelectionModel().getSelectedItem();
        idDiubah = jadwal.getId();

        labelJudulForm.setText("Ubah jadwal");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        comboNasabah.setValue(jadwal.getNasabah());
        pilihTanggal.setValue(jadwal.getTanggal());
        fieldJam.setText(FormatData.jam(jadwal.getJam()));
        fieldAlamat.setText(jadwal.getAlamat());
        fieldCatatan.setText(jadwal.getCatatan());

        aturPesan(labelPesan, "", false);
    }

    @FXML
    private void selesaikanJadwal() {

        Penjemputan jadwal = tabel.getSelectionModel().getSelectedItem();

        ubahStatus(
            jadwal,
            () -> layanan.penjemputan().selesaikan(jadwal),
            "Penjemputan " + jadwal.getNasabah().getNama() + " selesai."
        );
    }

    @FXML
    private void batalkanJadwal() {

        Penjemputan jadwal = tabel.getSelectionModel().getSelectedItem();

        boolean setuju = konfirmasi(
            "Batalkan penjemputan " + jadwal.getNasabah().getNama() + "?",
            "Jadwal " + FormatData.tanggal(jadwal.getTanggal()) + " pukul "
                + FormatData.jam(jadwal.getJam())
                + " tetap tercatat dengan status Dibatalkan.",
            "Batalkan penjemputan"
        );

        if (setuju) {
            ubahStatus(
                jadwal,
                () -> layanan.penjemputan().batalkan(jadwal),
                "Penjemputan " + jadwal.getNasabah().getNama() + " dibatalkan."
            );
        }
    }

    private void ubahStatus(Penjemputan jadwal, Runnable pekerjaan, String pesan) {
        simpan(
            () -> {
                pekerjaan.run();
                return null;
            },
            hasil -> {
                utama.beriTahu(pesan);

                if (idDiubah == jadwal.getId()) {
                    bersihkanForm();
                }
                muatData();
            },
            null
        );
    }

    @FXML
    private void bersihkanForm() {

        idDiubah = 0;

        labelJudulForm.setText("Jadwalkan penjemputan");
        tombolSimpan.setText("Simpan jadwal");
        tombolBatal.setText("Bersihkan");

        comboNasabah.setValue(null);
        pilihTanggal.setValue(LocalDate.now().plusDays(1));
        fieldJam.setText("09.00");
        fieldAlamat.clear();
        fieldCatatan.clear();

        aturPesan(labelPesan, "", false);
    }
}
