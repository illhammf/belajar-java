package _07_css_styling;

import javafx.application.Application;
import javafx.css.PseudoClass;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CssStylingDemo extends Application {

    // Nama pseudo-class yang dipakai di CSS sebagai :salah
    private static final PseudoClass SALAH =
        PseudoClass.getPseudoClass("salah");

    private final TextField fieldNama = new TextField();
    private final Label labelPesan = new Label();
    private final Label labelJumlah = new Label("3");

    private int jumlahNasabah = 3;

    @Override
    public void start(Stage stage) {

        // 1. ID: dipakai oleh satu komponen, ditulis #judul di CSS
        Label labelJudul = new Label("EcoCycle");
        labelJudul.setId("judul");

        Button buttonCss = new Button("Terapkan CSS");

        CheckBox checkGelap = new CheckBox("Mode Gelap");
        checkGelap.setDisable(true); // Aktif setelah CSS diterapkan

        Region pemisah = new Region();
        HBox.setHgrow(pemisah, Priority.ALWAYS);

        // 2. Style class: dapat dipakai banyak komponen, ditulis .header di CSS
        HBox header = new HBox(15, labelJudul, pemisah, buttonCss, checkGelap);
        header.setAlignment(Pos.CENTER_LEFT);
        header.getStyleClass().add("header");

        HBox boxKartu = new HBox(
            15,
            buatKartu("Total Nasabah", labelJumlah),
            buatKartu("Total Setoran", new Label("17.5 kg")),
            buatKartu("Total Nilai", new Label("Rp23.250"))
        );

        // Form tambah nasabah
        fieldNama.setPromptText("Nama nasabah");
        HBox.setHgrow(fieldNama, Priority.ALWAYS);

        Button buttonSimpan = new Button("Simpan");
        buttonSimpan.getStyleClass().add("tombol-utama");

        Button buttonBersihkan = new Button("Bersihkan");

        buttonSimpan.setOnAction(event -> simpanNasabah());
        buttonBersihkan.setOnAction(event -> {
            fieldNama.clear();
            tampilkanPesan("", false);
        });

        HBox form = new HBox(10, fieldNama, buttonSimpan, buttonBersihkan);
        labelPesan.getStyleClass().add("pesan");

        // 3. Inline style: ditulis langsung di kode Java
        Label labelCatatan = new Label(
            "Arahkan mouse ke tombol untuk melihat perubahan warnanya."
        );
        labelCatatan.setStyle("-fx-font-style: italic;");

        VBox konten = new VBox(
            20, boxKartu, new Label("Tambah Nasabah:"), form,
            labelPesan, labelCatatan
        );
        konten.setPadding(new Insets(20));

        VBox root = new VBox(header, konten);
        Scene scene = new Scene(root, 680, 400);

        // 4. Memuat file CSS dari folder src/main/resources
        String css = getClass().getResource("/css/ecocycle.css").toExternalForm();

        // CSS dipasang melalui tombol agar tampilan sebelum dan sesudahnya terlihat
        buttonCss.setOnAction(event -> {
            scene.getStylesheets().add(css);

            header.getChildren().remove(buttonCss); // Cukup dipasang satu kali
            checkGelap.setDisable(false);
        });

        // 5. Mode gelap: menambah atau menghapus style class pada root
        checkGelap.setOnAction(event -> {
            if (checkGelap.isSelected()) {
                root.getStyleClass().add("gelap");
            } else {
                root.getStyleClass().remove("gelap");
            }
        });

        stage.setTitle("Belajar JavaFX - CSS Styling");
        stage.setScene(scene);
        stage.show();
    }

    // Kartu dengan judul di atas dan nilai di bawahnya
    private VBox buatKartu(String judul, Label labelNilai) {

        Label labelJudul = new Label(judul);
        labelJudul.getStyleClass().add("kartu-judul");
        labelNilai.getStyleClass().add("kartu-nilai");

        VBox kartu = new VBox(5, labelJudul, labelNilai);
        kartu.getStyleClass().add("kartu");

        // Membagi lebar ketiga kartu sama rata
        kartu.setPrefWidth(200);
        HBox.setHgrow(kartu, Priority.ALWAYS);

        return kartu;
    }

    private void simpanNasabah() {

        String nama = fieldNama.getText().trim();

        if (nama.isEmpty()) {
            tampilkanPesan("Nama nasabah tidak boleh kosong!", true);
            return;
        }

        jumlahNasabah++;
        labelJumlah.setText(String.valueOf(jumlahNasabah));

        fieldNama.clear();
        tampilkanPesan("Nasabah " + nama + " ditambahkan.", false);
    }

    // 6. Mengaktifkan atau mematikan :salah, warnanya ditentukan oleh CSS
    private void tampilkanPesan(String pesan, boolean salah) {
        labelPesan.setText(pesan);
        labelPesan.pseudoClassStateChanged(SALAH, salah);
        fieldNama.pseudoClassStateChanged(SALAH, salah);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
