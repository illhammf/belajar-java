# 01 — Hello JavaFX

## 📌 Deskripsi

**Hello JavaFX** merupakan contoh program pertama pada materi Pertemuan 14 — JavaFX GUI.

Program ini menampilkan sebuah jendela berisi dua teks dan satu tombol. Ketika tombol **Klik Saya** ditekan, kedua teks tersebut berubah.

Melalui contoh ini, mahasiswa mengenal struktur dasar aplikasi JavaFX, yaitu `Application`, `Stage`, `Scene`, dan layout. Struktur ini akan selalu dipakai pada materi JavaFX berikutnya.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami struktur dasar aplikasi JavaFX.
2. Membuat class yang mewarisi `Application`.
3. Membedakan fungsi `Stage`, `Scene`, dan layout.
4. Menampilkan teks menggunakan `Label`.
5. Membuat tombol menggunakan `Button`.
6. Menjalankan aksi ketika tombol diklik menggunakan `setOnAction()`.
7. Menjalankan aplikasi JavaFX melalui Maven.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Komponen Utama | Stage, Scene, VBox, Label, dan Button |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

Jika JDK atau Maven belum terpasang, ikuti terlebih dahulu panduan [Persiapan dan Instalasi](../../../../00_instalasi/README.md).

## 📂 Struktur Folder

```text
_01_hello_javafx/
├── HelloJavaFX.java
├── HelloJavaFX.png
└── README.md
```

Keterangan:

- `HelloJavaFX.java` — Source code program Hello JavaFX.
- `HelloJavaFX.png` — Screenshot hasil program.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Struktur Aplikasi JavaFX

Aplikasi JavaFX tersusun secara bertingkat, seperti pertunjukan di atas panggung:

```text
Stage                     → jendela aplikasi (panggung)
└── Scene                 → isi jendela (adegan)
    └── VBox              → layout yang menyusun komponen
        ├── Label         → teks judul
        ├── Label         → teks deskripsi
        └── Button        → tombol
```

| Bagian | Fungsi |
|---|---|
| `Application` | Class induk untuk setiap aplikasi JavaFX |
| `Stage` | Jendela aplikasi, termasuk judul dan tombol close |
| `Scene` | Wadah seluruh tampilan di dalam jendela |
| Layout (`VBox`) | Mengatur susunan komponen |
| Control (`Label`, `Button`) | Komponen yang dilihat dan digunakan pengguna |

### 2. Application

Class utama JavaFX harus mewarisi `Application` dan mengisi method `start()`.

```java
public class HelloJavaFX extends Application {

    @Override
    public void start(Stage stage) {
        // Tampilan dibuat di sini
    }
}
```

Di sini konsep **inheritance** dan **method overriding** dari pertemuan sebelumnya langsung digunakan.

### 3. Label dan Button

`Label` menampilkan teks, sedangkan `Button` menampilkan tombol yang dapat diklik.

```java
Label titleLabel = new Label("Hello, JavaFX!");
Button button = new Button("Klik Saya");
```

### 4. VBox

`VBox` menyusun komponen dari atas ke bawah.

```java
VBox root = new VBox(15);
```

Angka `15` adalah jarak antarkomponen dalam piksel.

### 5. Perbandingan dengan Java Swing

Pada Pertemuan 13, jendela aplikasi dibuat menggunakan Java Swing. Berikut padanannya di JavaFX:

| Java Swing | JavaFX |
|---|---|
| `JFrame` | `Stage` |
| `JPanel` | `VBox`, `HBox`, dan layout lainnya |
| `JLabel` | `Label` |
| `JButton` | `Button` |
| `addActionListener()` | `setOnAction()` |
| `setVisible(true)` | `show()` |

## 💻 Source Code

File: `HelloJavaFX.java`

```java
package _01_hello_javafx;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Membuat komponen Label
        Label titleLabel = new Label("Hello, JavaFX!");

        Label descriptionLabel = new Label(
            "Selamat datang di pembelajaran JavaFX."
        );

        // 2. Membuat komponen Button
        Button button = new Button("Klik Saya");

        // 3. Menangani event ketika tombol diklik
        button.setOnAction(event -> {
            titleLabel.setText("Selamat Belajar JavaFX!");
            descriptionLabel.setText(
                "Kamu berhasil menjalankan aplikasi JavaFX."
            );
        });

        // 4. Membuat layout VBox
        VBox root = new VBox(15);

        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
            titleLabel,
            descriptionLabel,
            button
        );

        // 5. Membuat Scene
        Scene scene = new Scene(root, 500, 300);

        // 6. Mengatur Stage
        stage.setTitle("Belajar JavaFX - Hello JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Membuat Label

```java
Label titleLabel = new Label("Hello, JavaFX!");

Label descriptionLabel = new Label(
    "Selamat datang di pembelajaran JavaFX."
);
```

Membuat dua teks yang tampil saat aplikasi pertama kali dibuka.

### 2. Membuat Button dan Aksinya

```java
Button button = new Button("Klik Saya");

button.setOnAction(event -> {
    titleLabel.setText("Selamat Belajar JavaFX!");
    descriptionLabel.setText(
        "Kamu berhasil menjalankan aplikasi JavaFX."
    );
});
```

Kode di dalam `setOnAction()` tidak langsung dijalankan. Kode tersebut baru dijalankan ketika tombol diklik. Method `setText()` kemudian mengganti isi kedua label.

Tanda `->` merupakan **lambda expression**, yaitu cara singkat untuk menuliskan aksi yang akan dijalankan.

### 3. Menyusun Komponen dengan VBox

```java
VBox root = new VBox(15);

root.setAlignment(Pos.CENTER);
root.getChildren().addAll(
    titleLabel,
    descriptionLabel,
    button
);
```

`setAlignment(Pos.CENTER)` menempatkan komponen di tengah, sedangkan `getChildren().addAll()` memasukkan komponen ke dalam layout. Urutan penulisan menentukan urutan tampilnya.

### 4. Membuat Scene

```java
Scene scene = new Scene(root, 500, 300);
```

`Scene` menerima layout utama (`root`), lebar 500 piksel, dan tinggi 300 piksel.

### 5. Mengatur dan Menampilkan Stage

```java
stage.setTitle("Belajar JavaFX - Hello JavaFX");
stage.setScene(scene);
stage.show();
```

Mengatur judul jendela, memasang `Scene`, lalu menampilkan jendela. Tanpa `show()`, jendela tidak akan muncul.

### 6. Menjalankan Aplikasi

```java
public static void main(String[] args) {
    launch(args);
}
```

`launch()` memulai JavaFX, menyiapkan `Stage`, lalu memanggil method `start()` secara otomatis. Karena itu, `start()` tidak perlu dipanggil sendiri.

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run
```

Maven akan mengompilasi kode, lalu membuka aplikasi. Saat pertama kali dijalankan, Maven membutuhkan koneksi internet untuk mengunduh JavaFX.

**Catatan:**

- Peringatan `WARNING: A restricted method in java.lang.System has been called` dapat muncul di terminal. Program tetap berjalan normal.
- Jika VS Code menampilkan error `The import javafx cannot be resolved`, buka folder `src/pertemuan_14` secara langsung melalui **File → Open Folder** agar dikenali sebagai proyek Maven.

## 📸 Hasil Program

![Hasil Program Hello JavaFX](HelloJavaFX.png)

**Keterangan:** Screenshot diambil setelah tombol **Klik Saya** ditekan. Teks awal `Hello, JavaFX!` berubah menjadi `Selamat Belajar JavaFX!`, dan teks di bawahnya ikut berubah.

## 🧪 Latihan

1. Ubah teks pada `titleLabel` menjadi nama kamu.
2. Ubah ukuran jendela menjadi 600 × 400 piksel.
3. Tambahkan tombol **Reset** yang mengembalikan kedua teks ke isi awal.

## 📝 Kesimpulan

Setiap aplikasi JavaFX dimulai dari class yang mewarisi `Application`. Tampilan dibuat di dalam method `start()` dengan urutan: membuat komponen, menyusunnya ke dalam layout, memasukkan layout ke `Scene`, lalu menampilkannya melalui `Stage`.

Pola ini akan terus digunakan pada materi berikutnya, yaitu [02 — JavaFX Controls](../_02_javafx_controls/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 01 — Hello JavaFX  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
