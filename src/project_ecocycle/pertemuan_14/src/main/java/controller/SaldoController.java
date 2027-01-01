package controller;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import exception.ValidasiException;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Nasabah;
import model.RincianSaldo;
import model.TransaksiSaldo;
import util.FormatData;
import util.KolomTabel;
import util.PilihanCombo;

// Halaman Saldo: melihat riwayat dan mencatat penarikan saldo nasabah
public class SaldoController extends HalamanController {

    @FXML private ComboBox<Nasabah> comboNasabah;
    @FXML private Label labelSaldo;
    @FXML private Label labelMasuk;
    @FXML private Label labelKeluar;
    @FXML private TextField fieldJumlah;
    @FXML private TextField fieldKeterangan;
    @FXML private Label labelPesan;

    @FXML private Label labelRiwayat;
    @FXML private TableView<TransaksiSaldo> tabel;
    @FXML private TableColumn<TransaksiSaldo, TransaksiSaldo> kolomTanggal;
    @FXML private TableColumn<TransaksiSaldo, String> kolomKeterangan;
    @FXML private TableColumn<TransaksiSaldo, BigDecimal> kolomMasuk;
    @FXML private TableColumn<TransaksiSaldo, BigDecimal> kolomKeluar;
    @FXML private TableColumn<TransaksiSaldo, BigDecimal> kolomSaldo;

    // Mencegah listener ComboBox berjalan ketika pilihannya diisi program
    private boolean sedangMengisi;

    private record DataSaldo(
            Nasabah nasabah, RincianSaldo rincian, List<TransaksiSaldo> riwayat) {
    }

    @FXML
    private void initialize() {

        KolomTabel.duaBaris(
            kolomTanggal,
            transaksi -> FormatData.tanggal(transaksi.tanggal().toLocalDate()),
            transaksi -> "pukul " + FormatData.jam(transaksi.tanggal().toLocalTime())
        );
        kolomTanggal.setComparator(Comparator.comparing(TransaksiSaldo::tanggal));
        KolomTabel.teks(kolomKeterangan, TransaksiSaldo::keterangan);
        KolomTabel.angka(kolomMasuk, TransaksiSaldo::masuk, SaldoController::kosongJikaNol);
        KolomTabel.angka(kolomKeluar, TransaksiSaldo::keluar, SaldoController::kosongJikaNol);
        KolomTabel.angka(kolomSaldo, TransaksiSaldo::saldoBerjalan, FormatData::rupiah);

        PilihanCombo.siapkan(comboNasabah);
        hapusPesanSaatDiisi(labelPesan, fieldJumlah.textProperty());

        comboNasabah.valueProperty().addListener((nilai, lama, baru) -> {
            if (!sedangMengisi) {
                aturPesan(labelPesan, "", false);
                muatSaldo();
            }
        });
    }

    private static String kosongJikaNol(BigDecimal nilai) {
        return nilai.signum() == 0 ? "" : FormatData.rupiah(nilai);
    }

    // Dipanggil dari halaman Nasabah melalui tombol Lihat saldo
    public void pilihNasabah(Nasabah nasabah) {
        isiPilihan(List.of(nasabah), nasabah);
    }

    @Override
    public void muatData() {
        muat(layanan.nasabah()::ambilSemua, data -> {
            isiPilihan(data, comboNasabah.getValue());
            muatSaldo();
        });
    }

    private void isiPilihan(List<Nasabah> data, Nasabah dipilih) {
        sedangMengisi = true;
        PilihanCombo.isi(comboNasabah, data, dipilih);
        sedangMengisi = false;
    }

    private void muatSaldo() {

        Nasabah nasabah = comboNasabah.getValue();

        if (nasabah == null) {
            kosongkan();
            return;
        }

        muat(
            () -> new DataSaldo(
                nasabah,
                layanan.saldo().ambilRincian(nasabah),
                layanan.saldo().ambilRiwayat(nasabah)
            ),
            this::tampilkan
        );
    }

    private void tampilkan(DataSaldo data) {

        // Diabaikan jika petugas sudah memilih nasabah lain selama data dimuat
        if (!data.nasabah().equals(comboNasabah.getValue())) {
            return;
        }

        labelSaldo.setText(FormatData.rupiah(data.rincian().saldo()));
        labelMasuk.setText(FormatData.rupiah(data.rincian().totalSetoran()));
        labelKeluar.setText(FormatData.rupiah(data.rincian().totalPenarikan()));
        labelRiwayat.setText("Riwayat saldo " + data.nasabah().getNama());
        tabel.getItems().setAll(data.riwayat());
    }

    private void kosongkan() {
        labelSaldo.setText("Rp0");
        labelMasuk.setText("Rp0");
        labelKeluar.setText("Rp0");
        labelRiwayat.setText("Riwayat saldo");
        tabel.getItems().clear();
    }

    @FXML
    private void tarikSaldo() {

        Nasabah nasabah = comboNasabah.getValue();
        String keterangan = fieldKeterangan.getText();
        BigDecimal jumlah;

        try {
            if (nasabah == null) {
                throw new ValidasiException("Pilih nasabah terlebih dahulu.");
            }

            jumlah = FormatData.bacaRupiah(fieldJumlah.getText(), "Jumlah penarikan");

        } catch (ValidasiException e) {
            aturPesan(labelPesan, e.getMessage(), true);
            return;
        }

        // Penarikan tidak dapat dibatalkan, jadi jumlahnya ditanyakan ulang
        boolean setuju = konfirmasi(
            "Tarik " + FormatData.rupiah(jumlah) + " dari saldo "
                + nasabah.getNama() + "?",
            "Penarikan yang sudah dicatat tidak dapat diubah atau dihapus.",
            "Tarik saldo"
        );

        if (!setuju) {
            return;
        }

        simpan(
            () -> {
                layanan.saldo().tarik(nasabah, jumlah, keterangan);
                return null;
            },
            hasil -> {
                utama.beriTahu(
                    "Penarikan " + FormatData.rupiah(jumlah) + " untuk "
                    + nasabah.getNama() + " dicatat."
                );
                fieldJumlah.clear();
                fieldKeterangan.clear();
                muatSaldo();
            },
            labelPesan
        );
    }
}
