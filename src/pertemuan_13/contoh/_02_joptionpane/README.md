# 02 — JOptionPane

## 📌 Deskripsi

**JOptionPane** merupakan contoh program kedua pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Pada contoh ini, mahasiswa mempelajari penggunaan dialog interaktif dalam Java Swing menggunakan class `JOptionPane`.

JOptionPane memungkinkan program menampilkan informasi, meminta masukan, dan memperoleh konfirmasi dari pengguna melalui jendela dialog tanpa harus membuat form GUI secara manual.

Program ini menggunakan beberapa jenis dialog, yaitu dialog informasi, input nama, pesan salam, konfirmasi pengakhiran program, dan pesan selesai.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami fungsi `JOptionPane` dalam Java Swing.
2. Menggunakan `showMessageDialog()` untuk menampilkan pesan.
3. Menggunakan `showInputDialog()` untuk menerima input pengguna.
4. Menggunakan `showConfirmDialog()` untuk meminta konfirmasi.
5. Memahami nilai yang dikembalikan oleh masing-masing method.
6. Melakukan validasi input sederhana.
7. Menangani kondisi ketika pengguna membatalkan dialog.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Package | `javax.swing` |
| Komponen Utama | JOptionPane |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_02_joptionpane/
├── JOptionPaneDemo.java
├── 01_Informasi.png
├── 02_InputNama.png
├── 03_Salam.png
├── 04_AkhiriProgram.png
├── 06_Selesai.png
└── README.md
```

Keterangan:

- `JOptionPaneDemo.java` — Source code program demonstrasi JOptionPane.
- `01_Informasi.png` — Screenshot dialog informasi pembuka.
- `02_InputNama.png` — Screenshot dialog input nama pengguna.
- `03_Salam.png` — Screenshot pesan salam berdasarkan input pengguna.
- `04_AkhiriProgram.png` — Screenshot dialog konfirmasi pengakhiran program.
- `06_Selesai.png` — Screenshot pesan ketika program diakhiri.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. JOptionPane

`JOptionPane` merupakan class dari Java Swing yang menyediakan fasilitas untuk menampilkan dialog standar kepada pengguna.

Import library:

```java
import javax.swing.JOptionPane;
```

JOptionPane dapat digunakan untuk menampilkan pesan, meminta input, dan memperoleh keputusan pengguna melalui dialog.

### 2. showMessageDialog()

Method `showMessageDialog()` digunakan untuk menampilkan pesan kepada pengguna.

Contoh:

```java
JOptionPane.showMessageDialog(
    null,
    "Selamat datang di Java Swing!",
    "Informasi",
    JOptionPane.INFORMATION_MESSAGE
);
```

Beberapa tipe pesan yang tersedia:

| Konstanta | Kegunaan |
|---|---|
| `INFORMATION_MESSAGE` | Menampilkan informasi |
| `WARNING_MESSAGE` | Menampilkan peringatan |
| `ERROR_MESSAGE` | Menampilkan pesan kesalahan |
| `QUESTION_MESSAGE` | Menampilkan pertanyaan |
| `PLAIN_MESSAGE` | Menampilkan pesan tanpa ikon standar |

### 3. showInputDialog()

Method `showInputDialog()` digunakan untuk meminta input dari pengguna melalui dialog.

Contoh:

```java
String nama = JOptionPane.showInputDialog(
    null,
    "Masukkan nama Anda:",
    "Input Nama",
    JOptionPane.QUESTION_MESSAGE
);
```

Nilai yang dikembalikan berupa `String`. Jika pengguna membatalkan dialog atau menutupnya, nilai yang dikembalikan adalah `null`.

### 4. showConfirmDialog()

Method `showConfirmDialog()` digunakan untuk meminta konfirmasi dari pengguna.

Contoh:

```java
int pilihan = JOptionPane.showConfirmDialog(
    null,
    "Apakah Anda ingin mengakhiri program?",
    "Konfirmasi",
    JOptionPane.YES_NO_OPTION,
    JOptionPane.QUESTION_MESSAGE
);
```

Hasil pilihan pengguna dapat diperiksa menggunakan beberapa konstanta:

| Konstanta | Keterangan |
|---|---|
| `YES_OPTION` | Pengguna memilih Yes |
| `NO_OPTION` | Pengguna memilih No |
| `CANCEL_OPTION` | Pengguna memilih Cancel |
| `CLOSED_OPTION` | Dialog ditutup |

## 💻 Source Code

File: `JOptionPaneDemo.java`

```java
package pertemuan_13.contoh._02_joptionpane;

import javax.swing.JOptionPane;

public class JOptionPaneDemo {

    public static void main(String[] args) {

        // 1. Menampilkan dialog informasi
        JOptionPane.showMessageDialog(
            null,
            "Selamat datang di pembelajaran Java Swing!",
            "Informasi",
            JOptionPane.INFORMATION_MESSAGE
        );

        // 2. Meminta input nama pengguna
        String nama = JOptionPane.showInputDialog(
            null,
            "Masukkan nama Anda:",
            "Input Nama",
            JOptionPane.QUESTION_MESSAGE
        );

        // Memeriksa apakah pengguna membatalkan input
        if (nama == null) {
            JOptionPane.showMessageDialog(
                null,
                "Input dibatalkan oleh pengguna.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        // Memeriksa input kosong
        if (nama.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                null,
                "Nama tidak boleh kosong!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // 3. Menampilkan pesan berdasarkan nama pengguna
        JOptionPane.showMessageDialog(
            null,
            "Halo, " + nama + "!\nSelamat belajar Java Swing.",
            "Salam",
            JOptionPane.INFORMATION_MESSAGE
        );

        // 4. Meminta konfirmasi pengguna
        int pilihan = JOptionPane.showConfirmDialog(
            null,
            "Apakah Anda ingin mengakhiri program?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        // 5. Memeriksa pilihan pengguna
        if (pilihan == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                null,
                "Program berhasil diakhiri. Terima kasih!",
                "Selesai",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else if (pilihan == JOptionPane.NO_OPTION) {

            JOptionPane.showMessageDialog(
                null,
                "Anda memilih untuk tetap melanjutkan.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                null,
                "Dialog konfirmasi ditutup.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
```

## 🔍 Penjelasan Alur Program

Program dijalankan dengan beberapa tahapan interaksi:

1. Program menampilkan dialog informasi sebagai pembuka.
2. Pengguna diminta memasukkan nama melalui dialog input.
3. Program memeriksa apakah input dibatalkan atau kosong.
4. Jika input valid, program menampilkan pesan salam berdasarkan nama pengguna.
5. Program meminta konfirmasi apakah pengguna ingin mengakhiri program.
6. Program memproses pilihan pengguna dan menampilkan pesan sesuai hasil konfirmasi.

## 📸 Hasil Program

### 1. Dialog Informasi

![Dialog Informasi](01_Informasi.png)

Program menampilkan pesan pembuka menggunakan `showMessageDialog()` dengan tipe `INFORMATION_MESSAGE`.

### 2. Dialog Input Nama

![Dialog Input Nama](02_InputNama.png)

Pengguna diminta memasukkan nama melalui `showInputDialog()`. Data yang dimasukkan akan disimpan dalam variabel `nama`.

### 3. Dialog Salam

![Dialog Salam](03_Salam.png)

Setelah nama berhasil dimasukkan, program menampilkan pesan salam menggunakan nama yang diberikan oleh pengguna.

### 4. Dialog Konfirmasi Pengakhiran Program

![Dialog Konfirmasi Pengakhiran Program](04_AkhiriProgram.png)

Program meminta konfirmasi pengguna melalui `showConfirmDialog()` untuk menentukan apakah aplikasi akan diakhiri.

### 5. Dialog Selesai

![Dialog Selesai](06_Selesai.png)

Ketika pengguna memilih Yes, program menampilkan pesan bahwa aplikasi berhasil diakhiri.

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang pada perangkat.

Periksa versi Java:

```powershell
java -version
javac -version
```

Jalankan perintah berikut dari direktori utama repository **Belajar Java**.

### Kompilasi

```powershell
javac -d out src/pertemuan_13/contoh/_02_joptionpane/JOptionPaneDemo.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._02_joptionpane.JOptionPaneDemo
```

## 📝 Kesimpulan

Pada contoh kedua ini, mahasiswa telah mempelajari penggunaan `JOptionPane` sebagai fasilitas dialog interaktif dalam Java Swing.

Tiga method utama yang dipelajari adalah `showMessageDialog()`, `showInputDialog()`, dan `showConfirmDialog()`.

Melalui program ini, mahasiswa memahami bagaimana aplikasi Java dapat menampilkan informasi, menerima input pengguna, melakukan validasi sederhana, serta meminta konfirmasi melalui antarmuka dialog.

Materi ini menjadi dasar sebelum melanjutkan pembelajaran ke berbagai komponen GUI Swing lainnya.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 02 — JOptionPane  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing