package _04_event_handling;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class EventHandlingDemo extends Application {

    private static final String PETUNJUK_AWAL =
        "Enter pada input berat = simpan, Esc = reset.";

    // Control dijadikan atribut karena dipakai oleh beberapa method
    private final TextField fieldNama = new TextField();
    private final ComboBox<String> comboJenis = new ComboBox<>();
    private final TextField fieldBerat = new TextField();

    private final Label labelTotal = new Label("Rp0");
    private final Label labelPesan = new Label();
    private final Label labelPetunjuk = new Label(PETUNJUK_AWAL);
    private final TextArea areaRiwayat = new TextArea();

    @Override
    public void start(Stage stage) {

        comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
        comboJenis.setValue("Kertas");

        Button buttonSimpan = new Button("Simpan");
        Button buttonReset = new Button("Reset");

        // 1. ActionEvent pada Button: terjadi ketika tombol diklik
        buttonSimpan.setOnAction(event -> {
            catat("ActionEvent: tombol Simpan diklik");
            simpanSetoran();
        });

        buttonReset.setOnAction(event -> {
            catat("ActionEvent: tombol Reset diklik");
            resetForm();
        });

        // 2. ActionEvent pada TextField: terjadi ketika Enter ditekan
        fieldBerat.setOnAction(event -> {
            catat("ActionEvent: Enter pada input berat");
            simpanSetoran();
        });

        // 3. ActionEvent pada ComboBox: terjadi ketika pilihan berubah
        comboJenis.setOnAction(event -> {
            catat("ActionEvent: jenis menjadi " + comboJenis.getValue());
            perbaruiTotal();
        });

        // 4. ChangeListener: memantau perubahan isi input setiap kali diketik
        fieldBerat.textProperty().addListener(
            (observable, nilaiLama, nilaiBaru) -> {
                catat(
                    "ChangeListener: berat \"" + nilaiLama
                    + "\" menjadi \"" + nilaiBaru + "\""
                );
                perbaruiTotal();
            }
        );

        // 5. MouseEvent: terjadi ketika mouse masuk atau keluar dari tombol
        pasangPetunjuk(buttonSimpan, "Memeriksa input, lalu mencatat setoran.");
        pasangPetunjuk(buttonReset, "Mengosongkan semua input.");

        // Menyusun form
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("Nama Nasabah:"), 0, 0);
        form.add(fieldNama, 1, 0);

        form.add(new Label("Jenis Sampah:"), 0, 1);
        form.add(comboJenis, 1, 1);

        form.add(new Label("Berat (kg):"), 0, 2);
        form.add(fieldBerat, 1, 2);

        form.add(new Label("Estimasi Total:"), 0, 3);
        form.add(labelTotal, 1, 3);

        HBox boxTombol = new HBox(10, buttonSimpan, buttonReset);
        labelPesan.setWrapText(true);

        VBox kolomKiri = new VBox(
            15, form, boxTombol, labelPetunjuk, labelPesan
        );
        kolomKiri.setPrefWidth(330);

        // Riwayat hanya untuk dibaca, tidak dapat diketik
        areaRiwayat.setEditable(false);
        areaRiwayat.setWrapText(true);
        VBox.setVgrow(areaRiwayat, Priority.ALWAYS);

        VBox kolomKanan = new VBox(
            10, new Label("Riwayat Event:"), areaRiwayat
        );
        HBox.setHgrow(kolomKanan, Priority.ALWAYS);

        HBox root = new HBox(25, kolomKiri, kolomKanan);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 760, 420);

        // 6. KeyEvent: terjadi ketika tombol keyboard ditekan
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                catat("KeyEvent: tombol Esc ditekan");
                resetForm();
            }
        });

        stage.setTitle("Belajar JavaFX - Event Handling");
        stage.setScene(scene);
        stage.show();
    }

    // Memeriksa input sebelum setoran dicatat
    private void simpanSetoran() {

        String nama = fieldNama.getText().trim();
        double berat = bacaBerat();

        if (nama.isEmpty()) {
            tampilkanPesan("Nama nasabah tidak boleh kosong!", Color.CRIMSON);
            fieldNama.requestFocus(); // Memindahkan kursor ke input yang salah
            return;
        }

        if (berat == 0) {
            tampilkanPesan(
                "Berat harus berupa angka lebih dari 0!", Color.CRIMSON
            );
            fieldBerat.requestFocus();
            return;
        }

        tampilkanPesan(
            "Setoran " + nama + " tercatat: "
            + comboJenis.getValue() + " " + berat + " kg, "
            + formatRupiah(berat * ambilHarga()) + ".",
            Color.SEAGREEN
        );
    }

    private void resetForm() {

        fieldNama.clear();
        comboJenis.setValue("Kertas");
        fieldBerat.clear();

        labelPesan.setText("");
        fieldNama.requestFocus();
    }

    private void perbaruiTotal() {
        labelTotal.setText(formatRupiah(bacaBerat() * ambilHarga()));
    }

    // Mengubah isi input berat menjadi angka. Input yang tidak valid dianggap 0
    private double bacaBerat() {

        try {
            // Koma diganti titik agar penulisan 2,5 juga dapat dibaca
            double berat = Double.parseDouble(
                fieldBerat.getText().trim().replace(',', '.')
            );

            return berat > 0 ? berat : 0;

        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // Harga acuan per kilogram
    private double ambilHarga() {

        return switch (comboJenis.getValue()) {
            case "Kertas" -> 1000;
            case "Plastik" -> 1200;
            case "Botol PET" -> 2500;
            default -> 0;
        };
    }

    // Menampilkan petunjuk selama mouse berada di atas tombol
    private void pasangPetunjuk(Button tombol, String petunjuk) {

        tombol.setOnMouseEntered(event -> {
            catat("MouseEvent: mouse di atas tombol " + tombol.getText());
            labelPetunjuk.setText(petunjuk);
        });

        tombol.setOnMouseExited(event -> labelPetunjuk.setText(PETUNJUK_AWAL));
    }

    private void tampilkanPesan(String pesan, Color warna) {
        labelPesan.setText(pesan);
        labelPesan.setTextFill(warna);
    }

    // Menambahkan satu baris ke riwayat event
    private void catat(String kejadian) {
        areaRiwayat.appendText(kejadian + "\n");
    }

    private String formatRupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(',', '.');
    }

    public static void main(String[] args) {
        launch(args);
    }
}
