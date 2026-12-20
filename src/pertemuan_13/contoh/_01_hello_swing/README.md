# 01 — Hello Java Swing

## 📌 Deskripsi

**Hello Java Swing** merupakan contoh program pertama pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Program ini memperkenalkan penggunaan Java Swing untuk membuat aplikasi desktop sederhana dengan antarmuka grafis. Pada contoh ini, kita akan membuat sebuah jendela aplikasi menggunakan `JFrame` dan menampilkan teks menggunakan `JLabel`.

Contoh ini menjadi dasar sebelum mempelajari komponen GUI lainnya, seperti tombol, input teks, dialog, layout manager, dan event handling.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami pengertian dasar Java Swing.
2. Mengenal package `javax.swing`.
3. Membuat jendela aplikasi menggunakan `JFrame`.
4. Menampilkan teks menggunakan `JLabel`.
5. Mengatur judul dan ukuran jendela.
6. Mengatur posisi jendela aplikasi.
7. Memahami cara menampilkan aplikasi GUI.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Package | `javax.swing` |
| Komponen Utama | JFrame dan JLabel |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_01_hello_swing/
├── HelloSwing.java
├── image01.png
└── README.md
```

Keterangan:

- `HelloSwing.java` — Source code program Java Swing.
- `image01.png` — Screenshot hasil eksekusi program.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Java Swing

Java Swing merupakan bagian dari Java Foundation Classes (JFC) yang menyediakan berbagai komponen untuk membangun aplikasi desktop berbasis GUI.

Swing memungkinkan programmer membuat antarmuka aplikasi menggunakan komponen visual, seperti jendela, tombol, label, dan input teks.

Package yang digunakan:

```java
import javax.swing.*;
```

### 2. JFrame

`JFrame` merupakan komponen yang digunakan untuk membuat jendela utama aplikasi.

Contoh:

```java
JFrame frame = new JFrame();
```

Beberapa method penting:

| Method | Fungsi |
|---|---|
| `setTitle()` | Mengatur judul jendela |
| `setSize()` | Mengatur ukuran jendela |
| `setDefaultCloseOperation()` | Mengatur perilaku ketika jendela ditutup |
| `setLocationRelativeTo()` | Mengatur posisi jendela |
| `setVisible()` | Menampilkan jendela |

### 3. JLabel

`JLabel` digunakan untuk menampilkan teks atau gambar pada antarmuka aplikasi.

Contoh:

```java
JLabel label = new JLabel(
    "Hello, Java Swing!",
    SwingConstants.CENTER
);
```

Parameter `SwingConstants.CENTER` digunakan untuk menempatkan teks di tengah area label.

## 💻 Source Code

File: `HelloSwing.java`

```java
package pertemuan_13.contoh._01_hello_swing;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class HelloSwing {

    public static void main(String[] args) {

        // Membuat jendela aplikasi
        JFrame frame = new JFrame();

        // Mengatur judul jendela
        frame.setTitle("Belajar Java Swing");

        // Mengatur ukuran jendela
        frame.setSize(500, 300);

        // Mengatur operasi ketika tombol close ditekan
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat komponen label
        JLabel label = new JLabel(
            "Hello, Java Swing!",
            SwingConstants.CENTER
        );

        // Menambahkan label ke dalam frame
        frame.add(label);

        // Menempatkan jendela di tengah layar
        frame.setLocationRelativeTo(null);

        // Menampilkan jendela
        frame.setVisible(true);
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Import Library

```java
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
```

Program mengimpor tiga komponen yang diperlukan:

- `JFrame` untuk membuat jendela aplikasi.
- `JLabel` untuk menampilkan teks.
- `SwingConstants` untuk menentukan posisi teks.

### 2. Membuat JFrame

```java
JFrame frame = new JFrame();
```

Membuat objek `frame` yang digunakan sebagai jendela utama aplikasi.

### 3. Mengatur Judul dan Ukuran

```java
frame.setTitle("Belajar Java Swing");
frame.setSize(500, 300);
```

Judul jendela diatur menjadi `Belajar Java Swing`, sedangkan ukurannya adalah 500 piksel untuk lebar dan 300 piksel untuk tinggi.

### 4. Mengatur Operasi Penutupan

```java
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
```

Ketika pengguna menekan tombol close, aplikasi akan dihentikan.

### 5. Membuat JLabel

```java
JLabel label = new JLabel(
    "Hello, Java Swing!",
    SwingConstants.CENTER
);
```

Membuat label yang menampilkan teks `Hello, Java Swing!` dengan posisi teks rata tengah.

### 6. Menambahkan Komponen ke JFrame

```java
frame.add(label);
```

Memasukkan komponen label ke dalam jendela aplikasi.

### 7. Mengatur Posisi dan Menampilkan Jendela

```java
frame.setLocationRelativeTo(null);
frame.setVisible(true);
```

`setLocationRelativeTo(null)` menempatkan jendela di tengah layar, sedangkan `setVisible(true)` membuat jendela ditampilkan kepada pengguna.

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) telah terpasang pada perangkat.

Periksa versi Java:

```powershell
java -version
javac -version
```

Jalankan perintah berikut dari direktori utama repository **Belajar Java**.

### Kompilasi

```powershell
javac -d out src/pertemuan_13/contoh/_01_hello_swing/HelloSwing.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._01_hello_swing.HelloSwing
```

Jika berhasil, aplikasi akan menampilkan jendela Java Swing dengan judul `Belajar Java Swing` dan teks `Hello, Java Swing!`.

## 📸 Hasil Program

Berikut merupakan screenshot hasil eksekusi program Hello Java Swing.

![Hasil Eksekusi Hello Java Swing](image01.png)

**Keterangan:** Program berhasil membuat jendela aplikasi desktop sederhana menggunakan `JFrame` dan menampilkan teks menggunakan `JLabel`.

## 📝 Kesimpulan

Pada contoh pertama ini, kita telah mempelajari dasar penggunaan Java Swing untuk membangun antarmuka grafis sederhana.

Komponen `JFrame` digunakan sebagai jendela utama aplikasi, sedangkan `JLabel` digunakan untuk menampilkan teks.

Materi ini menjadi fondasi untuk memahami pengembangan GUI menggunakan Java sebelum melanjutkan ke penggunaan dialog, komponen interaktif, layout manager, dan event handling.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 01 — Hello Java Swing  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing