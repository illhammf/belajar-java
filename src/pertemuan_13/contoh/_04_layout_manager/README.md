# 04 — Layout Manager

## 📌 Deskripsi

**Layout Manager** merupakan contoh program keempat pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Pada contoh ini, mahasiswa mempelajari bagaimana Java Swing mengatur posisi, ukuran, dan susunan komponen GUI menggunakan Layout Manager.

Program mendemonstrasikan tiga jenis Layout Manager, yaitu `FlowLayout`, `GridLayout`, dan `BorderLayout`.

Ketiga layout tersebut diterapkan dalam satu aplikasi untuk memperlihatkan perbedaan cara masing-masing Layout Manager menyusun komponen.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Layout Manager pada Java Swing.
2. Menggunakan `FlowLayout` untuk menyusun komponen secara berurutan.
3. Menggunakan `GridLayout` untuk menyusun komponen dalam baris dan kolom.
4. Menggunakan `BorderLayout` untuk membagi container menjadi lima wilayah.
5. Memahami penggunaan `JPanel` sebagai container komponen.
6. Menggabungkan beberapa Layout Manager dalam satu aplikasi.
7. Memahami bagaimana komponen menyesuaikan ukuran ketika jendela aplikasi berubah.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Package | `javax.swing` dan `java.awt` |
| Layout Manager | FlowLayout, GridLayout, BorderLayout |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_04_layout_manager/
├── LayoutManagerDemo.java
├── 01_LayoutManager.png
└── README.md
```

Keterangan:

- `LayoutManagerDemo.java` — Source code demonstrasi Layout Manager.
- `01_LayoutManager.png` — Screenshot hasil tampilan aplikasi yang memperlihatkan penggunaan tiga Layout Manager.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Pengertian Layout Manager

Layout Manager merupakan mekanisme pada Java AWT dan Swing yang bertugas mengatur tata letak komponen di dalam sebuah container.

Dengan Layout Manager, pengembang tidak perlu menentukan posisi setiap komponen secara manual menggunakan koordinat.

Java menyediakan beberapa Layout Manager dengan karakteristik yang berbeda.

### 2. FlowLayout

`FlowLayout` menyusun komponen secara berurutan dari kiri ke kanan.

Jika ruang horizontal tidak mencukupi, komponen berikutnya akan berpindah ke baris selanjutnya.

Contoh:

```java
JPanel panelFlow = new JPanel(
    new FlowLayout(FlowLayout.CENTER, 10, 10)
);
```

Keterangan:

- `FlowLayout.CENTER` — Menempatkan komponen di tengah.
- `10` — Jarak horizontal antarkomponen.
- `10` — Jarak vertikal antarkomponen.

FlowLayout cocok digunakan untuk menyusun tombol atau komponen sederhana dalam satu baris.

### 3. GridLayout

`GridLayout` menyusun komponen dalam bentuk baris dan kolom.

Setiap sel memiliki ukuran yang sama sehingga komponen akan menyesuaikan ruang yang tersedia.

Contoh:

```java
JPanel panelGrid = new JPanel(
    new GridLayout(2, 3, 10, 10)
);
```

Keterangan:

- `2` — Jumlah baris.
- `3` — Jumlah kolom.
- `10` — Jarak horizontal.
- `10` — Jarak vertikal.

Pada program ini, GridLayout digunakan untuk menampilkan enam tombol kategori sampah dalam dua baris dan tiga kolom.

### 4. BorderLayout

`BorderLayout` membagi container menjadi lima wilayah utama.

| Wilayah | Posisi |
|---|---|
| `NORTH` | Bagian atas |
| `SOUTH` | Bagian bawah |
| `WEST` | Bagian kiri |
| `EAST` | Bagian kanan |
| `CENTER` | Bagian tengah |

Contoh:

```java
JPanel panelBorder = new JPanel(
    new BorderLayout(5, 5)
);

panelBorder.add(north, BorderLayout.NORTH);
panelBorder.add(south, BorderLayout.SOUTH);
panelBorder.add(west, BorderLayout.WEST);
panelBorder.add(east, BorderLayout.EAST);
panelBorder.add(center, BorderLayout.CENTER);
```

BorderLayout cocok digunakan untuk menyusun antarmuka aplikasi yang memiliki header, footer, sidebar, dan area konten utama.

### 5. Menggabungkan Layout Manager

Salah satu hal penting dalam Java Swing adalah kemampuan menggunakan Layout Manager yang berbeda pada setiap container.

Pada program ini:

| Container | Layout Manager |
|---|---|
| JFrame utama | BorderLayout |
| Panel konten | GridLayout |
| Panel Flow | FlowLayout |
| Panel Grid | GridLayout |
| Panel Border | BorderLayout |

Dengan menggabungkan beberapa Layout Manager, pengembang dapat membangun antarmuka aplikasi yang lebih fleksibel dan terstruktur.

## 💻 Source Code

File: `LayoutManagerDemo.java`

```java
package pertemuan_13.contoh._04_layout_manager;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class LayoutManagerDemo {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Membuat jendela utama
            JFrame frame = new JFrame("Demo Layout Manager");

            frame.setSize(700, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // Container utama menggunakan BorderLayout
            frame.setLayout(new BorderLayout(10, 10));

            // 1. FLOW LAYOUT
            JPanel panelFlow = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
            );

            panelFlow.setBorder(
                BorderFactory.createTitledBorder("1. FlowLayout")
            );

            panelFlow.add(new JButton("Tambah"));
            panelFlow.add(new JButton("Edit"));
            panelFlow.add(new JButton("Hapus"));
            panelFlow.add(new JButton("Cari"));

            // 2. GRID LAYOUT
            JPanel panelGrid = new JPanel(
                new GridLayout(2, 3, 10, 10)
            );

            panelGrid.setBorder(
                BorderFactory.createTitledBorder("2. GridLayout")
            );

            panelGrid.add(new JButton("Kertas"));
            panelGrid.add(new JButton("Plastik"));
            panelGrid.add(new JButton("Botol PET"));
            panelGrid.add(new JButton("Logam"));
            panelGrid.add(new JButton("Kaca"));
            panelGrid.add(new JButton("Lainnya"));

            // 3. BORDER LAYOUT
            JPanel panelBorder = new JPanel(
                new BorderLayout(5, 5)
            );

            panelBorder.setBorder(
                BorderFactory.createTitledBorder("3. BorderLayout")
            );

            JLabel north = new JLabel(
                "NORTH - Header Aplikasi",
                SwingConstants.CENTER
            );

            JLabel south = new JLabel(
                "SOUTH - Footer Aplikasi",
                SwingConstants.CENTER
            );

            JButton west = new JButton("WEST");
            JButton east = new JButton("EAST");

            JLabel center = new JLabel(
                "CENTER - Konten Utama",
                SwingConstants.CENTER
            );

            panelBorder.add(north, BorderLayout.NORTH);
            panelBorder.add(south, BorderLayout.SOUTH);
            panelBorder.add(west, BorderLayout.WEST);
            panelBorder.add(east, BorderLayout.EAST);
            panelBorder.add(center, BorderLayout.CENTER);

            // Menyusun seluruh panel
            JLabel title = new JLabel(
                "DEMONSTRASI JAVA SWING LAYOUT MANAGER",
                SwingConstants.CENTER
            );

            title.setBorder(
                BorderFactory.createEmptyBorder(12, 5, 12, 5)
            );

            JPanel content = new JPanel(
                new GridLayout(3, 1, 10, 10)
            );

            content.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 15, 15)
            );

            content.add(panelFlow);
            content.add(panelGrid);
            content.add(panelBorder);

            frame.add(title, BorderLayout.NORTH);
            frame.add(content, BorderLayout.CENTER);

            // Menampilkan jendela
            frame.setVisible(true);
        });
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Import Library

```java
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
```

Ketiga class tersebut merupakan Layout Manager yang digunakan untuk mengatur susunan komponen.

Sementara itu, package `javax.swing` menyediakan komponen GUI seperti `JFrame`, `JPanel`, `JButton`, dan `JLabel`.

### 2. Membuat JFrame

```java
JFrame frame = new JFrame("Demo Layout Manager");

frame.setSize(700, 550);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLocationRelativeTo(null);
```

Membuat jendela utama aplikasi dengan ukuran 700 × 550 piksel dan posisi di tengah layar.

### 3. Membuat Panel FlowLayout

```java
JPanel panelFlow = new JPanel(
    new FlowLayout(FlowLayout.CENTER, 10, 10)
);
```

Panel ini digunakan untuk memperlihatkan bagaimana komponen disusun secara berurutan dan berada di tengah.

### 4. Membuat Panel GridLayout

```java
JPanel panelGrid = new JPanel(
    new GridLayout(2, 3, 10, 10)
);
```

Panel ini menyusun enam tombol kategori sampah ke dalam dua baris dan tiga kolom.

### 5. Membuat Panel BorderLayout

```java
JPanel panelBorder = new JPanel(
    new BorderLayout(5, 5)
);
```

Panel ini memperlihatkan pembagian area menjadi NORTH, SOUTH, EAST, WEST, dan CENTER.

### 6. Membuat Panel Konten

```java
JPanel content = new JPanel(
    new GridLayout(3, 1, 10, 10)
);
```

Panel konten digunakan untuk menggabungkan tiga panel demonstrasi ke dalam satu kolom.

### 7. Menampilkan Jendela

```java
frame.add(title, BorderLayout.NORTH);
frame.add(content, BorderLayout.CENTER);

frame.setVisible(true);
```

Judul aplikasi ditempatkan di bagian atas, sedangkan seluruh panel demonstrasi ditempatkan di bagian tengah.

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
javac -d out src/pertemuan_13/contoh/_04_layout_manager/LayoutManagerDemo.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._04_layout_manager.LayoutManagerDemo
```

## 📸 Hasil Program

### 1. Demonstrasi Layout Manager

![Hasil Program Layout Manager](01_LayoutManager.png)

Screenshot memperlihatkan hasil implementasi tiga Layout Manager dalam satu aplikasi Java Swing.

Bagian pertama memperlihatkan FlowLayout yang menyusun tombol secara horizontal.

Bagian kedua memperlihatkan GridLayout yang menyusun tombol kategori sampah dalam bentuk baris dan kolom.

Bagian ketiga memperlihatkan BorderLayout yang membagi area menjadi lima wilayah, yaitu NORTH, SOUTH, EAST, WEST, dan CENTER.

## 📝 Kesimpulan

Pada contoh keempat ini, mahasiswa telah mempelajari konsep Layout Manager dalam Java Swing.

`FlowLayout`, `GridLayout`, dan `BorderLayout` memiliki karakteristik yang berbeda dalam mengatur posisi serta ukuran komponen GUI.

Penggunaan beberapa Layout Manager dalam satu aplikasi memungkinkan pengembang menyusun antarmuka yang lebih terstruktur, fleksibel, dan mudah dikembangkan.

Materi ini menjadi dasar untuk membangun aplikasi desktop Java dengan tampilan yang lebih kompleks.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 04 — Layout Manager  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing