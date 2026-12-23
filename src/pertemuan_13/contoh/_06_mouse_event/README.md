# 06 — Mouse Event

## 📌 Deskripsi

**Mouse Event** merupakan contoh program keenam pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Pada contoh ini, mahasiswa mempelajari bagaimana aplikasi Java Swing merespons berbagai interaksi yang dilakukan pengguna menggunakan mouse.

Program menggunakan sebuah panel interaktif untuk mendemonstrasikan penggunaan `MouseListener` dan `MouseMotionListener`.

Melalui program ini, pengguna dapat melakukan klik, menekan dan melepaskan tombol mouse, menggerakkan pointer, serta melakukan drag. Setiap interaksi akan menghasilkan respons berupa perubahan status, koordinat pointer, dan warna panel.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Mouse Event pada Java Swing.
2. Mengenal interface `MouseListener`.
3. Mengenal interface `MouseMotionListener`.
4. Memahami fungsi method `mouseClicked()`, `mousePressed()`, `mouseReleased()`, `mouseEntered()`, dan `mouseExited()`.
5. Memahami fungsi method `mouseMoved()` dan `mouseDragged()`.
6. Mendaftarkan listener menggunakan `addMouseListener()` dan `addMouseMotionListener()`.
7. Mengambil koordinat pointer menggunakan `getX()` dan `getY()`.
8. Menangani interaksi mouse melalui method yang sesuai.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Event Package | `java.awt.event` |
| Event Listener | MouseListener dan MouseMotionListener |
| Layout Manager | BorderLayout |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_06_mouse_event/
├── MouseEventDemo.java
├── 01_mouseditekan.png
└── README.md
```

Keterangan:

- `MouseEventDemo.java` — Source code demonstrasi Mouse Event.
- `01_mouseditekan.png` — Screenshot hasil interaksi mouse pada aplikasi.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Pengertian Mouse Event

Mouse Event merupakan kejadian yang muncul ketika pengguna melakukan interaksi menggunakan mouse pada komponen GUI.

Contoh interaksi mouse:

- Mengklik komponen.
- Menekan tombol mouse.
- Melepaskan tombol mouse.
- Menggerakkan pointer.
- Memasuki atau meninggalkan area komponen.
- Menggerakkan mouse sambil menahan tombol.

Java menyediakan beberapa interface untuk menangani interaksi tersebut.

### 2. MouseListener

`MouseListener` merupakan interface yang digunakan untuk menangani lima jenis interaksi mouse.

| Method | Fungsi |
|---|---|
| `mouseClicked()` | Dipanggil ketika mouse diklik. |
| `mousePressed()` | Dipanggil ketika tombol mouse ditekan. |
| `mouseReleased()` | Dipanggil ketika tombol mouse dilepaskan. |
| `mouseEntered()` | Dipanggil ketika pointer memasuki area komponen. |
| `mouseExited()` | Dipanggil ketika pointer meninggalkan area komponen. |

Contoh:

```java
@Override
public void mouseClicked(MouseEvent event) {
    labelStatus.setText("Status: Mouse berhasil diklik!");
}
```

### 3. MouseMotionListener

`MouseMotionListener` merupakan interface yang digunakan untuk menangani pergerakan mouse.

Interface ini memiliki dua method utama:

| Method | Fungsi |
|---|---|
| `mouseMoved()` | Dipanggil ketika pointer bergerak. |
| `mouseDragged()` | Dipanggil ketika mouse digerakkan sambil menekan tombol. |

Contoh:

```java
@Override
public void mouseMoved(MouseEvent event) {

    labelKoordinat.setText(
        "Koordinat: X = " + event.getX()
        + ", Y = " + event.getY()
    );
}
```

### 4. MouseEvent

`MouseEvent` merupakan objek yang menyediakan informasi mengenai interaksi mouse.

Beberapa informasi yang dapat diperoleh antara lain:

- `getX()` — Koordinat horizontal pointer.
- `getY()` — Koordinat vertikal pointer.
- `getButton()` — Tombol mouse yang menghasilkan event.
- `getClickCount()` — Jumlah klik yang terdeteksi.

Pada program ini, `getX()` dan `getY()` digunakan untuk menampilkan posisi pointer pada panel.

### 5. Mendaftarkan MouseListener

Untuk mengaktifkan pendeteksian interaksi mouse pada komponen, gunakan method `addMouseListener()`.

Contoh:

```java
panelArea.addMouseListener(this);
```

Keyword `this` menunjukkan bahwa objek `MouseEventDemo` bertugas menerima event dari panel.

### 6. Mendaftarkan MouseMotionListener

Untuk mendeteksi pergerakan pointer dan aktivitas drag, gunakan `addMouseMotionListener()`.

Contoh:

```java
panelArea.addMouseMotionListener(this);
```

Dengan demikian, panel dapat mendeteksi pergerakan mouse sekaligus interaksi klik.

## 💻 Source Code

File: `MouseEventDemo.java`

```java
package pertemuan_13.contoh._06_mouse_event;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class MouseEventDemo implements MouseListener, MouseMotionListener {

    private JFrame frame;
    private JPanel panelArea;
    private JLabel labelStatus;
    private JLabel labelKoordinat;

    public MouseEventDemo() {

        // Membuat jendela utama
        frame = new JFrame("Demo Mouse Event");

        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Membuat judul
        JLabel labelJudul = new JLabel(
            "DEMONSTRASI MOUSE EVENT",
            SwingConstants.CENTER
        );

        labelJudul.setFont(new Font("Arial", Font.BOLD, 18));
        labelJudul.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 10, 10)
        );

        // Membuat area interaksi mouse
        panelArea = new JPanel(new BorderLayout());

        panelArea.setBackground(new Color(220, 240, 220));

        panelArea.setBorder(
            BorderFactory.createLineBorder(Color.GREEN, 2)
        );

        JLabel labelPetunjuk = new JLabel(
            "Gerakkan dan klik mouse pada area ini!",
            SwingConstants.CENTER
        );

        labelPetunjuk.setFont(new Font("Arial", Font.BOLD, 16));

        panelArea.add(labelPetunjuk, BorderLayout.CENTER);

        // Membuat label status
        labelStatus = new JLabel(
            "Status: Menunggu interaksi mouse...",
            SwingConstants.CENTER
        );

        labelKoordinat = new JLabel(
            "Koordinat: -",
            SwingConstants.CENTER
        );

        // Mendaftarkan MouseListener
        panelArea.addMouseListener(this);

        // Mendaftarkan MouseMotionListener
        panelArea.addMouseMotionListener(this);

        // Menyusun komponen
        frame.add(labelJudul, BorderLayout.NORTH);
        frame.add(panelArea, BorderLayout.CENTER);

        JPanel panelInformasi = new JPanel(
            new BorderLayout(5, 5)
        );

        panelInformasi.add(labelStatus, BorderLayout.CENTER);
        panelInformasi.add(labelKoordinat, BorderLayout.SOUTH);

        panelInformasi.setBorder(
            BorderFactory.createEmptyBorder(5, 10, 15, 10)
        );

        frame.add(panelInformasi, BorderLayout.SOUTH);

        // Menampilkan jendela
        frame.setVisible(true);
    }

    // Ketika mouse diklik
    @Override
    public void mouseClicked(MouseEvent event) {

        labelStatus.setText(
            "Status: Mouse berhasil diklik!"
        );

        panelArea.setBackground(new Color(255, 230, 180));
    }

    // Ketika tombol mouse ditekan
    @Override
    public void mousePressed(MouseEvent event) {

        labelStatus.setText(
            "Status: Tombol mouse sedang ditekan."
        );
    }

    // Ketika tombol mouse dilepaskan
    @Override
    public void mouseReleased(MouseEvent event) {

        labelStatus.setText(
            "Status: Tombol mouse dilepaskan."
        );
    }

    // Ketika pointer memasuki area panel
    @Override
    public void mouseEntered(MouseEvent event) {

        labelStatus.setText(
            "Status: Pointer memasuki area panel."
        );

        panelArea.setBackground(new Color(180, 230, 255));
    }

    // Ketika pointer meninggalkan area panel
    @Override
    public void mouseExited(MouseEvent event) {

        labelStatus.setText(
            "Status: Pointer meninggalkan area panel."
        );

        panelArea.setBackground(new Color(220, 240, 220));
        labelKoordinat.setText("Koordinat: -");
    }

    // Ketika pointer mouse bergerak
    @Override
    public void mouseMoved(MouseEvent event) {

        labelStatus.setText(
            "Status: Pointer mouse sedang bergerak."
        );

        labelKoordinat.setText(
            "Koordinat: X = " + event.getX()
            + ", Y = " + event.getY()
        );
    }

    // Ketika mouse digerakkan sambil menekan tombol
    @Override
    public void mouseDragged(MouseEvent event) {

        labelStatus.setText(
            "Status: Mouse sedang di-drag."
        );

        labelKoordinat.setText(
            "Koordinat: X = " + event.getX()
            + ", Y = " + event.getY()
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MouseEventDemo();
        });
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Implementasi Interface

```java
public class MouseEventDemo implements MouseListener, MouseMotionListener {
```

Class `MouseEventDemo` mengimplementasikan dua interface sekaligus, yaitu `MouseListener` dan `MouseMotionListener`.

Karena itu, seluruh method yang diwajibkan oleh kedua interface harus diimplementasikan.

### 2. Membuat Area Interaksi

```java
panelArea = new JPanel(new BorderLayout());

panelArea.setBackground(new Color(220, 240, 220));
```

`JPanel` digunakan sebagai area interaksi mouse. Warna awal panel dibuat hijau muda agar perubahan warna lebih mudah diamati.

### 3. Mendaftarkan Listener

```java
panelArea.addMouseListener(this);
panelArea.addMouseMotionListener(this);
```

Kedua listener didaftarkan pada panel agar seluruh interaksi mouse dapat ditangani oleh objek `MouseEventDemo`.

### 4. Menangani Mouse Click

```java
@Override
public void mouseClicked(MouseEvent event) {

    labelStatus.setText(
        "Status: Mouse berhasil diklik!"
    );

    panelArea.setBackground(new Color(255, 230, 180));
}
```

Ketika pengguna mengklik panel, program mengubah informasi status dan warna latar belakang panel.

### 5. Menangani Mouse Press dan Release

`mousePressed()` dijalankan ketika tombol mouse ditekan, sedangkan `mouseReleased()` dijalankan ketika tombol mouse dilepaskan.

Keduanya membantu membedakan proses menekan dan melepaskan tombol mouse.

### 6. Menangani Mouse Enter dan Exit

`mouseEntered()` dijalankan ketika pointer memasuki area panel.

`mouseExited()` dijalankan ketika pointer meninggalkan area panel.

Pada program ini, kedua method juga digunakan untuk mengubah warna panel.

### 7. Menangani Mouse Motion

```java
@Override
public void mouseMoved(MouseEvent event) {
    // Menampilkan koordinat pointer
}
```

Method `mouseMoved()` menampilkan koordinat pointer ketika mouse bergerak.

Sementara itu, `mouseDragged()` menangani pergerakan mouse ketika tombol mouse sedang ditekan.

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
javac -d out src/pertemuan_13/contoh/_06_mouse_event/MouseEventDemo.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._06_mouse_event.MouseEventDemo
```

## 📸 Hasil Program

### 1. Interaksi Mouse pada Panel

![Mouse Event - Tombol Mouse Ditekan](01_mouseditekan.png)

Screenshot memperlihatkan demonstrasi interaksi mouse pada area panel aplikasi.

Program menyediakan respons terhadap berbagai aktivitas mouse melalui perubahan status, koordinat, dan warna panel.

## 🧪 Eksperimen Mandiri

Setelah menjalankan program, lakukan beberapa percobaan berikut:

1. Arahkan pointer ke area panel.
2. Gerakkan pointer dan perhatikan perubahan koordinat.
3. Klik panel dan perhatikan perubahan warna.
4. Tekan dan tahan tombol mouse, kemudian lepaskan.
5. Gerakkan pointer keluar dari area panel.
6. Coba lakukan drag pada panel.

## 📝 Kesimpulan

Pada contoh keenam ini, mahasiswa telah mempelajari penggunaan Mouse Event pada Java Swing melalui interface `MouseListener` dan `MouseMotionListener`.

Kedua interface tersebut memungkinkan aplikasi mendeteksi berbagai interaksi mouse, mulai dari klik, tekan, lepas, masuk, keluar, hingga pergerakan dan drag.

Dengan memahami Mouse Event, mahasiswa dapat mengembangkan aplikasi desktop yang lebih interaktif dan responsif terhadap tindakan pengguna.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 06 — Mouse Event  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing