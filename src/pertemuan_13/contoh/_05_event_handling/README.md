# 05 — Event Handling

## 📌 Deskripsi

**Event Handling** merupakan contoh program kelima pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Pada contoh ini, mahasiswa mempelajari bagaimana aplikasi Java Swing merespons tindakan atau interaksi yang dilakukan oleh pengguna.

Program menggunakan simulasi form sederhana pendaftaran nasabah EcoCycle untuk memperkenalkan konsep `ActionEvent` dan `ActionListener`.

Pengguna dapat memasukkan nama nasabah, menampilkan informasi melalui tombol, dan mengosongkan form menggunakan tombol Reset.

Selain itu, program juga memperlihatkan bahwa event dapat ditangani melalui beberapa komponen, termasuk `JButton` dan `JTextField`.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Event Handling pada Java Swing.
2. Mengenal pengertian Event Source, Event Listener, dan Event Handler.
3. Memahami penggunaan `ActionEvent`.
4. Mengimplementasikan interface `ActionListener`.
5. Menggunakan method `addActionListener()` untuk mendaftarkan listener.
6. Mengimplementasikan method `actionPerformed()`.
7. Mengidentifikasi sumber event menggunakan `getSource()`.
8. Menangani interaksi pengguna melalui tombol dan input teks.
9. Menggunakan `JOptionPane` untuk menampilkan informasi dan peringatan.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Event Package | `java.awt.event` |
| Layout Manager | FlowLayout |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_05_event_handling/
├── EventHandlingDemo.java
├── 01_InputNamaNasabah.png
├── 02_Informasi.png
├── 03_ResetForm.png
└── README.md
```

Keterangan:

- `EventHandlingDemo.java` — Source code demonstrasi Event Handling.
- `01_InputNamaNasabah.png` — Screenshot tampilan form input nama nasabah.
- `02_Informasi.png` — Screenshot pesan informasi setelah pengguna memasukkan nama.
- `03_ResetForm.png` — Screenshot pesan setelah pengguna menjalankan fungsi Reset.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Pengertian Event Handling

Event Handling merupakan mekanisme untuk menangani kejadian atau tindakan yang dilakukan pengguna ketika berinteraksi dengan aplikasi GUI.

Contoh tindakan pengguna:

- Mengklik tombol.
- Menekan Enter pada input teks.
- Memilih suatu komponen.
- Melakukan interaksi menggunakan mouse atau keyboard.

Dengan Event Handling, aplikasi dapat memberikan respons sesuai tindakan pengguna.

### 2. Event Source

Event Source merupakan komponen yang menghasilkan event.

Pada program ini, komponen yang menjadi Event Source adalah:

```java
JButton buttonTampilkan = new JButton("Tampilkan");
JButton buttonReset = new JButton("Reset");
JTextField fieldNama = new JTextField(20);
```

Ketiga komponen tersebut dapat menghasilkan `ActionEvent` ketika pengguna melakukan tindakan tertentu.

### 3. Event Listener

Event Listener merupakan objek yang bertugas mendengarkan event yang dihasilkan oleh komponen.

Dalam Java Swing, `ActionListener` digunakan untuk menangani ActionEvent.

Contoh:

```java
public class EventHandlingDemo implements ActionListener {
    // Implementasi listener
}
```

Dengan mengimplementasikan `ActionListener`, class harus menyediakan method `actionPerformed()`.

### 4. ActionEvent

`ActionEvent` merupakan jenis event yang dihasilkan ketika pengguna melakukan tindakan tertentu pada komponen.

Contohnya:

- Mengklik `JButton`.
- Menekan Enter pada `JTextField`.

Pada program ini, `ActionEvent` digunakan untuk menangani tombol Tampilkan, tombol Reset, dan input nama.

### 5. ActionListener

`ActionListener` merupakan interface yang digunakan untuk menangani ActionEvent.

Listener didaftarkan menggunakan method `addActionListener()`.

Contoh:

```java
buttonTampilkan.addActionListener(this);
buttonReset.addActionListener(this);
fieldNama.addActionListener(this);
```

Keyword `this` menunjukkan bahwa objek `EventHandlingDemo` bertugas menerima dan menangani event dari komponen tersebut.

### 6. actionPerformed()

`actionPerformed()` merupakan method yang dijalankan ketika event diterima oleh ActionListener.

Contoh:

```java
@Override
public void actionPerformed(ActionEvent event) {

    if (event.getSource() == buttonTampilkan) {
        // Menangani tombol Tampilkan
    }

    else if (event.getSource() == buttonReset) {
        // Menangani tombol Reset
    }
}
```

Satu method `actionPerformed()` dapat menangani beberapa komponen sekaligus.

### 7. getSource()

Method `getSource()` digunakan untuk mengetahui komponen yang menghasilkan event.

Contoh:

```java
if (event.getSource() == buttonTampilkan) {
    // Aksi tombol Tampilkan
}
```

Dengan memeriksa sumber event, program dapat membedakan tindakan yang harus dijalankan untuk setiap komponen.

### 8. JOptionPane

`JOptionPane` digunakan untuk menampilkan dialog informasi, peringatan, maupun pesan lainnya.

Contoh:

```java
JOptionPane.showMessageDialog(
    frame,
    "Form berhasil dikosongkan.",
    "Informasi",
    JOptionPane.INFORMATION_MESSAGE
);
```

Program juga menggunakan `JOptionPane.WARNING_MESSAGE` untuk memberikan peringatan ketika nama nasabah belum diisi.

## 💻 Source Code

File: `EventHandlingDemo.java`

```java
package pertemuan_13.contoh._05_event_handling;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class EventHandlingDemo implements ActionListener {

    private JFrame frame;
    private JTextField fieldNama;
    private JButton buttonTampilkan;
    private JButton buttonReset;

    public EventHandlingDemo() {

        // Membuat jendela utama
        frame = new JFrame("Demo Event Handling");

        frame.setSize(450, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        // Membuat komponen
        JLabel labelNama = new JLabel("Nama Nasabah:");

        fieldNama = new JTextField(20);

        buttonTampilkan = new JButton("Tampilkan");
        buttonReset = new JButton("Reset");

        // Memasang ActionListener pada komponen
        buttonTampilkan.addActionListener(this);
        buttonReset.addActionListener(this);
        fieldNama.addActionListener(this);

        // Menambahkan komponen ke jendela
        frame.add(labelNama);
        frame.add(fieldNama);
        frame.add(buttonTampilkan);
        frame.add(buttonReset);

        // Menampilkan jendela
        frame.setVisible(true);
    }

    // Menangani ActionEvent
    @Override
    public void actionPerformed(ActionEvent event) {

        // Memeriksa sumber event
        if (event.getSource() == buttonTampilkan
                || event.getSource() == fieldNama) {

            String nama = fieldNama.getText().trim();

            if (nama.isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Nama tidak boleh kosong!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                    frame,
                    "Halo, " + nama + "!\nSelamat datang di EcoCycle.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

        } else if (event.getSource() == buttonReset) {

            fieldNama.setText("");

            JOptionPane.showMessageDialog(
                frame,
                "Form berhasil dikosongkan.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new EventHandlingDemo();
        });
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Import Library

```java
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
```

- `FlowLayout` digunakan untuk mengatur posisi komponen.
- `ActionEvent` digunakan untuk merepresentasikan event.
- `ActionListener` digunakan untuk menerima dan menangani event.

Program juga menggunakan beberapa komponen dari `javax.swing`, seperti `JFrame`, `JLabel`, `JTextField`, `JButton`, dan `JOptionPane`.

### 2. Implementasi ActionListener

```java
public class EventHandlingDemo implements ActionListener {
```

Class `EventHandlingDemo` mengimplementasikan interface `ActionListener` sehingga dapat menerima event dari komponen yang didaftarkan.

### 3. Membuat Komponen GUI

```java
fieldNama = new JTextField(20);

buttonTampilkan = new JButton("Tampilkan");
buttonReset = new JButton("Reset");
```

Program membuat input nama serta dua tombol yang memiliki fungsi berbeda.

### 4. Mendaftarkan Listener

```java
buttonTampilkan.addActionListener(this);
buttonReset.addActionListener(this);
fieldNama.addActionListener(this);
```

Ketiga komponen didaftarkan kepada listener yang sama.

### 5. Menangani Event

```java
@Override
public void actionPerformed(ActionEvent event) {
```

Method ini menangani event yang diterima.

Program memeriksa sumber event menggunakan `getSource()` untuk menentukan tindakan yang harus dilakukan.

### 6. Mengambil Input Nama

```java
String nama = fieldNama.getText().trim();
```

`getText()` digunakan untuk mengambil teks dari input nama, sedangkan `trim()` menghilangkan spasi di awal dan akhir teks.

Jika nama kosong, program menampilkan peringatan. Jika nama terisi, program menampilkan pesan selamat datang.

### 7. Menjalankan Fungsi Reset

```java
fieldNama.setText("");
```

Method `setText("")` digunakan untuk mengosongkan isi JTextField.

Setelah itu, program menampilkan dialog bahwa form berhasil dikosongkan.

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
javac -d out src/pertemuan_13/contoh/_05_event_handling/EventHandlingDemo.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._05_event_handling.EventHandlingDemo
```

## 📸 Hasil Program

### 1. Input Nama Nasabah

![Input Nama Nasabah](01_InputNamaNasabah.png)

Screenshot memperlihatkan tampilan awal aplikasi Event Handling dengan input nama nasabah dan dua tombol, yaitu Tampilkan dan Reset.

Pada tahap ini, pengguna dapat memasukkan nama yang akan diproses oleh aplikasi.

### 2. Informasi Nasabah

![Informasi Nasabah](02_Informasi.png)

Screenshot memperlihatkan dialog informasi yang muncul setelah pengguna mengisi nama dan menjalankan fungsi Tampilkan.

Program mengambil nilai dari JTextField dan menampilkan pesan selamat datang menggunakan `JOptionPane`.

### 3. Reset Form

![Reset Form](03_ResetForm.png)

Screenshot memperlihatkan dialog informasi setelah pengguna menekan tombol Reset.

Program mengosongkan input nama dan memberikan konfirmasi bahwa form berhasil dikosongkan.

## 📝 Kesimpulan

Pada contoh kelima ini, mahasiswa telah mempelajari dasar Event Handling pada Java Swing menggunakan `ActionEvent` dan `ActionListener`.

Melalui implementasi `addActionListener()`, `actionPerformed()`, dan `getSource()`, aplikasi dapat mengenali tindakan pengguna dan memberikan respons sesuai event yang terjadi.

Materi ini merupakan dasar penting dalam pengembangan aplikasi desktop karena antarmuka GUI tidak hanya menampilkan komponen visual, tetapi juga harus mampu merespons interaksi pengguna.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 05 — Event Handling  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing