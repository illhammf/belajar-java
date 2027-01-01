# Pertemuan 13 — Java GUI (Graphical User Interface)

## 📌 Deskripsi

**Pertemuan 13 — Java GUI (Graphical User Interface)** membahas pengembangan antarmuka grafis pada aplikasi Java menggunakan library **Java Swing**.

Pada pertemuan sebelumnya, pembelajaran Java lebih banyak berfokus pada konsep pemrograman berorientasi objek, seperti Class, Object, Encapsulation, Inheritance, Polymorphism, Interface, serta Collections Framework.

Pada pertemuan ini, pembelajaran mulai diarahkan pada pembuatan aplikasi desktop yang memungkinkan pengguna berinteraksi dengan program melalui elemen visual, seperti jendela, tombol, input teks, tabel, dan dialog.

Materi dimulai dari pengenalan JFrame, JOptionPane, Swing Components, dan Layout Manager. Selanjutnya, pembelajaran dilanjutkan dengan Event Handling, Mouse Event, dan Keyboard Event.

Sebagai latihan integrasi, tersedia satu aplikasi demonstrasi mandiri bernama **Student Management GUI** yang menggabungkan materi dari contoh pertama hingga ketujuh.

Seluruh contoh pada pertemuan ini dibuat menggunakan Java Swing tanpa framework tambahan dan tanpa koneksi database.

## 🎯 Tujuan Pembelajaran

Setelah menyelesaikan materi Pertemuan 13, mahasiswa diharapkan mampu:

1. Memahami konsep Graphical User Interface (GUI).
2. Mengenal library Java Swing untuk membangun aplikasi desktop.
3. Membuat jendela aplikasi menggunakan `JFrame`.
4. Menggunakan `JOptionPane` untuk menampilkan dialog.
5. Mengenal dan menggunakan berbagai komponen Swing.
6. Mengatur tata letak komponen menggunakan Layout Manager.
7. Memahami konsep Event Handling pada Java Swing.
8. Menangani interaksi pengguna menggunakan `ActionListener`.
9. Menangani aktivitas mouse menggunakan `MouseListener` dan `MouseMotionListener`.
10. Menangani aktivitas keyboard menggunakan `KeyListener` dan `KeyAdapter`.
11. Menggabungkan berbagai komponen dan event dalam satu aplikasi GUI sederhana.

## 🛠️ Teknologi dan Tools

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| GUI Library | Java Swing |
| Java AWT | Pengaturan layout, warna, font, dan graphics |
| Event Handling | `java.awt.event` |
| IDE | Visual Studio Code |
| Java Development Kit | JDK 25 |
| Version Control | Git dan GitHub |

## 📂 Struktur Folder

```text
src/
└── pertemuan_13/
    ├── contoh/
    │   ├── _01_hello_swing/
    │   │   ├── HelloSwing.java
    │   │   ├── image01.png
    │   │   └── README.md
    │   │
    │   ├── _02_joptionpane/
    │   │   ├── JOptionPaneDemo.java
    │   │   ├── 01_Informasi.png
    │   │   ├── 02_InputNama.png
    │   │   ├── 03_Salam.png
    │   │   ├── 04_AkhiriProgram.png
    │   │   ├── 06_Selesai.png
    │   │   └── README.md
    │   │
    │   ├── _03_swing_components/
    │   │   ├── ComponentDemo.java
    │   │   ├── 01_tampilanform.png
    │   │   ├── 02_dropdownjenissampah.png
    │   │   ├── 03_inputform.png
    │   │   └── README.md
    │   │
    │   ├── _04_layout_manager/
    │   │   ├── LayoutManagerDemo.java
    │   │   ├── 01_LayoutManager.png
    │   │   └── README.md
    │   │
    │   ├── _05_event_handling/
    │   │   ├── EventHandlingDemo.java
    │   │   ├── 01_InputNamaNasabah.png
    │   │   ├── 02_Informasi.png
    │   │   ├── 03_ResetForm.png
    │   │   └── README.md
    │   │
    │   ├── _06_mouse_event/
    │   │   ├── MouseEventDemo.java
    │   │   ├── 01_mouseditekan.png
    │   │   └── README.md
    │   │
    │   ├── _07_keyboard_event/
    │   │   ├── KeyboardEventDemo.java
    │   │   ├── 01_DemoKeyboard.png
    │   │   └── README.md
    │   │
    │   └── _08_integrated_swing/
    │       ├── IntegratedSwingDemo.java
    │       ├── 01_TampilanAwal.png
    │       ├── 02_FormTerisi.png
    │       ├── 03_DetailMahasiswa.png
    │       ├── 04_KonfirmasiHapus.png
    │       └── README.md
    │
    ├── README.md
    └── Week 13 - Java GUI.pdf
```

## 📚 Materi Pembelajaran

### 1. Pengenalan Java Swing

Java Swing merupakan bagian dari Java Foundation Classes (JFC) yang menyediakan komponen untuk membangun antarmuka grafis aplikasi desktop.

Beberapa komponen utama yang sering digunakan:

- `JFrame` — Membuat jendela aplikasi.
- `JPanel` — Mengelompokkan komponen.
- `JLabel` — Menampilkan teks atau informasi.
- `JButton` — Membuat tombol interaksi.
- `JTextField` — Menerima input teks.
- `JTextArea` — Menerima input teks lebih dari satu baris.
- `JTable` — Menampilkan data dalam bentuk tabel.

### 2. Hello Swing

Materi pertama memperkenalkan pembuatan jendela sederhana menggunakan `JFrame`.

Mahasiswa mempelajari cara mengatur judul, ukuran jendela, operasi ketika jendela ditutup, serta menambahkan komponen `JLabel`.

**Contoh praktik:** [_01_hello_swing](contoh/_01_hello_swing/README.md)

### 3. JOptionPane

`JOptionPane` digunakan untuk menampilkan dialog interaktif kepada pengguna.

Jenis dialog yang dipelajari meliputi:

- `showMessageDialog()` — Menampilkan informasi.
- `showInputDialog()` — Menerima input pengguna.
- `showConfirmDialog()` — Meminta konfirmasi.
- `showOptionDialog()` — Menampilkan pilihan tindakan.

**Contoh praktik:** [_02_joptionpane](contoh/_02_joptionpane/README.md)

### 4. Swing Components

Materi ini membahas penggunaan berbagai komponen GUI untuk membangun form aplikasi.

Komponen yang diperkenalkan meliputi:

- `JLabel`
- `JTextField`
- `JButton`
- `JComboBox`
- `JRadioButton`
- `JCheckBox`
- `JTextArea`
- `JSpinner`

Mahasiswa mempelajari bagaimana setiap komponen memiliki fungsi berbeda dalam menerima input dan menampilkan informasi.

**Contoh praktik:** [_03_swing_components](contoh/_03_swing_components/README.md)

### 5. Layout Manager

Layout Manager digunakan untuk mengatur posisi dan ukuran komponen dalam sebuah container.

Beberapa layout yang dipelajari:

| Layout Manager | Fungsi |
|---|---|
| `FlowLayout` | Menyusun komponen secara berurutan |
| `BorderLayout` | Membagi area menjadi lima bagian |
| `GridLayout` | Menyusun komponen dalam bentuk baris dan kolom |
| `GridBagLayout` | Menyusun komponen menggunakan grid yang fleksibel |

Dengan Layout Manager, tampilan aplikasi dapat disusun lebih terstruktur tanpa harus mengatur posisi setiap komponen secara manual.

**Contoh praktik:** [_04_layout_manager](contoh/_04_layout_manager/README.md)

### 6. Event Handling

Event Handling merupakan mekanisme untuk menangani tindakan yang dilakukan pengguna ketika berinteraksi dengan aplikasi GUI.

Materi ini memperkenalkan:

- `ActionEvent`
- `ActionListener`
- `addActionListener()`
- `actionPerformed()`
- `getSource()`

Mahasiswa mempelajari bagaimana tombol dan komponen input dapat menghasilkan event yang kemudian diproses oleh aplikasi.

**Contoh praktik:** [_05_event_handling](contoh/_05_event_handling/README.md)

### 7. Mouse Event

Mouse Event digunakan untuk menangani interaksi pengguna melalui mouse.

Materi ini memperkenalkan dua interface utama:

**MouseListener**

- `mouseClicked()`
- `mousePressed()`
- `mouseReleased()`
- `mouseEntered()`
- `mouseExited()`

**MouseMotionListener**

- `mouseMoved()`
- `mouseDragged()`

Mahasiswa mempelajari bagaimana aplikasi dapat mendeteksi klik, pergerakan pointer, dan aktivitas drag.

**Contoh praktik:** [_06_mouse_event](contoh/_06_mouse_event/README.md)

### 8. Keyboard Event

Keyboard Event digunakan untuk menangani aktivitas pengguna melalui keyboard.

Materi ini memperkenalkan:

- `KeyEvent`
- `KeyListener`
- `KeyAdapter`
- `keyPressed()`
- `keyReleased()`
- `keyTyped()`
- `getKeyCode()`
- `getKeyChar()`

Mahasiswa mempelajari bagaimana input keyboard dapat digunakan untuk mengendalikan interaksi dalam aplikasi GUI.

**Contoh praktik:** [_07_keyboard_event](contoh/_07_keyboard_event/README.md)

## 🚀 Praktik Integrasi — Student Management GUI

Setelah mempelajari tujuh contoh sebelumnya, mahasiswa diberikan latihan untuk menggabungkan seluruh konsep tersebut ke dalam satu aplikasi desktop.

Pada contoh kedelapan, dibuat aplikasi mandiri bernama **Student Management GUI**.

Aplikasi ini mensimulasikan pengelolaan data mahasiswa dengan fitur:

1. Menambahkan data mahasiswa.
2. Memasukkan NIM dan nama.
3. Memilih program studi.
4. Memilih jenis kelamin.
5. Menentukan status mahasiswa.
6. Menentukan keikutsertaan dalam organisasi.
7. Menampilkan data dalam tabel.
8. Melihat detail mahasiswa melalui interaksi mouse.
9. Menghapus data menggunakan konfirmasi.
10. Menggunakan shortcut keyboard untuk menjalankan beberapa tindakan.

### Gambaran Aplikasi

![Tampilan Awal Student Management GUI](contoh/_08_integrated_swing/01_TampilanAwal.png)

*Gambar 1. Tampilan awal aplikasi Student Management GUI.*

![Form Mahasiswa Terisi](contoh/_08_integrated_swing/02_FormTerisi.png)

*Gambar 2. Form pengisian data mahasiswa.*

![Detail Mahasiswa](contoh/_08_integrated_swing/03_DetailMahasiswa.png)

*Gambar 3. Dialog detail informasi mahasiswa.*

![Konfirmasi Hapus](contoh/_08_integrated_swing/04_KonfirmasiHapus.png)

*Gambar 4. Dialog konfirmasi penghapusan data.*

**Dokumentasi lengkap:** [_08_integrated_swing](contoh/_08_integrated_swing/README.md)

### Pemetaan Integrasi Materi

| Materi | Implementasi pada aplikasi |
|---|---|
| Hello Swing | JFrame sebagai jendela utama |
| JOptionPane | Dialog informasi dan konfirmasi |
| Swing Components | Form dan tabel mahasiswa |
| Layout Manager | BorderLayout, GridLayout, FlowLayout |
| Event Handling | ActionListener pada tombol |
| Mouse Event | MouseAdapter pada tabel |
| Keyboard Event | KeyAdapter untuk shortcut |

**Catatan:** Data pada aplikasi ini masih disimpan sementara menggunakan `DefaultTableModel`. Aplikasi belum terhubung dengan database sehingga data akan hilang ketika program ditutup.

## ▶️ Cara Menjalankan Program

### 1. Persiapan

Pastikan perangkat sudah memiliki:

- Java Development Kit (JDK).
- Visual Studio Code.
- Extension Pack for Java pada Visual Studio Code.

Periksa instalasi Java melalui terminal:

```powershell
java -version
javac -version
```

### 2. Menjalankan Salah Satu Contoh

Seluruh contoh dapat dikompilasi dan dijalankan secara terpisah dari direktori utama repository.

Sebagai contoh, untuk menjalankan Hello Swing:

**Kompilasi:**

```powershell
javac -d out src/pertemuan_13/contoh/_01_hello_swing/HelloSwing.java
```

**Eksekusi:**

```powershell
java -cp out pertemuan_13.contoh._01_hello_swing.HelloSwing
```

### 3. Menjalankan Integrated Swing Demo

**Kompilasi:**

```powershell
javac -d out src/pertemuan_13/contoh/_08_integrated_swing/IntegratedSwingDemo.java
```

**Eksekusi:**

```powershell
java -cp out pertemuan_13.contoh._08_integrated_swing.IntegratedSwingDemo
```

### 4. Menjalankan Contoh Lainnya

Untuk menjalankan contoh lainnya, sesuaikan lokasi file Java dan nama package dengan struktur folder masing-masing.

Setiap contoh dibuat sebagai program mandiri sehingga dapat dipelajari dan dijalankan tanpa harus menjalankan contoh lainnya terlebih dahulu.

## 📖 Referensi Materi

Materi pembelajaran utama:

- `Week 13 - Java GUI.pdf`

Dokumen tersebut menjadi referensi pembelajaran Java GUI pada Pertemuan 13.

## 📝 Kesimpulan

Pada Pertemuan 13, mahasiswa mempelajari dasar pengembangan aplikasi desktop menggunakan Java Swing.

Pembelajaran dimulai dari pembuatan jendela, penggunaan dialog, pengenalan komponen GUI, pengaturan layout, hingga penanganan interaksi pengguna melalui mouse dan keyboard.

Melalui delapan contoh praktik, mahasiswa tidak hanya mempelajari konsep setiap komponen secara terpisah, tetapi juga melihat bagaimana seluruh konsep tersebut dapat digabungkan menjadi sebuah aplikasi desktop sederhana.

Contoh Student Management GUI menjadi latihan integrasi yang memperlihatkan penerapan materi Java GUI dalam satu program yang lebih lengkap.

Dengan menyelesaikan pertemuan ini, mahasiswa diharapkan memiliki dasar untuk mengembangkan aplikasi Java berbasis GUI yang lebih interaktif dan terstruktur.

Tahap berikutnya adalah [EcoCycle Pertemuan 13](../project_ecocycle/pertemuan_13/README.md), yaitu project yang menerapkan Java Swing pada aplikasi bank sampah.

---

**Mata Kuliah:** Pemrograman Berorientasi Objek  
**Pertemuan:** 13  
**Materi:** Java GUI (Graphical User Interface)  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing