package _03_layout_panes;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class LayoutPanesDemo extends Application {

    @Override
    public void start(Stage stage) {

        // 1. HBox: menyusun komponen secara horizontal (kiri ke kanan)
        Label labelAplikasi = new Label("HBox - EcoCycle Bank Sampah");
        Label labelPetugas = new Label("Petugas: Admin");

        // Region kosong ini mengisi sisa ruang, sehingga labelPetugas terdorong ke kanan
        Region pemisah = new Region();
        HBox.setHgrow(pemisah, Priority.ALWAYS);

        HBox header = new HBox(10, labelAplikasi, pemisah, labelPetugas);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(12));
        header.setBorder(Border.stroke(Color.LIGHTGRAY));

        // 2. VBox: menyusun komponen secara vertikal (atas ke bawah)
        Button buttonDashboard = new Button("Dashboard");
        Button buttonNasabah = new Button("Data Nasabah");
        Button buttonSetoran = new Button("Setoran");
        Button buttonLaporan = new Button("Laporan");

        // Membuat lebar semua tombol sama dengan lebar VBox
        buttonDashboard.setMaxWidth(Double.MAX_VALUE);
        buttonNasabah.setMaxWidth(Double.MAX_VALUE);
        buttonSetoran.setMaxWidth(Double.MAX_VALUE);
        buttonLaporan.setMaxWidth(Double.MAX_VALUE);

        VBox menu = new VBox(
            8, // Jarak antar tombol
            buttonDashboard,
            buttonNasabah,
            buttonSetoran,
            buttonLaporan
        );

        // 3. GridPane: menyusun komponen berdasarkan kolom dan baris
        TextField fieldNama = new TextField();
        TextField fieldBerat = new TextField();

        ComboBox<String> comboJenis = new ComboBox<>();
        comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
        comboJenis.setValue("Kertas");

        Button buttonSimpan = new Button("Simpan Setoran");
        buttonSimpan.setMaxWidth(Double.MAX_VALUE);

        GridPane formSetoran = new GridPane();
        formSetoran.setHgap(10); // Jarak antar kolom
        formSetoran.setVgap(10); // Jarak antar baris

        // Format: add(komponen, kolom, baris), dimulai dari 0
        formSetoran.add(new Label("Nama Nasabah:"), 0, 0);
        formSetoran.add(fieldNama, 1, 0);

        formSetoran.add(new Label("Jenis Sampah:"), 0, 1);
        formSetoran.add(comboJenis, 1, 1);

        formSetoran.add(new Label("Berat (kg):"), 0, 2);
        formSetoran.add(fieldBerat, 1, 2);

        // Format: add(komponen, kolom, baris, jumlah kolom, jumlah baris)
        formSetoran.add(buttonSimpan, 0, 3, 2, 1);

        // Kolom input ikut melebar ketika jendela diperbesar
        GridPane.setHgrow(fieldNama, Priority.ALWAYS);

        // 4. FlowPane: komponen pindah ke baris berikutnya jika ruang tidak cukup
        FlowPane kategoriSampah = new FlowPane(8, 8); // Jarak horizontal dan vertikal
        kategoriSampah.getChildren().addAll(
            new Button("Kertas"),
            new Button("Plastik"),
            new Button("Botol PET"),
            new Button("Logam"),
            new Button("Kaca"),
            new Button("Elektronik")
        );

        // 5. StackPane: menumpuk komponen, yang ditambahkan terakhir berada paling depan
        Rectangle kartu = new Rectangle(140, 90, Color.SEAGREEN);

        Label labelSaldo = new Label("Saldo\nRp25.000");
        labelSaldo.setTextFill(Color.WHITE);

        StackPane kartuSaldo = new StackPane(kartu, labelSaldo);

        // 6. BorderPane: membagi jendela menjadi top, left, center, right, dan bottom
        Label labelFooter = new Label(
            "BorderPane - top, left, center, right, bottom"
        );

        HBox footer = new HBox(labelFooter);
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(12));
        footer.setBorder(Border.stroke(Color.LIGHTGRAY));

        VBox konten = new VBox(
            10,
            buatBagian("GridPane - Form Setoran", formSetoran),
            buatBagian("FlowPane - Kategori Sampah", kategoriSampah)
        );

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        root.setTop(header);
        root.setLeft(buatBagian("VBox - Menu", menu));
        root.setCenter(konten);
        root.setRight(buatBagian("StackPane - Saldo", kartuSaldo));
        root.setBottom(footer);

        // Memberi jarak di sekeliling bagian tengah
        BorderPane.setMargin(konten, new Insets(10));
        BorderPane.setMargin(root.getLeft(), new Insets(10, 0, 10, 0));
        BorderPane.setMargin(root.getRight(), new Insets(10, 0, 10, 0));

        // 7. Membuat Scene dan menampilkan Stage
        Scene scene = new Scene(root, 800, 480);

        stage.setTitle("Belajar JavaFX - Layout Panes");
        stage.setScene(scene);
        stage.show();
    }

    // Membungkus sebuah layout dengan judul dan garis tepi agar areanya terlihat
    private VBox buatBagian(String judul, Node isi) {

        VBox bagian = new VBox(10, new Label(judul), isi);
        bagian.setPadding(new Insets(12));
        bagian.setBorder(Border.stroke(Color.LIGHTGRAY));

        return bagian;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
