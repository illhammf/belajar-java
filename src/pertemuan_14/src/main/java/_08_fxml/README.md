# 08 — FXML

## 📌 Deskripsi

**FXML** merupakan contoh program kedelapan sekaligus terakhir pada materi Pertemuan 14 — JavaFX GUI.

FXML adalah file berformat XML untuk menulis susunan tampilan JavaFX. Pada materi sebelumnya, setiap komponen dibuat dengan `new` di kode Java. Dengan FXML, susunan komponen ditulis di file terpisah, sedangkan kode Java hanya mengatur perilakunya.

Program ini mengelola data setoran sampah **EcoCycle**. Di dalamnya, materi 01 sampai 07 digabungkan: control, layout, event, tabel, dialog, dan CSS.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami fungsi FXML pada JavaFX.
2. Membaca susunan tampilan di dalam file FXML.
3. Memuat file FXML menggunakan `FXMLLoader`.
4. Menghubungkan komponen dengan kode Java melalui `fx:id` dan `@FXML`.
5. Menghubungkan tombol dengan method melalui `onAction`.
6. Menyiapkan data awal di method `initialize()`.
7. Memisahkan aplikasi menjadi Model, View, dan Controller.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java, FXML, dan JavaFX CSS |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Komponen Utama | FXMLLoader, FXML, dan Controller |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

File Java berada di folder `java`, sedangkan file tampilan berada di folder `resources`:

```text
src/main/java/_08_fxml/
├── FxmlDemo.java
├── SetoranController.java
├── 01-TampilanAwal.png
├── 02-InputSalah.png
├── 03-TambahSetoran.png
├── 04-KonfirmasiHapus.png
└── README.md

src/main/resources/fxml/
└── setoran.fxml
```

Keterangan:

- `FxmlDemo.java` — Class utama yang memuat file FXML dan membuka jendela.
- `SetoranController.java` — Class yang mengatur perilaku tampilan.
- `setoran.fxml` — Susunan tampilan aplikasi.
- `01-TampilanAwal.png` — Screenshot tampilan awal.
- `02-InputSalah.png` — Screenshot ketika berat yang dimasukkan salah.
- `03-TambahSetoran.png` — Screenshot setelah setoran ditambahkan.
- `04-KonfirmasiHapus.png` — Screenshot setelah penghapusan dikonfirmasi.
- `README.md` — Dokumentasi pembelajaran.

Program ini juga menggunakan kembali dua file dari materi sebelumnya:

- `SetoranSampah.java` dari [05 — TableView](../_05_tableview/README.md) sebagai class data.
- `ecocycle.css` dari [07 — CSS Styling](../_07_css_styling/README.md) sebagai pengatur warna.

## 📚 Materi yang Dipelajari

### 1. Dari Kode Java ke FXML

Setiap tag di FXML mewakili satu objek Java, dan setiap atribut mewakili pengaturannya.

| Kode Java | FXML |
|---|---|
| `new Label("Berat (kg):")` | `<Label text="Berat (kg):" />` |
| `new HBox(10)` | `<HBox spacing="10">` |
| `field.setPromptText("Contoh: 2.5")` | `promptText="Contoh: 2.5"` |
| `box.getStyleClass().add("header")` | `styleClass="header"` |
| `GridPane.setHgrow(field, Priority.ALWAYS)` | `GridPane.hgrow="ALWAYS"` |

Komponen yang ditulis di dalam tag layout otomatis menjadi isi layout tersebut:

```xml
<HBox styleClass="header">
    <Label id="judul" text="EcoCycle - Setoran Sampah" />
</HBox>
```

Sama seperti di Java, class yang digunakan harus di-import terlebih dahulu:

```xml
<?import javafx.scene.control.Button?>
```

### 2. Memuat FXML dengan FXMLLoader

```java
FXMLLoader loader = new FXMLLoader(
    getClass().getResource("/fxml/setoran.fxml")
);
Parent root = loader.load();
```

Ketika `load()` dipanggil, urutan kejadiannya adalah:

1. File FXML dibaca dan semua komponen dibuat.
2. Objek controller dibuat.
3. Komponen yang memiliki `fx:id` dimasukkan ke atribut controller.
4. Method `initialize()` pada controller dipanggil.

`Parent` adalah class induk dari semua layout, sehingga `root` dapat menerima layout apa pun yang ditulis di FXML.

### 3. Controller

Controller adalah class Java yang mengatur tampilan FXML. Class ini dipilih pada tag paling luar:

```xml
fx:controller="_08_fxml.SetoranController"
```

Nama package harus ikut ditulis.

### 4. `fx:id` dan `@FXML`

`fx:id` memberi nama pada komponen agar dapat digunakan di controller. Nama atribut di Java harus **sama persis** dengan `fx:id`.

| Di `setoran.fxml` | Di `SetoranController.java` |
|---|---|
| `<TextField fx:id="fieldNama" ... />` | `@FXML private TextField fieldNama;` |
| `<Label fx:id="labelPesan" ... />` | `@FXML private Label labelPesan;` |

`@FXML` membuat `FXMLLoader` dapat mengakses atribut dan method yang bersifat `private`, sehingga encapsulation tetap terjaga.

**Catatan:** `fx:id` berbeda dengan `id`. `fx:id` digunakan oleh controller, sedangkan `id` digunakan oleh CSS, misalnya `#judul`.

### 5. `onAction`

Di FXML, tombol dihubungkan ke method menggunakan tanda `#`:

```xml
<Button text="Tambah" styleClass="tombol-utama" onAction="#tambahSetoran" />
```

Ketika tombol diklik, method `tambahSetoran()` di controller dipanggil. Hasilnya sama dengan `setOnAction()` pada materi Event Handling.

### 6. Method `initialize()`

`initialize()` dipanggil otomatis setelah semua komponen siap digunakan. Method ini cocok untuk mengisi pilihan ComboBox, memasang data tabel, dan menyiapkan data awal.

Jangan menggunakan komponen FXML di constructor controller. Pada saat itu, komponennya masih bernilai `null`.

### 7. Model, View, dan Controller

Dengan FXML, aplikasi terbagi menjadi tiga bagian. Pembagian ini dikenal sebagai **MVC**.

| Bagian | File | Tugas |
|---|---|---|
| Model | `SetoranSampah.java` | Menyimpan dan memeriksa data |
| View | `setoran.fxml` dan `ecocycle.css` | Menampilkan komponen |
| Controller | `SetoranController.java` | Menghubungkan tampilan dengan data |

Hubungan antarfile:

```text
FxmlDemo  ──memuat──▶  setoran.fxml  ◀──fx:id dan onAction──▶  SetoranController
                            │                                         │
                       ecocycle.css                            SetoranSampah
```

### 8. Scene Builder

Scene Builder adalah aplikasi untuk menyusun file FXML dengan cara menarik dan meletakkan komponen menggunakan mouse. Penggunaannya opsional. Pada contoh ini, FXML ditulis langsung agar setiap tag dapat dipahami.

### 9. Perbandingan dengan Java Swing

| Java Swing | JavaFX dengan FXML |
|---|---|
| Komponen dibuat dengan `new` di kode Java | Komponen ditulis sebagai tag |
| `panel.add(button)` | Tag ditulis di dalam tag layout |
| `button.addActionListener(...)` | `onAction="#namaMethod"` |
| Tampilan dan perilaku sering berada dalam satu class | Tampilan di FXML, perilaku di controller |

## 💻 Source Code

### File: `FxmlDemo.java`

```java
package _08_fxml;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FxmlDemo extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        // FXMLLoader membaca file FXML, lalu membuat komponen dan controller-nya
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/fxml/setoran.fxml")
        );
        Parent root = loader.load();

        stage.setTitle("Belajar JavaFX - FXML");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

### File: `SetoranController.java`

```java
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
```

### File: `setoran.fxml`

```xml
<?xml version="1.0" encoding="UTF-8"?>

<!-- Class yang dipakai di file ini harus di-import, sama seperti di Java -->
<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.ComboBox?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.control.cell.PropertyValueFactory?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>

<!-- fx:controller menentukan class Java yang mengatur tampilan ini -->
<VBox xmlns="http://javafx.com/javafx/25"
      xmlns:fx="http://javafx.com/fxml/1"
      fx:controller="_08_fxml.SetoranController"
      stylesheets="@../css/ecocycle.css"
      prefWidth="760" prefHeight="540">

    <!-- Header -->
    <HBox styleClass="header">
        <Label id="judul" text="EcoCycle - Setoran Sampah" />
    </HBox>

    <VBox spacing="15" VBox.vgrow="ALWAYS">
        <padding>
            <Insets top="20" right="20" bottom="20" left="20" />
        </padding>

        <!-- Form: fx:id menghubungkan komponen dengan atribut di controller -->
        <GridPane hgap="15" vgap="5">
            <Label text="Nama Nasabah:" GridPane.columnIndex="0" GridPane.rowIndex="0" />
            <Label text="Jenis Sampah:" GridPane.columnIndex="1" GridPane.rowIndex="0" />
            <Label text="Berat (kg):" GridPane.columnIndex="2" GridPane.rowIndex="0" />

            <TextField fx:id="fieldNama" promptText="Contoh: Budi Santoso"
                       GridPane.columnIndex="0" GridPane.rowIndex="1"
                       GridPane.hgrow="ALWAYS" />
            <ComboBox fx:id="comboJenis"
                      GridPane.columnIndex="1" GridPane.rowIndex="1" />
            <TextField fx:id="fieldBerat" promptText="Contoh: 2.5"
                       GridPane.columnIndex="2" GridPane.rowIndex="1" />
        </GridPane>

        <!-- onAction="#namaMethod" memanggil method di controller -->
        <HBox spacing="10">
            <Button text="Tambah" styleClass="tombol-utama" onAction="#tambahSetoran" />
            <Button fx:id="buttonHapus" text="Hapus" onAction="#hapusSetoran" />
            <Button text="Bersihkan" onAction="#bersihkanForm" />
        </HBox>

        <Label fx:id="labelPesan" styleClass="pesan" />

        <!-- property="nama" mengambil nilai dari method getNama() -->
        <TableView fx:id="tabel" VBox.vgrow="ALWAYS">
            <columns>
                <TableColumn text="Nama Nasabah">
                    <cellValueFactory>
                        <PropertyValueFactory property="nama" />
                    </cellValueFactory>
                </TableColumn>
                <TableColumn text="Jenis Sampah">
                    <cellValueFactory>
                        <PropertyValueFactory property="jenis" />
                    </cellValueFactory>
                </TableColumn>
                <TableColumn text="Berat (kg)">
                    <cellValueFactory>
                        <PropertyValueFactory property="berat" />
                    </cellValueFactory>
                </TableColumn>
                <TableColumn fx:id="kolomTotal" text="Total">
                    <cellValueFactory>
                        <PropertyValueFactory property="total" />
                    </cellValueFactory>
                </TableColumn>
            </columns>
            <columnResizePolicy>
                <TableView fx:constant="CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN" />
            </columnResizePolicy>
            <placeholder>
                <Label text="Belum ada data setoran." />
            </placeholder>
        </TableView>

        <Label fx:id="labelRingkasan" />
    </VBox>
</VBox>
```

## 🔍 Penjelasan Source Code

### 1. Class Utama Menjadi Singkat

Dibandingkan dengan contoh sebelumnya, `FxmlDemo` hanya memuat FXML dan membuka jendela. Ukuran jendela ditentukan oleh `prefWidth` dan `prefHeight` di file FXML.

`start()` menggunakan `throws IOException` karena file FXML mungkin gagal dibaca.

### 2. Menyiapkan Tampilan

```java
comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
comboJenis.setValue("Kertas");

tampilkanSebagaiRupiah(kolomTotal);
tabel.setItems(daftarSetoran);
```

Susunan tabel sudah dibuat di FXML. Di `initialize()`, controller mengisi pilihan, mengatur format Rupiah, dan memasang datanya.

### 3. Kolom Tabel di FXML

```xml
<TableColumn text="Nama Nasabah">
    <cellValueFactory>
        <PropertyValueFactory property="nama" />
    </cellValueFactory>
</TableColumn>
```

`property="nama"` mengambil nilai dari method `getNama()` pada `SetoranSampah`. Cara ini menggantikan `setCellValueFactory()` pada materi 05.

### 4. Menambah Setoran

```java
SetoranSampah setoran = new SetoranSampah(
    fieldNama.getText().trim(),
    comboJenis.getValue(),
    bacaBerat()
);
```

Pemeriksaan data dilakukan oleh constructor `SetoranSampah`. Jika nama kosong atau berat tidak lebih dari 0, constructor melempar `IllegalArgumentException`, lalu pesannya ditampilkan oleh blok `catch`.

Input berat yang bukan angka dianggap bernilai 0 oleh `bacaBerat()`, sehingga ikut ditolak dengan pesan yang sama.

### 5. Ringkasan Selalu Sesuai

```java
ListChangeListener<SetoranSampah> pemantau =
    perubahan -> perbaruiRingkasan();
daftarSetoran.addListener(pemantau);
```

`ListChangeListener` berjalan setiap kali isi daftar berubah. Karena itu, jumlah dan total nilai di bagian bawah selalu ikut berubah, baik saat data ditambah maupun dihapus.

### 6. Memasang CSS dari FXML

```xml
stylesheets="@../css/ecocycle.css"
```

Tanda `@` berarti lokasi dihitung dari posisi file FXML. Dari folder `fxml`, `..` naik satu folder, lalu masuk ke folder `css`.

### 7. Kesalahan yang Sering Terjadi

| Pesan Error | Penyebab |
|---|---|
| `Location is not set.` | Nama atau lokasi file pada `getResource()` salah |
| `ClassNotFoundException` | Nama class pada `fx:controller` salah |
| `Error resolving onAction='#...'` | Method dengan nama tersebut tidak ada di controller |
| `... because "this.comboJenis" is null` | `fx:id` tidak sama dengan nama atribut |
| `GridPane is not a valid type.` | Class belum di-import di file FXML |

Sebagian besar pesan error FXML menyertakan nomor baris, misalnya `setoran.fxml:50`, sehingga lokasi kesalahannya mudah dicari.

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run "-Dmain.class=_08_fxml.FxmlDemo"
```

Setelah aplikasi terbuka, tambahkan setoran baru, coba masukkan berat yang salah, lalu pilih satu baris dan klik **Hapus**.

## 📸 Hasil Program

### 1. Tampilan Awal

![Tampilan Awal](01-TampilanAwal.png)

Tabel berisi tiga data contoh dengan total nilai Rp23.250. Tombol **Hapus** nonaktif karena belum ada baris yang dipilih.

### 2. Input Salah

![Input Berat Salah](02-InputSalah.png)

Berat diisi dengan teks `dua`. Setoran tidak ditambahkan dan pesan kesalahan tampil berwarna merah melalui pseudo-class `:salah` dari `ecocycle.css`.

### 3. Tambah Setoran

![Tambah Setoran](03-TambahSetoran.png)

Setoran Kertas seberat 25 kg berhasil ditambahkan. Form kembali kosong, jumlah setoran menjadi 4, dan total nilai menjadi Rp48.250.

### 4. Hapus Setoran

![Setelah Konfirmasi Hapus](04-KonfirmasiHapus.png)

Baris Budi Santoso dipilih, tombol **Hapus** diklik, lalu penghapusan disetujui pada dialog konfirmasi. Datanya hilang dari tabel dan total nilai berkurang Rp5.000 menjadi Rp43.250.

## 🧪 Latihan

1. Tambahkan kolom **Harga/kg** dengan `property="hargaPerKg"` di `setoran.fxml`. Perhatikan bahwa kode Java tidak perlu diubah.
2. Tambahkan tombol **Hapus Semua** di FXML, lalu hubungkan ke method baru `hapusSemua()` di controller.
3. Ubah `#tambahSetoran` di FXML menjadi `#tambah`, jalankan program, baca pesan error-nya, lalu perbaiki kembali.

## 📝 Kesimpulan

FXML memisahkan susunan tampilan dari kode Java. `fx:id` menghubungkan komponen dengan atribut, `onAction` menghubungkan tombol dengan method, dan controller mengatur perilakunya.

Dengan pemisahan ini, tampilan dapat diubah tanpa mengganggu logika program, dan sebaliknya. Pola yang sama akan memudahkan pengembangan aplikasi yang lebih besar, seperti EcoCycle.

Seluruh materi JavaFX pada Pertemuan 14 sudah selesai. Ringkasannya tersedia di [README Pertemuan 14](../../../../README.md).

Materi sebelumnya: [07 — CSS Styling](../_07_css_styling/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 08 — FXML  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
