package _02_javafx_controls;

import java.time.LocalDate; // Tipe data tanggal yang dipakai DatePicker

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXControlsDemo extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Label dan TextField: input teks satu baris
        Label labelNama = new Label("Nama Nasabah:");

        TextField fieldNama = new TextField();
        fieldNama.setPromptText("Contoh: Ilham Firmansyah"); // Teks petunjuk saat input masih kosong

        // 2. PasswordField: sama seperti TextField, tetapi isinya disamarkan
        Label labelPin = new Label("PIN Nasabah:");

        PasswordField fieldPin = new PasswordField();
        fieldPin.setPromptText("Masukkan PIN");

        // 3. ComboBox: daftar pilihan dropdown
        Label labelJenis = new Label("Jenis Sampah:");

        ComboBox<String> comboJenis = new ComboBox<>();
        comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
        comboJenis.setValue("Kertas"); // Pilihan awal

        // 4. ChoiceBox: dropdown yang lebih sederhana untuk pilihan yang sedikit
        Label labelPembayaran = new Label("Metode Pembayaran:");

        ChoiceBox<String> choicePembayaran = new ChoiceBox<>();
        choicePembayaran.getItems().addAll("Tunai", "Transfer");
        choicePembayaran.setValue("Tunai");

        // 5. DatePicker: memilih tanggal dari kalender
        Label labelTanggal = new Label("Tanggal Setoran:");

        DatePicker pickerTanggal = new DatePicker(LocalDate.now());
        pickerTanggal.setEditable(false); // Tanggal hanya dipilih dari kalender, tidak diketik

        // 6. RadioButton dan ToggleGroup: hanya satu yang dapat dipilih
        Label labelStatus = new Label("Status Nasabah:");

        RadioButton radioBaru = new RadioButton("Nasabah Baru");
        RadioButton radioLama = new RadioButton("Nasabah Lama");

        ToggleGroup groupStatus = new ToggleGroup();
        radioBaru.setToggleGroup(groupStatus);
        radioLama.setToggleGroup(groupStatus);
        radioBaru.setSelected(true);

        HBox boxStatus = new HBox(15, radioBaru, radioLama);

        // 7. CheckBox: boleh dipilih lebih dari satu
        Label labelLayanan = new Label("Layanan Tambahan:");

        CheckBox checkJemput = new CheckBox("Penjemputan");
        CheckBox checkNotifikasi = new CheckBox("Notifikasi");

        HBox boxLayanan = new HBox(15, checkJemput, checkNotifikasi);

        // 8. TextArea: input teks beberapa baris
        Label labelAlamat = new Label("Alamat Nasabah:");

        TextArea areaAlamat = new TextArea();
        areaAlamat.setPromptText("Tulis alamat lengkap");
        areaAlamat.setPrefRowCount(3);
        areaAlamat.setWrapText(true); // Teks panjang otomatis turun ke baris berikutnya

        // 9. Button: menjalankan aksi ketika diklik
        Button buttonTampilkan = new Button("Tampilkan Data");
        Button buttonReset = new Button("Reset Form");

        HBox boxTombol = new HBox(10, buttonTampilkan, buttonReset);
        boxTombol.setAlignment(Pos.CENTER);

        // Label untuk menampilkan data yang dibaca dari form
        Label labelHasil = new Label("Data form akan tampil di sini.");
        labelHasil.setWrapText(true);

        // 10. Membaca nilai setiap control
        buttonTampilkan.setOnAction(event -> {

            // getSelectedToggle() mengembalikan pilihan yang aktif di dalam group
            RadioButton radioDipilih =
                (RadioButton) groupStatus.getSelectedToggle();

            labelHasil.setText(
                "Nama: " + fieldNama.getText()
                + "\nPIN: " + fieldPin.getText().length() + " karakter"
                + "\nJenis Sampah: " + comboJenis.getValue()
                + "\nPembayaran: " + choicePembayaran.getValue()
                + "\nTanggal: " + pickerTanggal.getValue()
                + "\nStatus: " + radioDipilih.getText()
                + "\nPenjemputan: " + (checkJemput.isSelected() ? "Ya" : "Tidak")
                + "\nNotifikasi: " + (checkNotifikasi.isSelected() ? "Ya" : "Tidak")
                + "\nAlamat: " + areaAlamat.getText()
            );
        });

        // 11. Mengembalikan setiap control ke nilai awal
        buttonReset.setOnAction(event -> {

            fieldNama.clear();
            fieldPin.clear();
            comboJenis.setValue("Kertas");
            choicePembayaran.setValue("Tunai");
            pickerTanggal.setValue(LocalDate.now());
            radioBaru.setSelected(true);
            checkJemput.setSelected(false);
            checkNotifikasi.setSelected(false);
            areaAlamat.clear();

            labelHasil.setText("Data form akan tampil di sini.");
        });

        // 12. Menyusun control ke dalam dua kolom
        // Layout dibahas lebih lengkap pada materi 03
        VBox kolomKiri = new VBox(
            8,
            labelNama, fieldNama,
            labelPin, fieldPin,
            labelJenis, comboJenis,
            labelPembayaran, choicePembayaran,
            labelTanggal, pickerTanggal
        );
        kolomKiri.setPrefWidth(320);

        VBox kolomKanan = new VBox(
            8,
            labelStatus, boxStatus,
            labelLayanan, boxLayanan,
            labelAlamat, areaAlamat,
            labelHasil
        );
        kolomKanan.setPrefWidth(320);

        HBox form = new HBox(30, kolomKiri, kolomKanan);
        form.setAlignment(Pos.TOP_CENTER);

        VBox root = new VBox(20, form, boxTombol);
        root.setPadding(new Insets(20));

        // 13. Membuat Scene dan menampilkan Stage
        Scene scene = new Scene(root, 720, 480);

        stage.setTitle("Belajar JavaFX - JavaFX Controls");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
