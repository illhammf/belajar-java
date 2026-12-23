# 03 — Swing Components

## 📌 Deskripsi

**Swing Components** merupakan contoh program ketiga pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Pada contoh ini, mahasiswa mempelajari berbagai komponen visual yang tersedia dalam Java Swing untuk membangun antarmuka aplikasi desktop.

Program menggunakan simulasi form pendaftaran nasabah bank sampah untuk memperkenalkan penggunaan komponen seperti `JLabel`, `JTextField`, `JComboBox`, `JRadioButton`, `JCheckBox`, `JTextArea`, `JScrollPane`, dan `JButton`.

Melalui contoh ini, mahasiswa dapat memahami bagaimana komponen-komponen GUI dibuat, dikelompokkan, dan ditampilkan dalam sebuah jendela aplikasi.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Mengenal berbagai komponen dasar Java Swing.
2. Menggunakan `JLabel` untuk menampilkan teks.
3. Menggunakan `JTextField` untuk menerima input satu baris.
4. Menggunakan `JComboBox` untuk menyediakan pilihan dropdown.
5. Menggunakan `JRadioButton` dan `ButtonGroup` untuk pilihan tunggal.
6. Menggunakan `JCheckBox` untuk pilihan yang dapat dipilih secara bersamaan.
7. Menggunakan `JTextArea` untuk menerima teks beberapa baris.
8. Menggunakan `JScrollPane` untuk menyediakan fasilitas scroll.
9. Menggunakan `JButton` untuk membuat tombol interaksi.
10. Mengelompokkan komponen menggunakan `JPanel`.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Package | `javax.swing` |
| Layout Manager | GridLayout dan FlowLayout |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_03_swing_components/
├── ComponentDemo.java
├── 01_tampilanform.png
├── 02_dropdownjenissampah.png
├── 03_inputform.png
└── README.md
```

Keterangan:

- `ComponentDemo.java` — Source code demonstrasi komponen Swing.
- `01_tampilanform.png` — Screenshot tampilan keseluruhan form pendaftaran nasabah.
- `02_dropdownjenissampah.png` — Screenshot dropdown pilihan jenis sampah.
- `03_inputform.png` — Screenshot form yang telah diisi dengan data nasabah.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. JLabel

`JLabel` merupakan komponen yang digunakan untuk menampilkan teks atau gambar pada antarmuka aplikasi.

Contoh:

```java
JLabel labelNama = new JLabel("Nama Nasabah:");
```

### 2. JTextField

`JTextField` digunakan untuk menerima input teks dalam satu baris.

Contoh:

```java
JTextField fieldNama = new JTextField();
```

Komponen ini dapat digunakan untuk menerima informasi seperti nama nasabah.

### 3. JComboBox

`JComboBox` digunakan untuk menampilkan daftar pilihan dalam bentuk dropdown.

Contoh:

```java
String[] jenisSampah = {
    "Kertas",
    "Plastik",
    "Botol PET"
};

JComboBox<String> comboJenis =
    new JComboBox<>(jenisSampah);
```

Pengguna dapat memilih salah satu jenis sampah yang tersedia.

### 4. JRadioButton dan ButtonGroup

`JRadioButton` digunakan untuk menyediakan pilihan berbentuk radio button.

Contoh:

```java
JRadioButton radioBaru =
    new JRadioButton("Nasabah Baru");

JRadioButton radioLama =
    new JRadioButton("Nasabah Lama");

ButtonGroup groupStatus = new ButtonGroup();

groupStatus.add(radioBaru);
groupStatus.add(radioLama);
```

`ButtonGroup` memastikan bahwa hanya satu pilihan dalam kelompok tersebut yang dapat dipilih pada satu waktu.

### 5. JCheckBox

`JCheckBox` digunakan untuk menyediakan pilihan yang dapat dipilih atau tidak dipilih secara independen.

Contoh:

```java
JCheckBox checkJemput =
    new JCheckBox("Layanan Penjemputan");

JCheckBox checkNotifikasi =
    new JCheckBox("Notifikasi Setoran");
```

Berbeda dengan `JRadioButton` dalam satu `ButtonGroup`, beberapa checkbox dapat dipilih secara bersamaan.

### 6. JTextArea

`JTextArea` digunakan untuk menerima atau menampilkan teks yang terdiri dari beberapa baris.

Contoh:

```java
JTextArea areaAlamat = new JTextArea(4, 20);

areaAlamat.setLineWrap(true);
areaAlamat.setWrapStyleWord(true);
```

`setLineWrap(true)` mengaktifkan pemotongan baris otomatis, sedangkan `setWrapStyleWord(true)` mengatur pemotongan berdasarkan kata.

### 7. JScrollPane

`JScrollPane` digunakan untuk memberikan fasilitas scroll pada komponen yang memiliki konten lebih panjang daripada area tampilannya.

Contoh:

```java
JScrollPane scrollAlamat =
    new JScrollPane(areaAlamat);
```

Pada program ini, `JScrollPane` digunakan bersama `JTextArea` untuk menampilkan area alamat.

### 8. JButton

`JButton` merupakan komponen tombol yang dapat digunakan untuk menjalankan suatu tindakan ketika ditekan.

Contoh:

```java
JButton buttonSimpan =
    new JButton("Simpan Data");

JButton buttonReset =
    new JButton("Reset Form");
```

Pada contoh ini, tombol baru diperkenalkan sebagai komponen visual. Aksi ketika tombol ditekan akan dipelajari lebih lanjut pada materi Action Event.

### 9. JPanel

`JPanel` merupakan container yang digunakan untuk mengelompokkan beberapa komponen GUI.

Contoh:

```java
JPanel panel = new JPanel(
    new GridLayout(0, 1, 8, 8)
);
```

Komponen-komponen dapat dimasukkan ke dalam panel sebelum panel ditambahkan ke jendela utama.

## 💻 Source Code

File: `ComponentDemo.java`

```java
package pertemuan_13.contoh._03_swing_components;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ComponentDemo {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Demo Swing Components");

            frame.setSize(500, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));

            panel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
            );

            // JLabel dan JTextField
            JLabel labelNama = new JLabel("Nama Nasabah:");
            JTextField fieldNama = new JTextField();

            // JComboBox
            JLabel labelJenis = new JLabel("Jenis Sampah:");

            String[] jenisSampah = {
                "Kertas",
                "Plastik",
                "Botol PET"
            };

            JComboBox<String> comboJenis =
                new JComboBox<>(jenisSampah);

            // JRadioButton dan ButtonGroup
            JLabel labelStatus = new JLabel("Status Nasabah:");

            JRadioButton radioBaru =
                new JRadioButton("Nasabah Baru");

            JRadioButton radioLama =
                new JRadioButton("Nasabah Lama");

            ButtonGroup groupStatus = new ButtonGroup();

            groupStatus.add(radioBaru);
            groupStatus.add(radioLama);

            radioBaru.setSelected(true);

            JPanel panelRadio = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
            );

            panelRadio.add(radioBaru);
            panelRadio.add(radioLama);

            // JCheckBox
            JLabel labelLayanan = new JLabel("Layanan Tambahan:");

            JCheckBox checkJemput =
                new JCheckBox("Layanan Penjemputan");

            JCheckBox checkNotifikasi =
                new JCheckBox("Notifikasi Setoran");

            JPanel panelCheck = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
            );

            panelCheck.add(checkJemput);
            panelCheck.add(checkNotifikasi);

            // JTextArea dan JScrollPane
            JLabel labelAlamat = new JLabel("Alamat Nasabah:");

            JTextArea areaAlamat = new JTextArea(4, 20);
            areaAlamat.setLineWrap(true);
            areaAlamat.setWrapStyleWord(true);

            JScrollPane scrollAlamat =
                new JScrollPane(areaAlamat);

            // JButton
            JButton buttonSimpan =
                new JButton("Simpan Data");

            JButton buttonReset =
                new JButton("Reset Form");

            JPanel panelButton = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
            );

            panelButton.add(buttonSimpan);
            panelButton.add(buttonReset);

            // Menambahkan komponen ke panel utama
            panel.add(labelNama);
            panel.add(fieldNama);

            panel.add(labelJenis);
            panel.add(comboJenis);

            panel.add(labelStatus);
            panel.add(panelRadio);

            panel.add(labelLayanan);
            panel.add(panelCheck);

            panel.add(labelAlamat);
            panel.add(scrollAlamat);

            panel.add(panelButton);

            // Menambahkan panel ke jendela
            frame.add(panel);

            frame.setVisible(true);
        });
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Import Library

Program menggunakan library AWT untuk layout dan Swing untuk komponen GUI.

```java
import java.awt.FlowLayout;
import java.awt.GridLayout;
```

Sementara itu, package `javax.swing` menyediakan komponen seperti `JFrame`, `JPanel`, `JLabel`, `JButton`, dan komponen lainnya.

### 2. SwingUtilities.invokeLater()

```java
SwingUtilities.invokeLater(() -> {
    // Pembuatan GUI
});
```

Digunakan untuk menjalankan pembuatan antarmuka Swing pada Event Dispatch Thread (EDT), yaitu thread yang menangani sebagian besar interaksi dan pembaruan GUI Swing.

### 3. Membuat Jendela Utama

```java
JFrame frame = new JFrame("Demo Swing Components");

frame.setSize(500, 600);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLocationRelativeTo(null);
```

Membuat jendela utama dengan judul, ukuran, dan posisi yang telah ditentukan.

### 4. Membuat Panel Utama

```java
JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
```

Panel menggunakan `GridLayout` dengan satu kolom. Jumlah baris ditentukan secara otomatis berdasarkan jumlah komponen.

### 5. Membuat Komponen Form

Program membuat beberapa komponen untuk simulasi pendaftaran nasabah, mulai dari input nama, pilihan jenis sampah, status nasabah, layanan tambahan, hingga alamat.

Setiap komponen kemudian ditambahkan ke panel utama menggunakan method `add()`.

### 6. Mengelompokkan Komponen

Beberapa komponen seperti radio button, checkbox, dan tombol dikelompokkan menggunakan `JPanel` agar susunannya lebih teratur.

### 7. Menampilkan Jendela

```java
frame.add(panel);
frame.setVisible(true);
```

Panel dimasukkan ke dalam jendela utama, kemudian aplikasi ditampilkan kepada pengguna.

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Periksa versi Java:

```powershell
java -version
javac -version
```

Jalankan perintah berikut dari direktori utama repository **Belajar Java**.

### Kompilasi

```powershell
javac -d out src/pertemuan_13/contoh/_03_swing_components/ComponentDemo.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._03_swing_components.ComponentDemo
```

## 📸 Hasil Program

### 1. Tampilan Form Pendaftaran Nasabah

![Tampilan Form Pendaftaran Nasabah](01_tampilanform.png)

Screenshot menunjukkan keseluruhan form pendaftaran nasabah yang terdiri dari input nama, pilihan jenis sampah, status nasabah, layanan tambahan, alamat, serta tombol.

### 2. Dropdown Jenis Sampah

![Dropdown Jenis Sampah](02_dropdownjenissampah.png)

Screenshot memperlihatkan penggunaan `JComboBox` untuk menyediakan pilihan kategori sampah, yaitu Kertas, Plastik, dan Botol PET.

### 3. Form Input Nasabah

![Form Input Nasabah](03_inputform.png)

Screenshot menunjukkan contoh pengisian form menggunakan beberapa komponen Swing, seperti `JTextField`, `JComboBox`, `JRadioButton`, `JCheckBox`, dan `JTextArea`.

## 📝 Kesimpulan

Pada contoh ketiga ini, mahasiswa telah mempelajari berbagai komponen dasar Java Swing yang digunakan untuk membangun antarmuka aplikasi desktop.

Komponen seperti `JLabel`, `JTextField`, `JComboBox`, `JRadioButton`, `JCheckBox`, `JTextArea`, `JScrollPane`, dan `JButton` memiliki fungsi masing-masing dalam menerima input dan menyajikan informasi kepada pengguna.

Selain itu, penggunaan `JPanel` membantu mengelompokkan komponen, sedangkan `GridLayout` dan `FlowLayout` membantu mengatur susunan antarmuka.

Materi ini menjadi dasar sebelum mempelajari Layout Manager secara lebih mendalam dan bagaimana komponen GUI merespons tindakan pengguna melalui Event Handling.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 03 — Swing Components  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing