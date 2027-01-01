# 05 — TableView

## 📌 Deskripsi

**TableView** merupakan contoh program kelima pada materi Pertemuan 14 — JavaFX GUI.

`TableView` adalah control untuk menampilkan kumpulan data dalam bentuk tabel. Pada contoh ini, tabel digunakan untuk mengelola data setoran sampah **EcoCycle**: menambah, mengubah, dan menghapus data.

Program terdiri dari dua class. `SetoranSampah` menyimpan data satu setoran, sedangkan `TableViewDemo` mengatur tampilannya. Pemisahan ini membuat kode data tidak bercampur dengan kode GUI.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Menampilkan kumpulan objek menggunakan `TableView`.
2. Menyimpan data tabel di dalam `ObservableList`.
3. Membuat kolom menggunakan `TableColumn`.
4. Menentukan isi kolom menggunakan `CellValueFactory`.
5. Mengatur format tampilan menggunakan `CellFactory`.
6. Membaca baris yang dipilih pengguna.
7. Menambah, mengubah, dan menghapus data pada tabel.
8. Menonaktifkan tombol secara otomatis menggunakan binding.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Komponen Utama | TableView, TableColumn, dan ObservableList |
| Layout | VBox, HBox, dan GridPane |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_05_tableview/
├── SetoranSampah.java
├── TableViewDemo.java
├── 01-TampilanAwal.png
├── 02-TambahSetoran.png
├── 03-PilihBaris.png
├── 04-UbahSetoran.png
├── 05-HapusSetoran.png
└── README.md
```

Keterangan:

- `SetoranSampah.java` — Class data untuk satu setoran.
- `TableViewDemo.java` — Source code tampilan dan pengelolaan tabel.
- `01-TampilanAwal.png` — Screenshot tabel dengan tiga data contoh.
- `02-TambahSetoran.png` — Screenshot setelah data ditambahkan.
- `03-PilihBaris.png` — Screenshot ketika satu baris dipilih.
- `04-UbahSetoran.png` — Screenshot setelah data diubah.
- `05-HapusSetoran.png` — Screenshot setelah data dihapus.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Hubungan Data dan Tabel

```text
SetoranSampah      → satu baris data
ObservableList     → kumpulan semua baris
TableView          → menampilkan isi ObservableList
TableColumn        → menampilkan satu bagian data, misalnya nama
```

### 2. ObservableList

`ObservableList` adalah list yang dapat dipantau. Ketika isinya berubah, tabel otomatis ikut berubah.

```java
private final ObservableList<SetoranSampah> daftarSetoran =
    FXCollections.observableArrayList();
```

Cara menggunakannya sama seperti `ArrayList`, misalnya `add()`, `set()`, dan `remove()`.

### 3. TableView dan TableColumn

```java
TableColumn<SetoranSampah, String> kolomNama =
    new TableColumn<>("Nama Nasabah");
```

`TableColumn` memiliki dua tipe data:

| Tipe | Arti |
|---|---|
| `SetoranSampah` | Tipe objek pada setiap baris |
| `String` | Tipe nilai yang ditampilkan kolom |

### 4. CellValueFactory

`CellValueFactory` menentukan nilai yang diambil dari objek untuk sebuah kolom.

```java
kolomNama.setCellValueFactory(
    data -> new SimpleStringProperty(data.getValue().getNama())
);
```

`data.getValue()` adalah objek `SetoranSampah` pada baris tersebut. Nilainya dibungkus dengan property karena `TableView` membaca data melalui property.

**Catatan:** Di contoh lain kamu mungkin menemukan `new PropertyValueFactory<>("nama")`. Hasilnya sama, tetapi nama atribut ditulis sebagai teks, sehingga salah ketik tidak terdeteksi saat kompilasi.

### 5. CellFactory

`CellFactory` mengatur cara nilai ditampilkan, tanpa mengubah nilai aslinya.

```java
setText(kosong || nilai == null ? "" : formatRupiah(nilai));
```

Kolom Total tetap menyimpan angka `6250.0`, tetapi ditampilkan sebagai `Rp6.250`. Karena nilainya tetap angka, pengurutan kolom juga tetap benar.

### 6. Membaca Baris yang Dipilih

```java
SetoranSampah setoran = tabel.getSelectionModel().getSelectedItem();
```

`getSelectedItem()` mengembalikan objek pada baris yang dipilih, atau `null` jika belum ada yang dipilih. Jika yang dibutuhkan adalah nomor barisnya, gunakan `getSelectedIndex()`.

### 7. Binding

Binding menghubungkan satu property dengan property lain, sehingga nilainya selalu mengikuti.

```java
BooleanBinding belumMemilih =
    tabel.getSelectionModel().selectedItemProperty().isNull();

buttonUbah.disableProperty().bind(belumMemilih);
buttonHapus.disableProperty().bind(belumMemilih);
```

Selama belum ada baris yang dipilih, tombol Ubah dan Hapus nonaktif. Ketika baris dipilih, kedua tombol langsung aktif tanpa kode tambahan.

### 8. Perbandingan dengan Java Swing

| Java Swing | JavaFX |
|---|---|
| `JTable` | `TableView` |
| `DefaultTableModel` | `ObservableList` |
| Satu baris berupa array `Object[]` | Satu baris berupa objek, misalnya `SetoranSampah` |
| `getSelectedRow()` | `getSelectionModel().getSelectedItem()` |
| Perlu `JScrollPane` | Scroll sudah tersedia |

## 💻 Source Code

### File: `SetoranSampah.java`

```java
package _05_tableview;

// Satu objek SetoranSampah mewakili satu baris pada tabel
public class SetoranSampah {

    private final String nama;
    private final String jenis;
    private final double berat;

    public SetoranSampah(String nama, String jenis, double berat) {

        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException(
                "Nama nasabah tidak boleh kosong!"
            );
        }

        if (!Double.isFinite(berat) || berat <= 0) {
            throw new IllegalArgumentException(
                "Berat harus berupa angka lebih dari 0!"
            );
        }

        this.nama = nama;
        this.jenis = jenis;
        this.berat = berat;
    }

    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }

    public double getBerat() {
        return berat;
    }

    // Harga acuan per kilogram berdasarkan jenis sampah
    public double getHargaPerKg() {

        return switch (jenis) {
            case "Kertas" -> 1000;
            case "Plastik" -> 1200;
            case "Botol PET" -> 2500;
            default -> 0;
        };
    }

    // Total tidak disimpan sebagai atribut karena dapat dihitung
    public double getTotal() {
        return berat * getHargaPerKg();
    }
}
```

### File: `TableViewDemo.java`

```java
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
```

## 🔍 Penjelasan Source Code

### 1. Validasi di Dalam Class Data

```java
if (!Double.isFinite(berat) || berat <= 0) {
    throw new IllegalArgumentException(
        "Berat harus berupa angka lebih dari 0!"
    );
}
```

Pada materi 04, validasi ditulis di class tampilan. Di sini validasi dipindahkan ke constructor `SetoranSampah`, sehingga objek dengan data yang salah tidak dapat dibuat dari bagian program mana pun. Ini merupakan penerapan **encapsulation**.

### 2. Menambah Data

```java
SetoranSampah setoran = bacaForm();

daftarSetoran.add(setoran);
```

`bacaForm()` membuat objek dari isi form. Jika datanya tidak valid, constructor melempar `IllegalArgumentException`, lalu pesannya ditampilkan melalui blok `catch`.

Tidak ada kode untuk memperbarui tabel. `TableView` mengetahui perubahannya melalui `ObservableList`.

### 3. Mengubah Data

```java
int index = tabel.getSelectionModel().getSelectedIndex();

daftarSetoran.set(index, setoran);
```

Objek lama pada baris yang dipilih diganti dengan objek baru. Cara ini dipakai karena atribut `SetoranSampah` bersifat `final`, dan karena `ObservableList` mengenali penggantian objek sebagai perubahan.

### 4. Menghapus Data

```java
daftarSetoran.remove(setoran);
```

Menghapus objek yang dipilih dari daftar. Pada contoh ini data langsung terhapus tanpa pertanyaan. Konfirmasi sebelum menghapus dipelajari pada materi 06.

### 5. Ringkasan Otomatis

```java
ListChangeListener<SetoranSampah> pemantau =
    perubahan -> perbaruiRingkasan();
daftarSetoran.addListener(pemantau);
```

`ListChangeListener` dijalankan setiap kali isi daftar berubah. Karena itu, jumlah setoran dan total nilai selalu sesuai, baik setelah menambah, mengubah, maupun menghapus data.

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run "-Dmain.class=_05_tableview.TableViewDemo"
```

Setelah aplikasi terbuka, coba klik judul kolom **Berat (kg)** untuk mengurutkan data.

## 📸 Hasil Program

### 1. Tampilan Awal

![Tampilan Awal TableView](01-TampilanAwal.png)

Tabel berisi tiga data contoh dengan total nilai Rp23.250. Tombol **Ubah** dan **Hapus** nonaktif karena belum ada baris yang dipilih.

### 2. Tambah Setoran

![Tambah Setoran](02-TambahSetoran.png)

Satu setoran Kertas seberat 20 kg ditambahkan. Baris baru langsung muncul, dan ringkasan berubah menjadi 4 setoran dengan total nilai Rp43.250.

### 3. Pilih Baris

![Pilih Baris](03-PilihBaris.png)

Baris Siti Aminah dipilih. Datanya otomatis masuk ke form, dan tombol **Ubah** serta **Hapus** menjadi aktif.

### 4. Ubah Setoran

![Ubah Setoran](04-UbahSetoran.png)

Berat setoran Siti Aminah diubah dari 2.5 kg menjadi 4 kg. Totalnya ikut berubah dari Rp6.250 menjadi Rp10.000.

### 5. Hapus Setoran

![Hapus Setoran](05-HapusSetoran.png)

Setoran Budi Santoso dihapus. Jumlah setoran menjadi 3 dengan total nilai Rp42.000.

## 🧪 Latihan

1. Tambahkan jenis sampah `Logam` dengan harga Rp3.000 per kilogram. Perhatikan class mana saja yang perlu diubah.
2. Tampilkan jumlah berat seluruh setoran pada bagian ringkasan.
3. Buat agar menekan **Enter** pada input berat juga menambahkan setoran.

## 📝 Kesimpulan

`TableView` menampilkan objek yang tersimpan di dalam `ObservableList`. Program cukup mengubah isi daftar, kemudian tabel menyesuaikan tampilannya secara otomatis.

Data pada contoh ini hanya tersimpan selama aplikasi berjalan. Setelah aplikasi ditutup, data kembali ke contoh awal.

Pada materi berikutnya, [06 — Dialog dan Alert](../_06_dialog_alert/README.md), aplikasi akan menampilkan pesan dan meminta konfirmasi pengguna melalui jendela dialog.

Materi sebelumnya: [04 — Event Handling](../_04_event_handling/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 05 — TableView  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
