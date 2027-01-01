# 03 — Layout Panes

## 📌 Deskripsi

**Layout Panes** merupakan contoh program ketiga pada materi Pertemuan 14 — JavaFX GUI.

Layout pane adalah wadah yang mengatur posisi dan ukuran komponen di dalam jendela. Dengan layout pane, posisi setiap komponen tidak perlu ditentukan satu per satu menggunakan koordinat.

Program ini menampilkan halaman sederhana **EcoCycle** yang tersusun dari enam layout: `HBox`, `VBox`, `GridPane`, `FlowPane`, `StackPane`, dan `BorderPane`. Setiap area diberi nama layout yang digunakan agar perbedaannya mudah dilihat.

Tombol pada contoh ini belum memiliki aksi karena fokusnya adalah susunan tampilan.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami fungsi layout pane pada JavaFX.
2. Menyusun komponen secara horizontal menggunakan `HBox`.
3. Menyusun komponen secara vertikal menggunakan `VBox`.
4. Menyusun form berdasarkan kolom dan baris menggunakan `GridPane`.
5. Membuat susunan yang dapat turun baris menggunakan `FlowPane`.
6. Menumpuk komponen menggunakan `StackPane`.
7. Membagi jendela menjadi lima wilayah menggunakan `BorderPane`.
8. Menggabungkan beberapa layout dalam satu tampilan.
9. Mengatur jarak menggunakan spacing, padding, dan margin.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Package | `javafx.scene.layout` |
| Layout | HBox, VBox, GridPane, FlowPane, StackPane, dan BorderPane |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_03_layout_panes/
├── LayoutPanesDemo.java
├── 01-LayoutPanes.png
├── 02-FlowPane.png
└── README.md
```

Keterangan:

- `LayoutPanesDemo.java` — Source code demonstrasi Layout Panes.
- `01-LayoutPanes.png` — Screenshot tampilan awal.
- `02-FlowPane.png` — Screenshot setelah jendela dikecilkan.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### Ringkasan Layout

| Layout | Cara Menyusun | Contoh Penggunaan |
|---|---|---|
| `HBox` | Kiri ke kanan | Header, deretan tombol |
| `VBox` | Atas ke bawah | Menu samping |
| `GridPane` | Kolom dan baris | Form input |
| `FlowPane` | Berurutan, turun baris jika tidak cukup | Daftar kategori atau tag |
| `StackPane` | Bertumpuk | Teks di atas kartu atau gambar |
| `BorderPane` | Lima wilayah | Kerangka utama aplikasi |

### 1. HBox

`HBox` menyusun komponen secara horizontal dari kiri ke kanan.

```java
Region pemisah = new Region();
HBox.setHgrow(pemisah, Priority.ALWAYS);

HBox header = new HBox(10, labelAplikasi, pemisah, labelPetugas);
```

`Region` adalah area kosong. Karena diatur dengan `Priority.ALWAYS`, area tersebut mengambil seluruh sisa ruang, sehingga `labelPetugas` terdorong ke ujung kanan.

### 2. VBox

`VBox` menyusun komponen secara vertikal dari atas ke bawah.

```java
buttonDashboard.setMaxWidth(Double.MAX_VALUE);
```

Secara bawaan, lebar tombol mengikuti panjang teksnya. `setMaxWidth(Double.MAX_VALUE)` mengizinkan tombol melebar memenuhi `VBox`, sehingga semua tombol menu memiliki lebar yang sama.

### 3. GridPane

`GridPane` menyusun komponen berdasarkan kolom dan baris. Nomor kolom dan baris dimulai dari 0.

```java
formSetoran.add(new Label("Nama Nasabah:"), 0, 0);
formSetoran.add(fieldNama, 1, 0);
```

Urutan parameternya adalah **kolom terlebih dahulu, kemudian baris**:

| | Kolom 0 | Kolom 1 |
|---|---|---|
| **Baris 0** | Nama Nasabah | `fieldNama` |
| **Baris 1** | Jenis Sampah | `comboJenis` |
| **Baris 2** | Berat (kg) | `fieldBerat` |
| **Baris 3** | `buttonSimpan` | (gabungan dengan kolom 0) |

Tombol Simpan Setoran menempati dua kolom sekaligus:

```java
formSetoran.add(buttonSimpan, 0, 3, 2, 1);
```

Dua angka terakhir berarti tombol memakai 2 kolom dan 1 baris.

### 4. FlowPane

`FlowPane` menyusun komponen secara berurutan. Jika ruangnya tidak cukup, komponen pindah ke baris berikutnya.

```java
FlowPane kategoriSampah = new FlowPane(8, 8);
```

Angka pertama adalah jarak horizontal, dan angka kedua adalah jarak vertikal.

### 5. StackPane

`StackPane` menumpuk komponen di tempat yang sama. Komponen yang ditambahkan terakhir berada paling depan.

```java
StackPane kartuSaldo = new StackPane(kartu, labelSaldo);
```

`kartu` menjadi latar belakang, sedangkan `labelSaldo` tampil di atasnya. Jika urutannya dibalik, teks akan tertutup kartu.

### 6. BorderPane

`BorderPane` membagi area menjadi lima wilayah.

```text
┌─────────────────────────────┐
│             TOP             │
├────────┬───────────┬────────┤
│  LEFT  │  CENTER   │ RIGHT  │
├────────┴───────────┴────────┤
│           BOTTOM            │
└─────────────────────────────┘
```

```java
root.setTop(header);
root.setLeft(buatBagian("VBox - Menu", menu));
root.setCenter(konten);
root.setRight(buatBagian("StackPane - Saldo", kartuSaldo));
root.setBottom(footer);
```

Wilayah `CENTER` mengambil seluruh sisa ruang. Wilayah yang tidak diisi tidak memakan tempat.

### 7. Spacing, Padding, dan Margin

| Pengaturan | Fungsi | Contoh |
|---|---|---|
| Spacing | Jarak antarkomponen di dalam layout | `new VBox(8, ...)` |
| Padding | Jarak antara tepi layout dan isinya | `setPadding(new Insets(12))` |
| Margin | Jarak di luar sebuah komponen | `BorderPane.setMargin(konten, new Insets(10))` |

`Insets` dengan satu angka berlaku untuk semua sisi. `Insets` dengan empat angka berurutan: atas, kanan, bawah, kiri.

### 8. Perbandingan dengan Java Swing

| Java Swing | JavaFX |
|---|---|
| `BoxLayout` | `HBox` dan `VBox` |
| `GridLayout` | `GridPane` (ukuran setiap kolom boleh berbeda) |
| `FlowLayout` | `FlowPane` |
| `BorderLayout` | `BorderPane` |
| `NORTH`, `WEST`, `CENTER`, `EAST`, `SOUTH` | `top`, `left`, `center`, `right`, `bottom` |

Di Swing, layout dipasang pada panel, misalnya `new JPanel(new FlowLayout())`. Di JavaFX, layout itu sendiri sudah menjadi wadahnya.

## 💻 Source Code

File: `LayoutPanesDemo.java`

```java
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
```

## 🔍 Penjelasan Source Code

### 1. Menggabungkan Beberapa Layout

Layout dapat dimasukkan ke dalam layout lain. Susunan pada program ini adalah:

```text
BorderPane (root)
├── top     → HBox (header)
├── left    → VBox (menu)
├── center  → VBox (konten)
│             ├── GridPane (form setoran)
│             └── FlowPane (kategori sampah)
├── right   → StackPane (saldo)
└── bottom  → HBox (footer)
```

Cara ini umum digunakan pada aplikasi desktop: `BorderPane` menjadi kerangka, kemudian setiap wilayah diisi layout yang sesuai.

### 2. Membuat Kolom Input Melebar

```java
GridPane.setHgrow(fieldNama, Priority.ALWAYS);
```

Kolom yang berisi `fieldNama` akan mengambil sisa ruang ketika jendela diperbesar. `fieldBerat` ikut melebar karena berada di kolom yang sama.

### 3. Method buatBagian()

```java
private VBox buatBagian(String judul, Node isi) {

    VBox bagian = new VBox(10, new Label(judul), isi);
    bagian.setPadding(new Insets(12));
    bagian.setBorder(Border.stroke(Color.LIGHTGRAY));

    return bagian;
}
```

Method ini membungkus sebuah layout dengan judul dan garis tepi. Karena dipakai untuk empat area, kode yang sama tidak perlu ditulis berulang.

Parameter `isi` bertipe `Node`, yaitu class induk semua komponen JavaFX. Karena itu, `VBox`, `GridPane`, `FlowPane`, dan `StackPane` dapat dikirim ke method yang sama. Ini merupakan contoh penerapan **polymorphism**.

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run "-Dmain.class=_03_layout_panes.LayoutPanesDemo"
```

Setelah aplikasi terbuka, coba perbesar dan perkecil jendelanya untuk melihat perubahan setiap layout.

## 📸 Hasil Program

### 1. Tampilan Awal

![Tampilan Awal Layout Panes](01-LayoutPanes.png)

Keenam layout tampil dalam satu jendela. Semua tombol kategori pada `FlowPane` masih muat dalam satu baris.

### 2. Jendela Dikecilkan

![FlowPane Setelah Jendela Dikecilkan](02-FlowPane.png)

Ketika jendela dikecilkan, tombol **Logam**, **Kaca**, dan **Elektronik** pindah ke baris kedua. Kolom input pada `GridPane` juga ikut menyempit.

Perhatikan label `Nama N...` dan `Jenis Sa...`. Ruang pada `GridPane` sudah tidak cukup, sehingga JavaFX memotong teks dan menggantinya dengan tanda `...`. Cara mencegahnya dapat dicoba pada latihan nomor 3.

## 🧪 Latihan

1. Tambahkan tombol **Keluar** di bagian bawah menu dengan lebar yang sama seperti tombol lainnya.
2. Tambahkan baris **Tanggal Setoran** menggunakan `DatePicker` pada form, lalu pindahkan tombol Simpan Setoran ke baris berikutnya.
3. Cegah label `Nama Nasabah:` terpotong ketika jendela dikecilkan. Petunjuk: simpan label ke dalam variabel, lalu panggil `setMinWidth(Region.USE_PREF_SIZE)`.

## 📝 Kesimpulan

Setiap layout pane memiliki cara menyusun yang berbeda, sehingga pemilihannya bergantung pada kebutuhan tampilan. `GridPane` cocok untuk form, `HBox` dan `VBox` untuk deretan komponen, `FlowPane` untuk daftar yang jumlahnya dapat bertambah, dan `BorderPane` untuk kerangka utama aplikasi.

Dengan menggabungkan beberapa layout, tampilan dapat mengikuti perubahan ukuran jendela tanpa menghitung posisi secara manual.

Materi berikutnya adalah [04 — Event Handling](../_04_event_handling/README.md), yaitu cara membuat komponen merespons tindakan pengguna.

Materi sebelumnya: [02 — JavaFX Controls](../_02_javafx_controls/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 03 — Layout Panes  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
