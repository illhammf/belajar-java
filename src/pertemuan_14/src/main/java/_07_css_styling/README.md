# 07 — CSS Styling

## 📌 Deskripsi

**CSS Styling** merupakan contoh program ketujuh pada materi Pertemuan 14 — JavaFX GUI.

CSS (Cascading Style Sheets) digunakan untuk mengatur tampilan, seperti warna, ukuran teks, dan sudut kotak. Di JavaFX, CSS membuat kode tampilan terpisah dari kode program.

Program ini menampilkan dashboard sederhana **EcoCycle**. Aplikasi dibuka tanpa CSS, lalu CSS dipasang melalui tombol **Terapkan CSS**, sehingga perbedaannya terlihat jelas. Program juga menyediakan **Mode Gelap**.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami fungsi CSS pada JavaFX.
2. Memuat file CSS dari folder `resources`.
3. Menggunakan style class dan ID selector.
4. Menggunakan pseudo-class seperti `:hover` dan `:focused`.
5. Membuat pseudo-class sendiri melalui `PseudoClass`.
6. Menyimpan warna sebagai variabel.
7. Membuat mode gelap dengan mengganti nilai variabel.
8. Memahami urutan prioritas style.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java dan JavaFX CSS |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Komponen Utama | Stylesheet, style class, ID, dan PseudoClass |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

File Java dan file CSS berada di folder yang berbeda:

```text
src/main/java/_07_css_styling/
├── CssStylingDemo.java
├── 01-TanpaCSS.png
├── 02-DenganCSS.png
├── 03-InputSalah.png
├── 04-ModeGelap.png
└── README.md

src/main/resources/css/
└── ecocycle.css
```

Keterangan:

- `CssStylingDemo.java` — Source code demonstrasi CSS Styling.
- `ecocycle.css` — Aturan tampilan aplikasi.
- `01-TanpaCSS.png` — Screenshot sebelum CSS diterapkan.
- `02-DenganCSS.png` — Screenshot setelah CSS diterapkan.
- `03-InputSalah.png` — Screenshot input yang ditandai salah.
- `04-ModeGelap.png` — Screenshot mode gelap.
- `README.md` — Dokumentasi pembelajaran.

File CSS diletakkan di `src/main/resources` karena Maven hanya mengompilasi file `.java` dari folder `src/main/java`. File lain, seperti CSS, FXML, dan gambar aplikasi, diambil dari folder `resources`.

## 📚 Materi yang Dipelajari

### 1. Memuat File CSS

```java
String css = getClass().getResource("/css/ecocycle.css").toExternalForm();
```

`getResource()` mencari file di dalam folder `resources`. Tanda `/` di awal berarti pencarian dimulai dari folder paling luar.

CSS kemudian dipasang pada `Scene`:

```java
scene.getStylesheets().add(css);
```

**Catatan:** Jika muncul `NullPointerException` pada baris `getResource()`, periksa kembali nama dan lokasi file CSS.

### 2. Bentuk Aturan CSS

```css
.kartu-judul {
    -fx-text-fill: -warna-redup;
}
```

| Bagian | Nama | Arti |
|---|---|---|
| `.kartu-judul` | Selector | Komponen yang diatur |
| `-fx-text-fill` | Property | Hal yang diubah |
| `-warna-redup` | Value | Nilai yang diberikan |

Property CSS pada JavaFX diawali dengan `-fx-`.

### 3. Jenis Selector

| Selector | Berlaku Untuk | Cara Memasang di Java |
|---|---|---|
| `.label`, `.button` | Semua komponen dengan jenis tersebut | Sudah tersedia dari JavaFX |
| `.kartu` | Komponen yang diberi style class | `getStyleClass().add("kartu")` |
| `#judul` | Satu komponen dengan ID tersebut | `setId("judul")` |
| `.header .label` | Label yang berada di dalam header | Mengikuti susunan komponen |
| `.button:hover` | Tombol ketika disentuh mouse | Otomatis |

Gunakan style class jika gaya dipakai beberapa komponen, dan ID jika hanya dipakai satu komponen.

### 4. Pseudo-Class

Pseudo-class mengatur tampilan ketika komponen berada pada keadaan tertentu.

| Pseudo-Class | Aktif Ketika |
|---|---|
| `:hover` | Mouse berada di atas komponen |
| `:focused` | Komponen sedang aktif |
| `:disabled` | Komponen dinonaktifkan |
| `:selected` | Komponen dipilih, misalnya CheckBox |

Pseudo-class juga dapat dibuat sendiri. Pada contoh ini dibuat `:salah` untuk menandai input yang tidak valid:

```java
private static final PseudoClass SALAH =
    PseudoClass.getPseudoClass("salah");
```

```css
.text-field:salah {
    -fx-border-color: -warna-bahaya;
}
```

### 5. Variabel Warna

Warna yang sering dipakai disimpan satu kali di `.root`, kemudian digunakan berulang kali.

```css
-warna-utama: #2E7D32;
```

Jika warna utama ingin diganti, cukup ubah satu baris tersebut. `.root` adalah style class yang otomatis dimiliki layout paling luar.

### 6. Property yang Sering Digunakan

| Property | Fungsi |
|---|---|
| `-fx-background-color` | Warna latar |
| `-fx-text-fill` | Warna teks |
| `-fx-font-size` | Ukuran teks |
| `-fx-font-weight` | Ketebalan teks |
| `-fx-padding` | Jarak antara tepi dan isi |
| `-fx-background-radius` | Kelengkungan sudut latar |
| `-fx-border-color` | Warna garis tepi |
| `-fx-effect` | Efek, misalnya bayangan |
| `-fx-cursor` | Bentuk kursor mouse |

### 7. Urutan Prioritas Style

Jika satu komponen diatur dari beberapa tempat, yang dipakai adalah yang prioritasnya lebih tinggi:

| Prioritas | Sumber | Contoh |
|---|---|---|
| 1 (tertinggi) | Inline style | `setStyle("-fx-font-style: italic;")` |
| 2 | File CSS | `ecocycle.css` |
| 3 | Method Java | `setTextFill(Color.RED)` |
| 4 (terendah) | Tampilan bawaan JavaFX | Modena |

Karena itu, `setTextFill()` dapat terlihat tidak berpengaruh jika warna teks sudah diatur di file CSS.

### 8. Perbandingan dengan Java Swing

| Java Swing | JavaFX |
|---|---|
| `setBackground()` | `-fx-background-color` |
| `setForeground()` | `-fx-text-fill` |
| `setFont()` | `-fx-font-size` dan `-fx-font-weight` |
| `setBorder()` | `-fx-border-color` dan `-fx-padding` |
| Gaya ditulis di kode Java | Gaya dapat dipisah ke file CSS |

## 💻 Source Code

### File: `CssStylingDemo.java`

```java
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
```

### File: `ecocycle.css`

```css
/* 1. Warna disimpan sebagai variabel agar mudah diganti.
      .root adalah style class milik layout paling luar. */
.root {
    -warna-utama: #2E7D32;
    -warna-aksen: #2E7D32;
    -warna-latar: #F1F6F1;
    -warna-kartu: #FFFFFF;
    -warna-teks: #1E2B1F;
    -warna-redup: #5B6B5C;
    -warna-garis: #C4D2C5;
    -warna-bahaya: #C62828;

    -fx-background-color: -warna-latar;
    -fx-font-size: 14px;
}

/* 2. Mode gelap hanya mengganti nilai variabel */
.root.gelap {
    -warna-aksen: #81C784;
    -warna-latar: #151D17;
    -warna-kartu: #223026;
    -warna-teks: #E8F1E8;
    -warna-redup: #A9BAAB;
    -warna-garis: #45574A;
    -warna-bahaya: #FF8A80;
}

/* 3. Style class bawaan: berlaku untuk semua Label */
.label {
    -fx-text-fill: -warna-teks;
}

/* 4. ID selector: berlaku untuk satu komponen, diawali tanda # */
#judul {
    -fx-font-size: 22px;
    -fx-font-weight: bold;
}

/* 5. Style class buatan sendiri, diawali tanda titik */
.header {
    -fx-background-color: -warna-utama;
    -fx-padding: 16 20;
}

/* Hanya Label dan CheckBox yang berada di dalam .header */
.header .label,
.header .check-box {
    -fx-text-fill: white;
}

.kartu {
    -fx-background-color: -warna-kartu;
    -fx-background-radius: 10;
    -fx-padding: 16;
    -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.15), 8, 0, 0, 2);
}

.kartu-judul {
    -fx-text-fill: -warna-redup;
}

.kartu-nilai {
    -fx-text-fill: -warna-aksen;
    -fx-font-size: 24px;
    -fx-font-weight: bold;
}

/* 6. Pseudo-class: tampilan pada keadaan tertentu */
.button {
    -fx-background-color: -warna-kartu;
    -fx-background-radius: 6;
    -fx-border-color: -warna-garis;
    -fx-border-radius: 6;
    -fx-text-fill: -warna-teks;
    -fx-padding: 8 16;
    -fx-cursor: hand;
}

.button:hover,
.button:focused {
    -fx-border-color: -warna-aksen;
}

.tombol-utama {
    -fx-background-color: -warna-utama;
    -fx-text-fill: white;
}

.tombol-utama:hover {
    -fx-background-color: derive(-warna-utama, -20%);
}

.text-field {
    -fx-background-color: -warna-kartu;
    -fx-background-radius: 6;
    -fx-border-color: -warna-garis;
    -fx-border-radius: 6;
    -fx-text-fill: -warna-teks;
    -fx-prompt-text-fill: -warna-redup;
    -fx-padding: 8 10;
}

.text-field:focused {
    -fx-border-color: -warna-aksen;
}

/* 7. Pseudo-class buatan sendiri, diaktifkan dari kode Java */
.text-field:salah {
    -fx-border-color: -warna-bahaya;
}

.pesan {
    -fx-text-fill: -warna-aksen;
}

.pesan:salah {
    -fx-text-fill: -warna-bahaya;
}
```

## 🔍 Penjelasan Source Code

### 1. Memasang CSS Melalui Tombol

```java
buttonCss.setOnAction(event -> {
    scene.getStylesheets().add(css);

    header.getChildren().remove(buttonCss);
    checkGelap.setDisable(false);
});
```

Tombol ini hanya dibuat untuk pembelajaran. Pada aplikasi biasa, CSS langsung dipasang setelah `Scene` dibuat.

### 2. Kartu dengan Style Class

```java
labelJudul.getStyleClass().add("kartu-judul");
labelNilai.getStyleClass().add("kartu-nilai");
```

Method `buatKartu()` dipanggil tiga kali. Karena ketiga kartu memiliki style class yang sama, tampilannya seragam dan cukup diatur satu kali di CSS.

### 3. Mode Gelap

```java
if (checkGelap.isSelected()) {
    root.getStyleClass().add("gelap");
} else {
    root.getStyleClass().remove("gelap");
}
```

Java hanya menambah atau menghapus style class `gelap`. Seluruh perubahan warna dikerjakan oleh bagian `.root.gelap` di CSS, yang mengganti nilai variabel warna.

### 4. Menandai Input yang Salah

```java
labelPesan.pseudoClassStateChanged(SALAH, salah);
fieldNama.pseudoClassStateChanged(SALAH, salah);
```

Jika `salah` bernilai `true`, aturan `:salah` di CSS aktif, sehingga garis input dan teks pesan menjadi merah. Jika `false`, tampilan kembali normal.

Dengan cara ini, kode Java hanya menentukan keadaan input, sedangkan warnanya ditentukan oleh CSS.

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run "-Dmain.class=_07_css_styling.CssStylingDemo"
```

Setelah aplikasi terbuka, klik **Terapkan CSS**, lalu coba **Mode Gelap** dan arahkan mouse ke setiap tombol.

## 📸 Hasil Program

### 1. Tanpa CSS

![Tampilan Tanpa CSS](01-TanpaCSS.png)

Aplikasi memakai tampilan bawaan JavaFX. Pilihan Mode Gelap nonaktif karena CSS belum diterapkan.

### 2. Dengan CSS

![Tampilan Dengan CSS](02-DenganCSS.png)

Setelah CSS diterapkan, header berwarna hijau dan ringkasan tampil sebagai kartu. Susunan komponennya tetap sama, yang berubah hanya tampilannya.

### 3. Input Salah

![Input Ditandai Salah](03-InputSalah.png)

Tombol **Simpan** diklik ketika nama masih kosong. Garis input dan pesan berubah menjadi merah melalui pseudo-class `:salah`. Tombol Simpan terlihat lebih gelap karena mouse berada di atasnya (`:hover`).

### 4. Mode Gelap

![Mode Gelap](04-ModeGelap.png)

Satu nasabah ditambahkan sehingga Total Nasabah menjadi 4, kemudian Mode Gelap diaktifkan. Semua warna menyesuaikan hanya dengan mengganti nilai variabel.

## 🧪 Latihan

1. Ubah `-warna-utama` menjadi warna biru, lalu perhatikan bagian mana saja yang ikut berubah.
2. Tambahkan aturan `.kartu:hover` agar bayangan kartu lebih tebal ketika disentuh mouse.
3. Buat style class `tombol-bahaya` berwarna merah, lalu pasang pada tombol Bersihkan.

## 📝 Kesimpulan

CSS memisahkan tampilan dari kode program. Java menentukan komponen dan perilakunya, sedangkan CSS menentukan warna, ukuran, dan bentuknya.

Dengan style class dan variabel, tampilan seluruh aplikasi dapat diubah dari satu file tanpa menyentuh kode Java.

Pada materi berikutnya, [08 — FXML](../_08_fxml/README.md), susunan komponen juga akan dipisahkan dari kode Java.

Materi sebelumnya: [06 — Dialog dan Alert](../_06_dialog_alert/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 07 — CSS Styling  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
