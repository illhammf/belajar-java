package _08_fxml;

import java.util.Optional;

import _05_tableview.SetoranSampah; // Class data dari materi 05 digunakan kembali
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class SetoranController {

    private static final PseudoClass SALAH =
        PseudoClass.getPseudoClass("salah");

    private final ObservableList<SetoranSampah> daftarSetoran =
        FXCollections.observableArrayList();

    // 1. Nama atribut harus sama dengan fx:id di file FXML
    @FXML private TextField fieldNama;
    @FXML private ComboBox<String> comboJenis;
    @FXML private TextField fieldBerat;
    @FXML private Button buttonHapus;
    @FXML private Label labelPesan;
    @FXML private TableView<SetoranSampah> tabel;
    @FXML private TableColumn<SetoranSampah, Double> kolomTotal;
    @FXML private Label labelRingkasan;

    // 2. Dipanggil otomatis setelah semua komponen FXML selesai dibuat
    @FXML
    private void initialize() {

        comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
        comboJenis.setValue("Kertas");

        tampilkanSebagaiRupiah(kolomTotal);
        tabel.setItems(daftarSetoran);

        buttonHapus.disableProperty().bind(
            tabel.getSelectionModel().selectedItemProperty().isNull()
        );

        ListChangeListener<SetoranSampah> pemantau =
            perubahan -> perbaruiRingkasan();
        daftarSetoran.addListener(pemantau);

        // Data contoh
        daftarSetoran.addAll(
            new SetoranSampah("Budi Santoso", "Kertas", 5),
            new SetoranSampah("Siti Aminah", "Botol PET", 2.5),
            new SetoranSampah("Andi Pratama", "Plastik", 10)
        );
    }

    // 3. Dipanggil oleh onAction="#tambahSetoran" di file FXML
    @FXML
    private void tambahSetoran() {

        try {
            SetoranSampah setoran = new SetoranSampah(
                fieldNama.getText().trim(),
                comboJenis.getValue(),
                bacaBerat()
            );

            daftarSetoran.add(setoran);

            bersihkanForm();
            tampilkanPesan(
                "Setoran " + setoran.getNama() + " ditambahkan.", false
            );

        } catch (IllegalArgumentException e) {
            tampilkanPesan(e.getMessage(), true);
        }
    }

    @FXML
    private void hapusSetoran() {

        SetoranSampah setoran = tabel.getSelectionModel().getSelectedItem();

        if (mintaKonfirmasiHapus(setoran)) {
            daftarSetoran.remove(setoran);

            bersihkanForm();
            tampilkanPesan(
                "Setoran " + setoran.getNama() + " dihapus.", false
            );
        }
    }

    @FXML
    private void bersihkanForm() {

        tabel.getSelectionModel().clearSelection();

        fieldNama.clear();
        comboJenis.setValue("Kertas");
        fieldBerat.clear();

        tampilkanPesan("", false);
        fieldNama.requestFocus();
    }

    private boolean mintaKonfirmasiHapus(SetoranSampah setoran) {

        ButtonType tombolHapus = new ButtonType("Hapus", ButtonData.OK_DONE);
        ButtonType tombolBatal = new ButtonType("Batal", ButtonData.CANCEL_CLOSE);

        Alert alert = new Alert(
            AlertType.CONFIRMATION,
            "Data yang dihapus tidak dapat dikembalikan.",
            tombolHapus, tombolBatal
        );
        alert.initOwner(tabel.getScene().getWindow());
        alert.setTitle("Hapus Setoran");
        alert.setHeaderText("Hapus setoran " + setoran.getNama() + "?");

        Optional<ButtonType> hasil = alert.showAndWait();

        return hasil.isPresent() && hasil.get() == tombolHapus;
    }

    // Input yang bukan angka dianggap 0, lalu ditolak oleh SetoranSampah
    private double bacaBerat() {

        try {
            return Double.parseDouble(
                fieldBerat.getText().trim().replace(',', '.')
            );

        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void perbaruiRingkasan() {

        double totalNilai = 0;

        for (SetoranSampah setoran : daftarSetoran) {
            totalNilai += setoran.getTotal();
        }

        labelRingkasan.setText(
            "Jumlah setoran: " + daftarSetoran.size()
            + "   |   Total nilai: " + formatRupiah(totalNilai)
        );
    }

    // Warna pesan ditentukan oleh .pesan dan .pesan:salah di ecocycle.css
    private void tampilkanPesan(String pesan, boolean salah) {
        labelPesan.setText(pesan);
        labelPesan.pseudoClassStateChanged(SALAH, salah);
    }

    private void tampilkanSebagaiRupiah(
            TableColumn<SetoranSampah, Double> kolom) {

        kolom.setCellFactory(kolomTabel -> new TableCell<>() {

            @Override
            protected void updateItem(Double nilai, boolean kosong) {
                super.updateItem(nilai, kosong);
                setText(kosong || nilai == null ? "" : formatRupiah(nilai));
            }
        });
    }

    private String formatRupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(',', '.');
    }
}
