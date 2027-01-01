package _06_dialog_alert;

import java.util.Optional;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DialogAlertDemo extends Application {

    private final ListView<Nasabah> daftarNasabah = new ListView<>();

    // Jendela utama disimpan agar dialog selalu tampil di atasnya
    private Stage jendelaUtama;

    @Override
    public void start(Stage stage) {

        jendelaUtama = stage;

        // Data contoh
        daftarNasabah.getItems().addAll(
            new Nasabah("Budi Santoso", "Dijemput", 25000),
            new Nasabah("Siti Aminah", "Antar Sendiri", 0),
            new Nasabah("Andi Pratama", "Dijemput", 12000)
        );

        Button buttonTambah = new Button("Tambah Nasabah");
        Button buttonLayanan = new Button("Ubah Layanan");
        Button buttonHapus = new Button("Hapus Nasabah");

        buttonTambah.setOnAction(event -> tambahNasabah());
        buttonLayanan.setOnAction(event -> ubahLayanan());
        buttonHapus.setOnAction(event -> hapusNasabah());

        HBox boxTombol = new HBox(
            10, buttonTambah, buttonLayanan, buttonHapus
        );

        VBox root = new VBox(
            15, new Label("Daftar Nasabah EcoCycle:"), daftarNasabah, boxTombol
        );
        root.setPadding(new Insets(20));
        VBox.setVgrow(daftarNasabah, Priority.ALWAYS);

        // 6. Meminta konfirmasi ketika jendela akan ditutup
        stage.setOnCloseRequest(event -> {

            boolean yakin = mintaKonfirmasi(
                "Keluar", "Keluar dari aplikasi?",
                "Perubahan data tidak disimpan.", "Keluar"
            );

            if (!yakin) {
                event.consume(); // Membatalkan penutupan jendela
            }
        });

        Scene scene = new Scene(root, 520, 360);

        stage.setTitle("Belajar JavaFX - Dialog dan Alert");
        stage.setScene(scene);
        stage.show();
    }

    // 1. TextInputDialog: meminta satu input teks
    private void tambahNasabah() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.initOwner(jendelaUtama);
        dialog.setTitle("Tambah Nasabah");
        dialog.setHeaderText("Masukkan nama nasabah baru");
        dialog.setContentText("Nama:");

        // showAndWait() menunggu sampai dialog ditutup
        Optional<String> hasil = dialog.showAndWait();

        // Optional kosong berarti pengguna membatalkan dialog
        if (hasil.isEmpty()) {
            return;
        }

        String nama = hasil.get().trim();

        if (nama.isEmpty()) {
            tampilkanAlert(
                AlertType.WARNING, "Peringatan",
                "Nama nasabah tidak boleh kosong!"
            );
            return;
        }

        daftarNasabah.getItems().add(new Nasabah(nama, "Antar Sendiri", 0));

        tampilkanAlert(
            AlertType.INFORMATION, "Informasi",
            "Nasabah " + nama + " berhasil ditambahkan."
        );
    }

    // 2. ChoiceDialog: meminta pengguna memilih satu dari beberapa pilihan
    private void ubahLayanan() {

        Nasabah nasabah = ambilNasabahDipilih();

        if (nasabah == null) {
            return;
        }

        // Parameter pertama adalah pilihan awal, sisanya adalah daftar pilihan
        ChoiceDialog<String> dialog = new ChoiceDialog<>(
            nasabah.getLayanan(), "Antar Sendiri", "Dijemput"
        );
        dialog.initOwner(jendelaUtama);
        dialog.setTitle("Ubah Layanan");
        dialog.setHeaderText("Pilih layanan untuk " + nasabah.getNama());
        dialog.setContentText("Layanan:");

        // ifPresent() hanya dijalankan jika pengguna menekan OK
        dialog.showAndWait().ifPresent(layanan -> {
            nasabah.setLayanan(layanan);
            daftarNasabah.refresh(); // Menampilkan ulang data yang berubah
        });
    }

    // 3. Alert ERROR dan CONFIRMATION sebelum data dihapus
    private void hapusNasabah() {

        Nasabah nasabah = ambilNasabahDipilih();

        if (nasabah == null) {
            return;
        }

        if (nasabah.getSaldo() > 0) {
            tampilkanAlert(
                AlertType.ERROR, "Gagal Menghapus",
                nasabah.getNama() + " masih memiliki saldo "
                + nasabah.getSaldoRupiah() + "."
            );
            return;
        }

        boolean yakin = mintaKonfirmasi(
            "Hapus Nasabah", "Hapus " + nasabah.getNama() + "?",
            "Data yang dihapus tidak dapat dikembalikan.", "Hapus"
        );

        if (yakin) {
            daftarNasabah.getItems().remove(nasabah);
            daftarNasabah.getSelectionModel().clearSelection();
        }
    }

    // Mengembalikan null dan menampilkan peringatan jika belum ada yang dipilih
    private Nasabah ambilNasabahDipilih() {

        Nasabah nasabah = daftarNasabah.getSelectionModel().getSelectedItem();

        if (nasabah == null) {
            tampilkanAlert(
                AlertType.WARNING, "Peringatan",
                "Pilih nasabah terlebih dahulu!"
            );
        }

        return nasabah;
    }

    // 4. Alert: menampilkan pesan, jenisnya ditentukan oleh AlertType
    private void tampilkanAlert(AlertType jenis, String judul, String pesan) {

        Alert alert = new Alert(jenis);
        alert.initOwner(jendelaUtama);
        alert.setTitle(judul);
        alert.setHeaderText(null); // Tidak memakai bagian header
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // 5. Alert CONFIRMATION dengan teks tombol buatan sendiri
    private boolean mintaKonfirmasi(
            String judul, String pertanyaan, String keterangan, String teksSetuju) {

        ButtonType tombolSetuju = new ButtonType(teksSetuju, ButtonData.OK_DONE);
        ButtonType tombolBatal = new ButtonType("Batal", ButtonData.CANCEL_CLOSE);

        Alert alert = new Alert(
            AlertType.CONFIRMATION, keterangan, tombolSetuju, tombolBatal
        );
        alert.initOwner(jendelaUtama);
        alert.setTitle(judul);
        alert.setHeaderText(pertanyaan);

        Optional<ButtonType> hasil = alert.showAndWait();

        return hasil.isPresent() && hasil.get() == tombolSetuju;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
