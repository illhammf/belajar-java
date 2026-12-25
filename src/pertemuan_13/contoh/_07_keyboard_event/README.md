# 07 — Keyboard Event

## 📌 Deskripsi

**Keyboard Event** merupakan contoh program ketujuh pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Pada contoh ini, mahasiswa mempelajari bagaimana aplikasi Java Swing mendeteksi dan merespons aktivitas yang dilakukan pengguna melalui keyboard.

Program mendemonstrasikan penggunaan `KeyEvent` dan `KeyAdapter` untuk menangani aktivitas keyboard. Pengguna dapat menggerakkan karakter berbentuk lingkaran menggunakan tombol panah, melihat perubahan koordinat, serta menggunakan tombol tertentu untuk menjalankan perintah.

Program ini juga memperkenalkan penggunaan `paintComponent()` untuk menggambar objek dan `repaint()` untuk memperbarui tampilan ketika objek berpindah posisi.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Keyboard Event pada Java Swing.
2. Mengenal class `KeyEvent`.
3. Memahami fungsi interface `KeyListener`.
4. Memahami penggunaan class `KeyAdapter`.
5. Mengenal method `keyPressed()`, `keyReleased()`, dan `keyTyped()`.
6. Mengambil kode tombol menggunakan `getKeyCode()`.
7. Mengambil karakter menggunakan `getKeyChar()`.
8. Menggunakan konstanta `KeyEvent.VK_UP`, `VK_DOWN`, `VK_LEFT`, dan `VK_RIGHT`.
9. Menggerakkan objek berdasarkan input keyboard.
10. Memahami penggunaan `paintComponent()` dan `repaint()`.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Event Package | `java.awt.event` |
| Event Listener | KeyAdapter |
| Layout Manager | BorderLayout |
| Graphics | Java AWT Graphics |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_07_keyboard_event/
├── KeyboardEventDemo.java
├── 01_DemoKeyboard.png
└── README.md
```

Keterangan:

- `KeyboardEventDemo.java` — Source code demonstrasi Keyboard Event.
- `01_DemoKeyboard.png` — Screenshot hasil eksekusi program Keyboard Event.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Pengertian Keyboard Event

Keyboard Event merupakan kejadian yang muncul ketika pengguna melakukan aktivitas menggunakan keyboard pada komponen GUI.

Contoh aktivitas keyboard:

- Menekan tombol keyboard.
- Melepaskan tombol keyboard.
- Mengetik karakter.
- Menggunakan tombol panah untuk menggerakkan objek.
- Menggunakan tombol tertentu untuk menjalankan perintah.

Java menyediakan `KeyEvent` untuk merepresentasikan aktivitas tersebut.

### 2. KeyEvent

`KeyEvent` merupakan class yang menyediakan informasi mengenai tombol keyboard yang digunakan.

Beberapa method penting:

| Method | Fungsi |
|---|---|
| `getKeyChar()` | Mengambil karakter tombol yang diketik. |
| `getKeyCode()` | Mengambil kode tombol keyboard. |
| `getKeyText()` | Mengambil nama tombol dalam bentuk teks. |

Contoh:

```java
int kodeTombol = event.getKeyCode();
char karakter = event.getKeyChar();
```

### 3. KeyListener

`KeyListener` merupakan interface yang digunakan untuk menangani tiga jenis aktivitas keyboard.

| Method | Fungsi |
|---|---|
| `keyPressed()` | Dipanggil ketika tombol keyboard ditekan. |
| `keyReleased()` | Dipanggil ketika tombol keyboard dilepaskan. |
| `keyTyped()` | Dipanggil ketika karakter diketik. |

Bentuk interface:

```java
public interface KeyListener {
    void keyPressed(KeyEvent event);
    void keyReleased(KeyEvent event);
    void keyTyped(KeyEvent event);
}
```

Jika menggunakan `KeyListener` secara langsung, class harus mengimplementasikan ketiga method tersebut.

### 4. KeyAdapter

`KeyAdapter` merupakan class adapter yang menyediakan implementasi kosong untuk method-method pada `KeyListener`.

Dengan menggunakan `KeyAdapter`, programmer hanya perlu meng-override method yang dibutuhkan.

Contoh:

```java
panel.addKeyListener(new KeyAdapter() {

    @Override
    public void keyPressed(KeyEvent event) {
        System.out.println("Tombol ditekan");
    }
});
```

Pendekatan ini membuat kode lebih ringkas dibandingkan mengimplementasikan seluruh method `KeyListener`.

### 5. Konstanta KeyEvent

Java menyediakan berbagai konstanta untuk mengidentifikasi tombol keyboard.

| Konstanta | Fungsi |
|---|---|
| `KeyEvent.VK_UP` | Tombol panah atas |
| `KeyEvent.VK_DOWN` | Tombol panah bawah |
| `KeyEvent.VK_LEFT` | Tombol panah kiri |
| `KeyEvent.VK_RIGHT` | Tombol panah kanan |
| `KeyEvent.VK_Q` | Tombol Q |

Contoh:

```java
if (event.getKeyCode() == KeyEvent.VK_RIGHT) {
    x += 10;
}
```

Kode tersebut digunakan untuk menggerakkan objek ke arah kanan.

### 6. paintComponent()

`paintComponent()` merupakan method yang digunakan untuk menggambar atau memperbarui tampilan visual pada komponen Swing.

Contoh:

```java
@Override
protected void paintComponent(Graphics g) {

    super.paintComponent(g);

    g.setColor(Color.GREEN);
    g.fillOval(x, y, ukuran, ukuran);
}
```

Pada program ini, method tersebut digunakan untuk menggambar karakter berbentuk lingkaran.

### 7. repaint()

`repaint()` digunakan untuk meminta Swing menggambar ulang komponen.

Contoh:

```java
repaint();
```

Method ini dipanggil setelah koordinat karakter berubah agar posisi terbaru dapat ditampilkan.

### 8. Fokus Keyboard

Komponen yang menerima Keyboard Event harus memiliki fokus keyboard.

Pada program ini digunakan:

```java
setFocusable(true);
requestFocusInWindow();
```

`setFocusable(true)` memungkinkan panel menerima fokus, sedangkan `requestFocusInWindow()` meminta fokus keyboard diberikan kepada panel.

## 💻 Source Code

File: `KeyboardEventDemo.java`

```java
package pertemuan_13.contoh._07_keyboard_event;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class KeyboardEventDemo {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Membuat jendela utama
            JFrame frame = new JFrame("Demo Keyboard Event");

            frame.setSize(600, 450);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout(10, 10));

            // Membuat judul
            JLabel labelJudul = new JLabel(
                "DEMONSTRASI KEYBOARD EVENT",
                SwingConstants.CENTER
            );

            labelJudul.setFont(
                new Font("Arial", Font.BOLD, 18)
            );

            labelJudul.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 10, 10)
            );

            // Membuat label informasi
            JLabel labelStatus = new JLabel(
                "Status: Tekan tombol keyboard!",
                SwingConstants.CENTER
            );

            JLabel labelKoordinat = new JLabel(
                "Posisi: X = 250, Y = 150",
                SwingConstants.CENTER
            );

            // Membuat panel permainan
            JPanel panelArea = new JPanel() {

                private int x = 250;
                private int y = 150;
                private final int ukuran = 40;

                {
                    setBackground(new Color(235, 245, 235));
                    setFocusable(true);

                    setBorder(
                        BorderFactory.createLineBorder(
                            Color.GREEN,
                            2
                        )
                    );

                    // Memasang KeyListener menggunakan KeyAdapter
                    addKeyListener(new KeyAdapter() {

                        @Override
                        public void keyPressed(KeyEvent event) {

                            int kodeTombol = event.getKeyCode();

                            switch (kodeTombol) {

                                case KeyEvent.VK_UP:
                                    y -= 10;
                                    break;

                                case KeyEvent.VK_DOWN:
                                    y += 10;
                                    break;

                                case KeyEvent.VK_LEFT:
                                    x -= 10;
                                    break;

                                case KeyEvent.VK_RIGHT:
                                    x += 10;
                                    break;

                                case KeyEvent.VK_Q:
                                    System.exit(0);
                                    break;
                            }

                            // Membatasi posisi karakter
                            x = Math.max(
                                0,
                                Math.min(x, getWidth() - ukuran)
                            );

                            y = Math.max(
                                0,
                                Math.min(y, getHeight() - ukuran)
                            );

                            labelStatus.setText(
                                "Tombol ditekan: "
                                + KeyEvent.getKeyText(kodeTombol)
                            );

                            perbaruiKoordinat();
                            repaint();
                        }

                        @Override
                        public void keyReleased(KeyEvent event) {

                            labelStatus.setText(
                                "Tombol dilepaskan: "
                                + KeyEvent.getKeyText(
                                    event.getKeyCode()
                                )
                            );
                        }

                        @Override
                        public void keyTyped(KeyEvent event) {

                            labelStatus.setText(
                                "Karakter diketik: "
                                + event.getKeyChar()
                            );
                        }

                        private void perbaruiKoordinat() {

                            labelKoordinat.setText(
                                "Posisi: X = " + x
                                + ", Y = " + y
                            );
                        }
                    });

                    // Klik panel untuk mengaktifkan fokus keyboard
                    addMouseListener(new MouseAdapter() {

                        @Override
                        public void mouseClicked(MouseEvent event) {
                            requestFocusInWindow();
                        }
                    });
                }

                // Menggambar karakter
                @Override
                protected void paintComponent(Graphics g) {

                    super.paintComponent(g);

                    g.setColor(Color.GREEN);

                    g.fillOval(x, y, ukuran, ukuran);

                    g.setColor(Color.BLACK);

                    g.setFont(new Font("Arial", Font.BOLD, 12));

                    g.drawString(
                        "E",
                        x + 15,
                        y + 25
                    );
                }
            };

            // Membuat petunjuk
            JLabel labelPetunjuk = new JLabel(
                "Gunakan tombol panah untuk bergerak | Q untuk keluar",
                SwingConstants.CENTER
            );

            labelPetunjuk.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 10, 5)
            );

            // Menyusun komponen
            JPanel panelInformasi = new JPanel(
                new BorderLayout(5, 5)
            );

            panelInformasi.add(labelStatus, BorderLayout.NORTH);
            panelInformasi.add(labelKoordinat, BorderLayout.CENTER);
            panelInformasi.add(labelPetunjuk, BorderLayout.SOUTH);

            frame.add(labelJudul, BorderLayout.NORTH);
            frame.add(panelArea, BorderLayout.CENTER);
            frame.add(panelInformasi, BorderLayout.SOUTH);

            // Menampilkan jendela
            frame.setVisible(true);

            // Memberikan fokus keyboard ke panel
            SwingUtilities.invokeLater(
                panelArea::requestFocusInWindow
            );
        });
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Import Library

```java
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
```

Kedua class tersebut digunakan untuk menangani aktivitas keyboard.

Program juga mengimpor `Graphics` untuk menggambar karakter dan beberapa komponen Swing untuk membangun antarmuka.

### 2. Membuat Panel Permainan

```java
JPanel panelArea = new JPanel() {

    private int x = 250;
    private int y = 150;
    private final int ukuran = 40;
};
```

Panel dibuat dengan posisi awal karakter pada koordinat X = 250 dan Y = 150.

### 3. Memasang KeyAdapter

```java
addKeyListener(new KeyAdapter() {

    @Override
    public void keyPressed(KeyEvent event) {
        // Menangani tombol keyboard
    }
});
```

`KeyAdapter` dipasang pada panel untuk menerima aktivitas keyboard.

### 4. Mengambil Kode Tombol

```java
int kodeTombol = event.getKeyCode();
```

Method `getKeyCode()` digunakan untuk mengetahui tombol yang ditekan.

### 5. Menggerakkan Karakter

```java
switch (kodeTombol) {

    case KeyEvent.VK_UP:
        y -= 10;
        break;

    case KeyEvent.VK_DOWN:
        y += 10;
        break;

    case KeyEvent.VK_LEFT:
        x -= 10;
        break;

    case KeyEvent.VK_RIGHT:
        x += 10;
        break;
}
```

Setiap tombol panah mengubah koordinat karakter sebesar 10 piksel.

### 6. Menggambar Ulang Karakter

```java
repaint();
```

Method ini meminta Swing menggambar ulang panel sehingga karakter muncul pada posisi terbaru.

### 7. Menggambar Karakter

```java
@Override
protected void paintComponent(Graphics g) {

    super.paintComponent(g);

    g.setColor(Color.GREEN);
    g.fillOval(x, y, ukuran, ukuran);
}
```

Method `paintComponent()` digunakan untuk menggambar karakter berbentuk lingkaran berdasarkan koordinat yang sedang aktif.

### 8. Menangani Tombol Q

```java
case KeyEvent.VK_Q:
    System.exit(0);
    break;
```

Ketika pengguna menekan tombol Q, aplikasi akan dihentikan.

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
javac -d out src/pertemuan_13/contoh/_07_keyboard_event/KeyboardEventDemo.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._07_keyboard_event.KeyboardEventDemo
```

## 📸 Hasil Program

### 1. Demonstrasi Keyboard Event

![Hasil Program Keyboard Event](01_DemoKeyboard.png)

Screenshot memperlihatkan aplikasi demonstrasi Keyboard Event yang memungkinkan pengguna menggerakkan karakter menggunakan tombol panah pada keyboard.

Program juga menampilkan informasi status dan koordinat karakter berdasarkan aktivitas keyboard yang dilakukan.

## 🧪 Eksperimen Mandiri

Setelah menjalankan program, lakukan beberapa percobaan berikut:

1. Tekan tombol panah atas dan amati pergerakan karakter.
2. Tekan tombol panah bawah.
3. Tekan tombol panah kiri dan kanan.
4. Tekan beberapa tombol huruf dan amati informasi karakter.
5. Perhatikan perbedaan status ketika tombol ditekan dan dilepaskan.
6. Tekan tombol `Q` untuk mengakhiri aplikasi.

## 📝 Kesimpulan

Pada contoh ketujuh ini, mahasiswa telah mempelajari penggunaan Keyboard Event pada Java Swing melalui `KeyEvent` dan `KeyAdapter`.

Dengan menggunakan `keyPressed()`, `keyReleased()`, dan `keyTyped()`, aplikasi dapat mendeteksi berbagai aktivitas keyboard.

Selain itu, program memperlihatkan bagaimana input keyboard dapat digunakan untuk menggerakkan objek, memperbarui koordinat, dan mengendalikan aplikasi.

Materi ini menjadi dasar untuk membangun aplikasi desktop yang lebih interaktif dengan memanfaatkan input keyboard.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 07 — Keyboard Event  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing