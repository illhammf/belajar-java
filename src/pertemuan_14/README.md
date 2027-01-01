# Pertemuan 14 — JavaFX GUI

## 📌 Deskripsi

**Pertemuan 14 — JavaFX GUI** membahas pembuatan aplikasi desktop menggunakan **JavaFX**. Materi ini merupakan lanjutan dari Java Swing pada [Pertemuan 13](../pertemuan_13/README.md).

Materi dibagi menjadi delapan contoh yang dipelajari berurutan, mulai dari menampilkan satu jendela sampai membuat aplikasi yang tampilannya terpisah dari kode program. Mulai materi 02, contohnya bertema **EcoCycle**, yaitu aplikasi bank sampah.

Data pada seluruh contoh masih disimpan sementara di memori, sehingga akan kembali ke awal ketika program ditutup.

## 👋 Mulai dari Sini

Bagian ini menjelaskan gambaran besar JavaFX sebelum masuk ke kode. Jika baru pertama kali belajar JavaFX, baca bagian ini terlebih dahulu.

### 1. Apa Itu JavaFX?

JavaFX adalah kumpulan library Java untuk membuat aplikasi desktop, yaitu aplikasi yang memiliki jendela, tombol, form, dan tabel.

Pada pertemuan-pertemuan awal, program berjalan di terminal. Dengan JavaFX, hal yang sama dilakukan melalui tampilan:

| Program Terminal | Aplikasi JavaFX |
|---|---|
| Menampilkan teks dengan `System.out.println()` | Menampilkan teks dengan `Label` |
| Membaca input dengan `Scanner` | Membaca input dengan `TextField` |
| Memilih menu dengan mengetik angka | Memilih tindakan dengan mengeklik `Button` |
| Menampilkan daftar data dengan perulangan | Menampilkan daftar data dengan `TableView` |

Ada satu perbedaan penting. Di terminal, program menentukan urutan langkahnya. Di aplikasi GUI, **pengguna bebas menentukan** apa yang diklik lebih dulu, dan program menunggu untuk merespons.

Berikut contoh aplikasi JavaFX sederhana dari materi 01:

![Contoh Aplikasi JavaFX](src/main/java/_01_hello_javafx/HelloJavaFX.png)

### 2. Bagian Utama Aplikasi JavaFX

Aplikasi JavaFX dapat dibayangkan seperti pertunjukan di atas panggung:

| Bagian | Ibarat | Di Aplikasi |
|---|---|---|
| `Stage` | Panggung | Jendela aplikasi |
| `Scene` | Adegan di atas panggung | Seluruh isi jendela |
| Layout | Pengatur posisi pemain | Mengatur letak komponen, misalnya `VBox` |
| Control | Pemain | Komponen yang dilihat pengguna, misalnya `Button` |

Setiap bagian berada di dalam bagian lainnya:

```text
┌─ Stage ──────────────────────────────────┐
│ ┌─ Scene ──────────────────────────────┐ │
│ │ ┌─ Layout ─────────────────────────┐ │ │
│ │ │   Label    TextField    Button   │ │ │
│ │ └──────────────────────────────────┘ │ │
│ └──────────────────────────────────────┘ │
└──────────────────────────────────────────┘
```

### 3. Bentuk Kode yang Paling Sederhana

```java
public class HaloJavaFX extends Application {

    @Override
    public void start(Stage stage) {

        Label label = new Label("Halo, JavaFX!");  // Control: isi yang terlihat
        StackPane root = new StackPane(label);      // Layout: mengatur posisi isi
        Scene scene = new Scene(root, 300, 150);    // Scene: wadah seluruh isi

        stage.setTitle("Aplikasi Pertama");
        stage.setScene(scene);                      // Stage: jendela aplikasi
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

Urutannya selalu sama: **buat control → masukkan ke layout → masukkan layout ke Scene → pasang Scene ke Stage → tampilkan**.

Potongan kode ini hanya untuk dibaca dan belum menyertakan `import`. Versi lengkap yang dapat dijalankan tersedia pada materi 01.

Perhatikan juga `extends Application` dan `@Override`. Konsep inheritance dan polymorphism dari pertemuan sebelumnya langsung digunakan di sini.

### 4. Apa Bedanya dengan Java Swing?

Konsep yang dipelajari pada Pertemuan 13 tetap berguna karena banyak bagian JavaFX memiliki padanan di Swing:

| Kebutuhan | Java Swing | JavaFX |
|---|---|---|
| Jendela | `JFrame` | `Stage` |
| Menyusun komponen | `JPanel` dan Layout Manager | `VBox`, `HBox`, `GridPane`, dan lainnya |
| Merespons klik tombol | `addActionListener()` | `setOnAction()` |
| Tabel | `JTable` | `TableView` |
| Dialog | `JOptionPane` | `Alert` dan dialog lainnya |
| Mengatur warna dan gaya | Kode Java | Kode Java atau file CSS |
| Menyusun tampilan | Kode Java | Kode Java atau file FXML |
| Ketersediaan | Sudah ada di JDK | Ditambahkan melalui Maven |

### 5. Mengapa Menggunakan Maven?

JavaFX tidak termasuk di dalam JDK 25 yang digunakan pada pembelajaran ini, sehingga library-nya harus ditambahkan. Pekerjaan itu dilakukan oleh **Apache Maven**.

Maven membaca file `pom.xml`, yaitu daftar kebutuhan proyek, kemudian:

1. Mengunduh JavaFX secara otomatis.
2. Mengompilasi seluruh file Java.
3. Menjalankan aplikasi.

Karena itu, contoh pada pertemuan ini dijalankan dengan perintah `mvn javafx:run`, bukan dengan `javac` dan `java` seperti Pertemuan 13. Koneksi internet diperlukan ketika perintah dijalankan pertama kali.

### 6. Urutan Belajar

Pelajari materi dari atas ke bawah. Setiap materi menjawab satu pertanyaan:

| No. | Materi | Pertanyaan yang Dijawab |
|---|---|---|
| 00 | [Persiapan dan Instalasi](00_instalasi/README.md) | Apa saja yang harus dipasang? |
| 01 | [Hello JavaFX](src/main/java/_01_hello_javafx/README.md) | Bagaimana cara menampilkan jendela? |
| 02 | [JavaFX Controls](src/main/java/_02_javafx_controls/README.md) | Bagaimana cara menerima input pengguna? |
| 03 | [Layout Panes](src/main/java/_03_layout_panes/README.md) | Bagaimana cara menyusun komponen agar rapi? |
| 04 | [Event Handling](src/main/java/_04_event_handling/README.md) | Bagaimana cara merespons tindakan pengguna? |
| 05 | [TableView](src/main/java/_05_tableview/README.md) | Bagaimana cara menampilkan banyak data? |
| 06 | [Dialog dan Alert](src/main/java/_06_dialog_alert/README.md) | Bagaimana cara memberi pesan dan meminta konfirmasi? |
| 07 | [CSS Styling](src/main/java/_07_css_styling/README.md) | Bagaimana cara mempercantik tampilan? |
| 08 | [FXML](src/main/java/_08_fxml/README.md) | Bagaimana cara memisahkan tampilan dari kode? |

Untuk setiap materi, disarankan menjalankan programnya terlebih dahulu, membaca penjelasannya, lalu mengerjakan latihan di bagian akhir.

## 🎯 Tujuan Pembelajaran

Setelah menyelesaikan materi Pertemuan 14, mahasiswa diharapkan mampu:

1. Memahami struktur aplikasi JavaFX yang terdiri dari Stage, Scene, layout, dan control.
2. Menjalankan proyek JavaFX menggunakan Apache Maven.
3. Menerima input menggunakan berbagai control JavaFX.
4. Menyusun tampilan menggunakan layout pane.
5. Menangani interaksi pengguna melalui event handling.
6. Mengelola kumpulan data menggunakan `TableView` dan `ObservableList`.
7. Menampilkan pesan dan konfirmasi menggunakan dialog.
8. Mengatur tampilan aplikasi menggunakan CSS.
9. Memisahkan tampilan dan logika program menggunakan FXML dan controller.
10. Menggabungkan seluruh materi dalam satu aplikasi sederhana.

## 🛠️ Teknologi dan Tools

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Framework GUI | JavaFX 25 |
| Pengatur Tampilan | JavaFX CSS dan FXML |
| Build Tool | Apache Maven |
| IDE | Visual Studio Code |
| Java Development Kit | JDK 25 |
| Version Control | Git dan GitHub |

## 📂 Struktur Folder

```text
pertemuan_14/
├── 00_instalasi/
│   ├── ApacheMaven.png
│   └── README.md
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── _01_hello_javafx/
│       │   │   ├── HelloJavaFX.java
│       │   │   ├── HelloJavaFX.png
│       │   │   └── README.md
│       │   │
│       │   ├── _02_javafx_controls/
│       │   │   ├── JavaFXControlsDemo.java
│       │   │   ├── 01-FormNasabah.png
│       │   │   ├── 02-DataNasabah.png
│       │   │   └── README.md
│       │   │
│       │   ├── _03_layout_panes/
│       │   │   ├── LayoutPanesDemo.java
│       │   │   ├── 01-LayoutPanes.png
│       │   │   ├── 02-FlowPane.png
│       │   │   └── README.md
│       │   │
│       │   ├── _04_event_handling/
│       │   │   ├── EventHandlingDemo.java
│       │   │   ├── 01-ValidasiInput.png
│       │   │   ├── 02-SetoranTercatat.png
│       │   │   ├── 03-ResetForm.png
│       │   │   └── README.md
│       │   │
│       │   ├── _05_tableview/
│       │   │   ├── SetoranSampah.java
│       │   │   ├── TableViewDemo.java
│       │   │   ├── 01-TampilanAwal.png
│       │   │   ├── 02-TambahSetoran.png
│       │   │   ├── 03-PilihBaris.png
│       │   │   ├── 04-UbahSetoran.png
│       │   │   ├── 05-HapusSetoran.png
│       │   │   └── README.md
│       │   │
│       │   ├── _06_dialog_alert/
│       │   │   ├── DialogAlertDemo.java
│       │   │   ├── Nasabah.java
│       │   │   ├── 01-TampilanAwal.png
│       │   │   ├── 02-Peringatan.png
│       │   │   ├── 03-TambahNasabah.png
│       │   │   ├── 04-Informasi.png
│       │   │   ├── 05-UbahLayanan.png
│       │   │   ├── 06-GagalMenghapus.png
│       │   │   ├── 07-KonfirmasiHapus.png
│       │   │   └── README.md
│       │   │
│       │   ├── _07_css_styling/
│       │   │   ├── CssStylingDemo.java
│       │   │   ├── 01-TanpaCSS.png
│       │   │   ├── 02-DenganCSS.png
│       │   │   ├── 03-InputSalah.png
│       │   │   ├── 04-ModeGelap.png
│       │   │   └── README.md
│       │   │
│       │   └── _08_fxml/
│       │       ├── FxmlDemo.java
│       │       ├── SetoranController.java
│       │       ├── 01-TampilanAwal.png
│       │       ├── 02-InputSalah.png
│       │       ├── 03-TambahSetoran.png
│       │       ├── 04-KonfirmasiHapus.png
│       │       └── README.md
│       │
│       └── resources/
│           ├── css/
│           │   └── ecocycle.css
│           │
│           └── fxml/
│               └── setoran.fxml
│
├── pom.xml
├── README.md
└── Week 14 -  Class Presentation and Cource Review.pdf
```

Keterangan:

- `00_instalasi/` — Panduan memasang JDK, Maven, dan Visual Studio Code.
- `src/main/java/` — Source code, `README.md`, dan screenshot hasil program setiap materi.
- `src/main/resources/` — File selain Java yang dibutuhkan aplikasi, yaitu CSS dan FXML.
- `pom.xml` — Konfigurasi proyek Maven, termasuk versi JavaFX.

Ketika program dijalankan, Maven membuat folder `target/` yang berisi hasil kompilasi. Folder ini dibuat otomatis dan tidak perlu diubah.

## 📚 Materi Pembelajaran

### 1. Hello JavaFX

Materi pertama memperkenalkan struktur dasar aplikasi JavaFX: class yang mewarisi `Application`, method `start()`, `Stage`, dan `Scene`. Program menampilkan dua teks yang berubah ketika tombol diklik.

**Contoh praktik:** [_01_hello_javafx](src/main/java/_01_hello_javafx/README.md)

### 2. JavaFX Controls

Control adalah komponen yang dilihat dan digunakan pengguna. Materi ini menggunakannya untuk membuat form data nasabah.

| Kebutuhan | Control |
|---|---|
| Input teks | `TextField`, `PasswordField`, `TextArea` |
| Memilih dari daftar | `ComboBox`, `ChoiceBox` |
| Memilih tanggal | `DatePicker` |
| Memilih satu pilihan | `RadioButton` |
| Memilih beberapa pilihan | `CheckBox` |
| Menjalankan aksi | `Button` |

**Contoh praktik:** [_02_javafx_controls](src/main/java/_02_javafx_controls/README.md)

### 3. Layout Panes

Layout pane mengatur posisi dan ukuran komponen, sehingga koordinatnya tidak perlu ditentukan satu per satu.

| Layout | Susunan |
|---|---|
| `HBox` | Mendatar dari kiri ke kanan |
| `VBox` | Menurun dari atas ke bawah |
| `GridPane` | Kolom dan baris |
| `FlowPane` | Mendatar, lalu turun baris jika tidak muat |
| `StackPane` | Bertumpuk |
| `BorderPane` | Lima wilayah: atas, bawah, kiri, kanan, dan tengah |

**Contoh praktik:** [_03_layout_panes](src/main/java/_03_layout_panes/README.md)

### 4. Event Handling

Event adalah kejadian pada aplikasi, misalnya tombol diklik atau tombol keyboard ditekan. Materi ini membahas `ActionEvent`, `MouseEvent`, `KeyEvent`, dan `ChangeListener`, yang ditulis menggunakan lambda expression.

**Contoh praktik:** [_04_event_handling](src/main/java/_04_event_handling/README.md)

### 5. TableView

`TableView` menampilkan kumpulan objek dalam bentuk tabel. Datanya disimpan di `ObservableList`, sehingga tabel ikut berubah ketika data ditambah atau dihapus. Materi ini juga mulai memisahkan class data dari class tampilan.

**Contoh praktik:** [_05_tableview](src/main/java/_05_tableview/README.md)

### 6. Dialog dan Alert

Dialog adalah jendela kecil untuk menampilkan pesan, meminta input, atau meminta konfirmasi. Materi ini membahas `Alert`, `TextInputDialog`, dan `ChoiceDialog`, termasuk cara membaca jawaban pengguna melalui `Optional`.

**Contoh praktik:** [_06_dialog_alert](src/main/java/_06_dialog_alert/README.md)

### 7. CSS Styling

CSS mengatur warna, ukuran teks, dan bentuk komponen dari file terpisah. Materi ini membahas style class, ID, pseudo-class, variabel warna, dan mode gelap.

**Contoh praktik:** [_07_css_styling](src/main/java/_07_css_styling/README.md)

### 8. FXML

FXML memindahkan susunan tampilan dari kode Java ke file tersendiri. Perilakunya diatur oleh controller yang terhubung melalui `fx:id` dan `onAction`.

**Contoh praktik:** [_08_fxml](src/main/java/_08_fxml/README.md)

## 🚀 Praktik Integrasi — Setoran Sampah EcoCycle

Materi kedelapan sekaligus menggabungkan seluruh materi sebelumnya ke dalam satu aplikasi pengelolaan setoran sampah. Fiturnya meliputi:

1. Menambahkan setoran berdasarkan nama nasabah, jenis sampah, dan berat.
2. Memeriksa input dan menampilkan pesan kesalahan.
3. Menghitung nilai setoran berdasarkan jenis sampah.
4. Menampilkan data dalam tabel.
5. Menghapus setoran dengan konfirmasi.
6. Menampilkan jumlah setoran dan total nilai secara otomatis.

### Gambaran Aplikasi

![Tampilan Awal Setoran Sampah](src/main/java/_08_fxml/01-TampilanAwal.png)

*Gambar 1. Tampilan awal dengan tiga data contoh.*

![Input Salah](src/main/java/_08_fxml/02-InputSalah.png)

*Gambar 2. Pesan kesalahan ketika berat bukan angka.*

![Tambah Setoran](src/main/java/_08_fxml/03-TambahSetoran.png)

*Gambar 3. Setoran baru berhasil ditambahkan.*

![Hapus Setoran](src/main/java/_08_fxml/04-KonfirmasiHapus.png)

*Gambar 4. Data setelah penghapusan dikonfirmasi.*

**Dokumentasi lengkap:** [_08_fxml](src/main/java/_08_fxml/README.md)

### Pemetaan Integrasi Materi

| Materi | Implementasi pada Aplikasi |
|---|---|
| Hello JavaFX | `Application`, `Stage`, dan `Scene` di `FxmlDemo` |
| JavaFX Controls | `TextField`, `ComboBox`, `Button`, dan `Label` |
| Layout Panes | `VBox`, `HBox`, dan `GridPane` |
| Event Handling | `onAction` pada tombol dan listener pada daftar data |
| TableView | Tabel setoran dan class `SetoranSampah` dari materi 05 |
| Dialog dan Alert | Konfirmasi sebelum menghapus data |
| CSS Styling | `ecocycle.css` dari materi 07 |
| FXML | `setoran.fxml` dan `SetoranController` |

## ▶️ Cara Menjalankan Program

### 1. Persiapan

Pastikan JDK 25 dan Apache Maven sudah terpasang:

```powershell
java -version
mvn -version
```

Jika salah satunya belum tersedia, ikuti [panduan instalasi](00_instalasi/README.md).

### 2. Masuk ke Folder Pertemuan 14

Dari direktori utama repository **Belajar Java**:

```powershell
cd src/pertemuan_14
```

Semua perintah berikutnya dijalankan dari folder ini karena `pom.xml` berada di sini.

### 3. Menjalankan Contoh Pertama

```powershell
mvn javafx:run
```

Tanpa pengaturan tambahan, perintah ini menjalankan materi 01.

### 4. Menjalankan Contoh Lainnya

Tambahkan nama class yang ingin dijalankan. Tanda kutip harus ikut ditulis:

| Materi | Perintah |
|---|---|
| 01 — Hello JavaFX | `mvn javafx:run "-Dmain.class=_01_hello_javafx.HelloJavaFX"` |
| 02 — JavaFX Controls | `mvn javafx:run "-Dmain.class=_02_javafx_controls.JavaFXControlsDemo"` |
| 03 — Layout Panes | `mvn javafx:run "-Dmain.class=_03_layout_panes.LayoutPanesDemo"` |
| 04 — Event Handling | `mvn javafx:run "-Dmain.class=_04_event_handling.EventHandlingDemo"` |
| 05 — TableView | `mvn javafx:run "-Dmain.class=_05_tableview.TableViewDemo"` |
| 06 — Dialog dan Alert | `mvn javafx:run "-Dmain.class=_06_dialog_alert.DialogAlertDemo"` |
| 07 — CSS Styling | `mvn javafx:run "-Dmain.class=_07_css_styling.CssStylingDemo"` |
| 08 — FXML | `mvn javafx:run "-Dmain.class=_08_fxml.FxmlDemo"` |

Tutup jendela aplikasi untuk mengakhiri program dan kembali ke terminal.

### 5. Jika Terjadi Error

| Pesan di Terminal | Penyebab dan Solusi |
|---|---|
| `The term 'mvn' is not recognized` | Maven belum terpasang atau belum masuk ke `Path`. Ikuti panduan instalasi, lalu buka terminal baru. |
| `No plugin found for prefix 'javafx'` | Terminal tidak berada di folder `src/pertemuan_14`. |
| `Could not find or load main class` | Nama package atau class pada perintah salah ketik. |
| `JavaFX runtime components are missing` | Program dijalankan langsung dengan `java`. Gunakan `mvn javafx:run`. |

## 📖 Referensi

- [Dokumentasi JavaFX](https://openjfx.io/openjfx-docs/)
- [Situs resmi Apache Maven](https://maven.apache.org/)
- `Week 14 -  Class Presentation and Cource Review.pdf`

Slide Sesi 14 membahas presentasi project akhir dan review materi perkuliahan. Materi JavaFX pada folder ini disusun sebagai lanjutan Java GUI dan persiapan untuk mengembangkan EcoCycle dengan JavaFX.

## 📝 Kesimpulan

Pada Pertemuan 14, mahasiswa mempelajari pembuatan aplikasi desktop menggunakan JavaFX, mulai dari satu jendela sederhana hingga aplikasi yang memiliki form, tabel, dialog, dan tampilan yang rapi.

Setiap bagian memiliki tugasnya sendiri: Java mengatur data dan perilaku, FXML menyusun tampilan, CSS mengatur gaya, dan Maven mengelola library serta menjalankan program.

Tahap berikutnya adalah [EcoCycle Pertemuan 14](../project_ecocycle/pertemuan_14/README.md), yaitu project yang menerapkan JavaFX dan menyimpan datanya secara permanen di database PostgreSQL.

---

**Mata Kuliah:** Pemrograman Berorientasi Objek  
**Pertemuan:** 14  
**Materi:** JavaFX GUI  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
