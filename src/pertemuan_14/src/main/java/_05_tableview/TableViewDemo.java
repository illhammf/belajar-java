package _05_tableview;

import java.util.List;

import javafx.application.Application;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class TableViewDemo extends Application {

    // 1. ObservableList: daftar data yang dipantau oleh tabel
    private final ObservableList<SetoranSampah> daftarSetoran =
        FXCollections.observableArrayList();

    private final TableView<SetoranSampah> tabel = new TableView<>();

    private final TextField fieldNama = new TextField();
    private final ComboBox<String> comboJenis = new ComboBox<>();
    private final TextField fieldBerat = new TextField();

    private final Label labelPesan = new Label();
    private final Label labelRingkasan = new Label();

    @Override
    public void start(Stage stage) {

        comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
        comboJenis.setValue("Kertas");

        // Langkah 2 sampai 4 berada di dalam method siapkanTabel()
        siapkanTabel();

        // 5. ListChangeListener: memperbarui ringkasan setiap kali isi daftar berubah
        ListChangeListener<SetoranSampah> pemantau =
            perubahan -> perbaruiRingkasan();
        daftarSetoran.addListener(pemantau);

        // Data contoh
        daftarSetoran.addAll(
            new SetoranSampah("Budi Santoso", "Kertas", 5),
            new SetoranSampah("Siti Aminah", "Botol PET", 2.5),
            new SetoranSampah("Andi Pratama", "Plastik", 10)
        );

        // 6. Tombol untuk mengelola data
        Button buttonTambah = new Button("Tambah");
        Button buttonUbah = new Button("Ubah");
        Button buttonHapus = new Button("Hapus");
        Button buttonBersihkan = new Button("Bersihkan");

        buttonTambah.setOnAction(event -> tambahSetoran());
        buttonUbah.setOnAction(event -> ubahSetoran());
        buttonHapus.setOnAction(event -> hapusSetoran());
        buttonBersihkan.setOnAction(event -> {
            bersihkanForm();
            labelPesan.setText("");
        });

        // 7. Binding: Ubah dan Hapus nonaktif selama belum ada baris yang dipilih
        BooleanBinding belumMemilih =
            tabel.getSelectionModel().selectedItemProperty().isNull();

        buttonUbah.disableProperty().bind(belumMemilih);
        buttonHapus.disableProperty().bind(belumMemilih);

        // Menyusun form
        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(5);

        form.add(new Label("Nama Nasabah:"), 0, 0);
        form.add(new Label("Jenis Sampah:"), 1, 0);
        form.add(new Label("Berat (kg):"), 2, 0);

        form.add(fieldNama, 0, 1);
        form.add(comboJenis, 1, 1);
        form.add(fieldBerat, 2, 1);

        HBox boxTombol = new HBox(
            10, buttonTambah, buttonUbah, buttonHapus, buttonBersihkan
        );

        VBox root = new VBox(
            15, form, boxTombol, labelPesan, tabel, labelRingkasan
        );
        root.setPadding(new Insets(20));
        VBox.setVgrow(tabel, Priority.ALWAYS);

        Scene scene = new Scene(root, 760, 480);

        stage.setTitle("Belajar JavaFX - TableView");
        stage.setScene(scene);
        stage.show();
    }

    private void siapkanTabel() {

        // 2. TableColumn: <tipe data baris, tipe data kolom>
        TableColumn<SetoranSampah, String> kolomNama =
            new TableColumn<>("Nama Nasabah");
        TableColumn<SetoranSampah, String> kolomJenis =
            new TableColumn<>("Jenis Sampah");
        TableColumn<SetoranSampah, Double> kolomBerat =
            new TableColumn<>("Berat (kg)");
        TableColumn<SetoranSampah, Double> kolomHarga =
            new TableColumn<>("Harga per Kg");
        TableColumn<SetoranSampah, Double> kolomTotal =
            new TableColumn<>("Total");

        // 3. CellValueFactory: menentukan nilai yang diambil dari setiap objek
        // data.getValue() adalah objek SetoranSampah pada baris tersebut
        kolomNama.setCellValueFactory(
            data -> new SimpleStringProperty(data.getValue().getNama())
        );
        kolomJenis.setCellValueFactory(
            data -> new SimpleStringProperty(data.getValue().getJenis())
        );
        kolomBerat.setCellValueFactory(
            data -> new SimpleObjectProperty<>(data.getValue().getBerat())
        );
        kolomHarga.setCellValueFactory(
            data -> new SimpleObjectProperty<>(data.getValue().getHargaPerKg())
        );
        kolomTotal.setCellValueFactory(
            data -> new SimpleObjectProperty<>(data.getValue().getTotal())
        );

        tampilkanSebagaiRupiah(kolomHarga);
        tampilkanSebagaiRupiah(kolomTotal);

        tabel.getColumns().addAll(List.of(
            kolomNama, kolomJenis, kolomBerat, kolomHarga, kolomTotal
        ));

        tabel.setItems(daftarSetoran); // Menghubungkan tabel dengan daftar data
        tabel.setPlaceholder(new Label("Belum ada data setoran."));

        // Lebar kolom menyesuaikan lebar tabel
        tabel.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        // 4. Menampilkan data baris yang dipilih ke dalam form
        tabel.getSelectionModel().selectedItemProperty().addListener(
            (observable, setoranLama, setoranBaru) -> {
                if (setoranBaru != null) {
                    isiForm(setoranBaru);
                }
            }
        );
    }

    // CellFactory: mengatur cara nilai ditampilkan, tanpa mengubah nilai aslinya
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

    private void tambahSetoran() {

        try {
            SetoranSampah setoran = bacaForm();

            daftarSetoran.add(setoran); // Tabel otomatis menampilkan baris baru

            bersihkanForm();
            tampilkanPesan(
                "Setoran " + setoran.getNama() + " ditambahkan.",
                Color.SEAGREEN
            );

        } catch (IllegalArgumentException e) {
            tampilkanPesan(e.getMessage(), Color.CRIMSON);
        }
    }

    private void ubahSetoran() {

        try {
            SetoranSampah setoran = bacaForm();
            int index = tabel.getSelectionModel().getSelectedIndex();

            daftarSetoran.set(index, setoran); // Mengganti data pada baris yang dipilih

            bersihkanForm();
            tampilkanPesan(
                "Setoran " + setoran.getNama() + " diperbarui.",
                Color.SEAGREEN
            );

        } catch (IllegalArgumentException e) {
            tampilkanPesan(e.getMessage(), Color.CRIMSON);
        }
    }

    private void hapusSetoran() {

        SetoranSampah setoran = tabel.getSelectionModel().getSelectedItem();

        daftarSetoran.remove(setoran);

        bersihkanForm();
        tampilkanPesan(
            "Setoran " + setoran.getNama() + " dihapus.",
            Color.SEAGREEN
        );
    }

    // Membuat objek dari isi form. Validasi dilakukan oleh constructor SetoranSampah
    private SetoranSampah bacaForm() {

        return new SetoranSampah(
            fieldNama.getText().trim(),
            comboJenis.getValue(),
            bacaBerat()
        );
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

    private void isiForm(SetoranSampah setoran) {

        fieldNama.setText(setoran.getNama());
        comboJenis.setValue(setoran.getJenis());
        fieldBerat.setText(String.valueOf(setoran.getBerat()));

        labelPesan.setText("");
    }

    private void bersihkanForm() {

        tabel.getSelectionModel().clearSelection();

        fieldNama.clear();
        comboJenis.setValue("Kertas");
        fieldBerat.clear();
        fieldNama.requestFocus();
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

    private void tampilkanPesan(String pesan, Color warna) {
        labelPesan.setText(pesan);
        labelPesan.setTextFill(warna);
    }

    private String formatRupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(',', '.');
    }

    public static void main(String[] args) {
        launch(args);
    }
}
