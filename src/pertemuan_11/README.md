# Pertemuan 11 — Exception Handling

Pertemuan 11 membahas konsep **Exception Handling** dalam bahasa pemrograman Java. Materi ini mempelajari bagaimana sebuah program menangani kesalahan yang terjadi selama proses eksekusi agar program dapat berjalan secara lebih terkontrol.

Exception Handling merupakan salah satu bagian penting dalam pengembangan aplikasi karena memungkinkan programmer mengantisipasi berbagai kondisi yang tidak sesuai dengan proses normal program.

Pada pertemuan ini, pembelajaran mencakup penggunaan `try`, `catch`, `finally`, `throw`, serta implementasi validasi input menggunakan Exception Handling.

Selain mempelajari contoh-contoh pada materi perkuliahan, mahasiswa juga diberikan tugas untuk mengimplementasikan Exception Handling pada program yang telah dibuat masing-masing.

---

## 📚 Daftar Isi

- [Tujuan Pembelajaran](#-tujuan-pembelajaran)
- [Materi Pembelajaran](#-materi-pembelajaran)
- [Struktur Folder](#-struktur-folder)
- [Konsep Exception Handling](#-konsep-exception-handling)
- [Tugas Implementasi](#-tugas-implementasi)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Teknologi yang Digunakan](#-teknologi-yang-digunakan)
- [Kesimpulan](#-kesimpulan)

---

## 🎯 Tujuan Pembelajaran

Setelah mempelajari materi Pertemuan 11, mahasiswa diharapkan mampu:

1. Memahami pengertian dan fungsi Exception Handling dalam Java.
2. Memahami penggunaan blok `try` dan `catch`.
3. Menangani beberapa jenis Exception menggunakan Multi-Catch.
4. Memahami penggunaan class `Exception` untuk penanganan kesalahan secara umum.
5. Memahami fungsi blok `finally`.
6. Melontarkan Exception secara sengaja menggunakan keyword `throw`.
7. Mengimplementasikan validasi input menggunakan Exception Handling.
8. Menggabungkan Exception Handling dengan konsep pemrograman Java yang telah dipelajari sebelumnya.

---

## 📖 Materi Pembelajaran

Materi Pertemuan 11 dikembangkan menjadi enam contoh program agar setiap konsep dapat dipelajari dan dijalankan secara terpisah.

### 01. Try-Catch

Try-Catch merupakan struktur dasar Exception Handling yang digunakan untuk menangani kesalahan ketika program dijalankan.

Blok `try` digunakan untuk menempatkan pernyataan yang berpotensi menghasilkan Exception, sedangkan blok `catch` digunakan untuk menangani Exception tersebut.

**Konsep yang dipelajari:**
- Penggunaan `try`.
- Penggunaan `catch`.
- `ArrayIndexOutOfBoundsException`.
- `NumberFormatException`.
- Penggunaan `while (true)` dan `break`.

**Studi kasus:** Mengakses elemen array berdasarkan indeks yang dimasukkan pengguna. Dasar array dijelaskan di [Pertemuan 04](../pertemuan_04/README.md#7-array).

**Navigasi:**
- [📂 Buka Folder Try-Catch](materi/contoh/contoh_01_try_catch/)
- [📄 Baca README Try-Catch](materi/contoh/contoh_01_try_catch/README.md)
- [💻 Lihat DemoTryCatch.java](materi/contoh/contoh_01_try_catch/DemoTryCatch.java)

### 02. Multi-Catch

Multi-Catch merupakan fitur Java yang memungkinkan beberapa jenis Exception ditangani menggunakan satu blok `catch`.

Penggunaan operator `|` membuat penulisan penanganan Exception menjadi lebih ringkas ketika beberapa jenis kesalahan membutuhkan penanganan yang sama.

**Konsep yang dipelajari:**
- Multiple Catch.
- Multi-Catch.
- Operator `|`.
- `NumberFormatException`.
- `ArithmeticException`.
- Method `getMessage()`.

**Studi kasus:** Kalkulator pembagian sederhana dengan penanganan kesalahan input dan pembagian dengan nol.

**Navigasi:**
- [📂 Buka Folder Multi-Catch](materi/contoh/contoh_02_multi_catch/)
- [📄 Baca README Multi-Catch](materi/contoh/contoh_02_multi_catch/README.md)
- [💻 Lihat DemoMultiCatch.java](materi/contoh/contoh_02_multi_catch/DemoMultiCatch.java)

### 03. Exception Catch

Materi ini membahas penggunaan class `Exception` sebagai penanganan umum untuk berbagai jenis Exception turunannya.

Dengan menggunakan `catch (Exception e)`, programmer dapat menangani berbagai kesalahan melalui satu blok penanganan.

**Konsep yang dipelajari:**
- Class `Exception`.
- Superclass dan subclass Exception.
- Penanganan Exception secara umum.
- Perbedaan Exception spesifik dan umum.
- Method `getMessage()`.
- Method `getClass().getSimpleName()`.
- Urutan blok `catch`.

**Studi kasus:** Mengambil data mahasiswa berdasarkan indeks array.

**Navigasi:**
- [📂 Buka Folder Exception Catch](materi/contoh/contoh_03_exception_catch/)
- [📄 Baca README Exception Catch](materi/contoh/contoh_03_exception_catch/README.md)
- [💻 Lihat DemoExceptionCatch.java](materi/contoh/contoh_03_exception_catch/DemoExceptionCatch.java)

### 04. Try-Finally

Try-Finally membahas penggunaan blok `finally` untuk menjalankan proses akhir setelah blok `try` dan `catch` selesai.

Blok `finally` umumnya digunakan untuk melakukan pembersihan sumber daya, seperti menutup objek input atau resource lainnya.

**Konsep yang dipelajari:**
- Blok `try`.
- Blok `catch`.
- Blok `finally`.
- Struktur Try-Catch-Finally.
- Struktur Try-Finally.
- Method `close()`.

**Studi kasus:** Kalkulator pembagian dengan proses penutupan Scanner.

**Navigasi:**
- [📂 Buka Folder Try-Finally](materi/contoh/contoh_04_try_finally/)
- [📄 Baca README Try-Finally](materi/contoh/contoh_04_try_finally/README.md)
- [💻 Lihat DemoTryFinally.java](materi/contoh/contoh_04_try_finally/DemoTryFinally.java)

### 05. Throw Exception

Throw Exception membahas bagaimana programmer dapat melontarkan Exception secara sengaja ketika program menemukan kondisi yang tidak sesuai dengan aturan yang telah ditentukan.

Keyword `throw` digunakan untuk melontarkan objek Exception.

**Konsep yang dipelajari:**
- Keyword `throw`.
- Pembuatan objek Exception menggunakan `new`.
- `IllegalArgumentException`.
- Validasi menggunakan `if`.
- Hubungan `throw` dan `catch`.
- Method `getMessage()`.
- Urutan penanganan Exception.

**Studi kasus:** Validasi pendaftaran mahasiswa berdasarkan umur.

**Navigasi:**
- [📂 Buka Folder Throw Exception](materi/contoh/contoh_05_throw_exception/)
- [📄 Baca README Throw Exception](materi/contoh/contoh_05_throw_exception/README.md)
- [💻 Lihat DemoThrowException.java](materi/contoh/contoh_05_throw_exception/DemoThrowException.java)

### 06. Validasi Input

Materi terakhir menggabungkan beberapa konsep Exception Handling untuk membuat proses validasi input pengguna.

Program memastikan data yang dimasukkan sesuai dengan aturan yang telah ditentukan sebelum diproses lebih lanjut.

**Konsep yang dipelajari:**
- Validasi input.
- `try-catch`.
- `NumberFormatException`.
- `IllegalArgumentException`.
- Keyword `throw`.
- Perulangan `while (true)`.
- Penggunaan `return`.
- Pemisahan proses validasi ke dalam method.

**Studi kasus:** Membaca bilangan positif menggunakan Exception Handling.

**Navigasi:**
- [📂 Buka Folder Validasi Input](materi/contoh/contoh_06_validasi_input/)
- [📄 Baca README Validasi Input](materi/contoh/contoh_06_validasi_input/README.md)
- [💻 Lihat DemoValidasiInput.java](materi/contoh/contoh_06_validasi_input/DemoValidasiInput.java)

---

## 📂 Struktur Folder

Berikut struktur pengembangan materi Pertemuan 11:

```text
pertemuan_11/
├── materi/
│   ├── contoh/
│   │   ├── contoh_01_try_catch/
│   │   │   ├── DemoTryCatch.java
│   │   │   └── README.md
│   │   │
│   │   ├── contoh_02_multi_catch/
│   │   │   ├── DemoMultiCatch.java
│   │   │   └── README.md
│   │   │
│   │   ├── contoh_03_exception_catch/
│   │   │   ├── DemoExceptionCatch.java
│   │   │   └── README.md
│   │   │
│   │   ├── contoh_04_try_finally/
│   │   │   ├── DemoTryFinally.java
│   │   │   └── README.md
│   │   │
│   │   ├── contoh_05_throw_exception/
│   │   │   ├── DemoThrowException.java
│   │   │   └── README.md
│   │   │
│   │   └── contoh_06_validasi_input/
│   │       ├── DemoValidasiInput.java
│   │       └── README.md
│   │
│   └── README.md
│
├── kuis/
│   ├── soal_03_debugging/
│   │   └── Soal3.java
│   │
│   ├── soal_04_throw_throws/
│   │   └── Soal4.java
│   │
│   ├── soal_05_multicatch/
│   │   └── Soal5.java
│   │
│   └── README.md
│
├── README.md
└── Week 11 -  Exception Handling.pdf
```

### Keterangan Folder

| Folder/File | Keterangan |
|---|---|
| `materi/` | Menyimpan contoh implementasi materi perkuliahan |
| `materi/contoh/` | Menyimpan seluruh contoh program Java |
| `contoh_01_try_catch/` | Contoh Try-Catch |
| `contoh_02_multi_catch/` | Contoh Multi-Catch |
| `contoh_03_exception_catch/` | Contoh Exception Catch |
| `contoh_04_try_finally/` | Contoh Try-Finally |
| `contoh_05_throw_exception/` | Contoh Throw Exception |
| `contoh_06_validasi_input/` | Contoh Validasi Input |
| `kuis/` | Lima soal latihan beserta pembahasannya |
| `Week 11 -  Exception Handling.pdf` | Materi perkuliahan dari dosen |

---

## 🧠 Konsep Exception Handling

Berikut rangkuman konsep yang dipelajari selama Pertemuan 11.

| Konsep | Fungsi |
|---|---|
| Exception Handling | Menangani kesalahan selama eksekusi program |
| `try` | Menempatkan kode yang berpotensi menghasilkan Exception |
| `catch` | Menangkap dan menangani Exception |
| Multi-Catch | Menangani beberapa jenis Exception dalam satu blok |
| `Exception` | Class dasar untuk berbagai Exception |
| `finally` | Menjalankan proses akhir setelah try dan catch |
| `throw` | Melontarkan Exception secara sengaja |
| `NumberFormatException` | Menangani kesalahan konversi String menjadi angka |
| `ArithmeticException` | Menangani kesalahan operasi aritmatika |
| `ArrayIndexOutOfBoundsException` | Menangani akses indeks array di luar batas |
| `IllegalArgumentException` | Menangani argumen atau nilai yang tidak valid |
| `getMessage()` | Mengambil pesan Exception |
| `while (true)` | Mengulang proses selama belum dihentikan |
| `return` | Mengembalikan nilai dari method |

---

## 📝 Tugas Implementasi

Berdasarkan instruksi pada PDF Pertemuan 11, mahasiswa diminta mengimplementasikan Exception Handling ke dalam program yang telah dibuat masing-masing.

Tugas ini bukan sekadar membuat contoh Exception Handling secara terpisah, tetapi menerapkannya pada project yang sudah dikembangkan.

Pada repository ini, implementasi akan dilanjutkan melalui project **EcoCycle — Bank Sampah**.

Beberapa bagian yang dapat dikembangkan antara lain:

1. Validasi input berat sampah agar tidak menerima nilai negatif atau nol.
2. Validasi harga per kilogram.
3. Penanganan kesalahan input ketika pengguna memasukkan teks pada input numerik.
4. Penanganan pilihan menu yang tidak tersedia.
5. Penggunaan `throw` untuk melontarkan Exception ketika data tidak memenuhi ketentuan.
6. Penggunaan `try-catch` agar aplikasi dapat menangani kesalahan tanpa langsung berhenti.

Implementasi project akan diletakkan pada folder tersendiri agar perkembangan EcoCycle tetap terpisah dari contoh materi.

**Catatan:** PDF Pertemuan 11 tidak mencantumkan kuis khusus. Oleh karena itu, folder `kuis/` disediakan untuk pengembangan latihan tambahan, sedangkan tugas implementasi Exception Handling pada program masing-masing tetap menjadi bagian utama pertemuan ini.

---

## ▶️ Cara Menjalankan Program

### Persyaratan

Pastikan perangkat sudah memiliki:

- Java Development Kit (JDK).
- Visual Studio Code atau IDE Java lainnya.
- Java Extension Pack (untuk pengguna Visual Studio Code).

Periksa instalasi Java melalui terminal:

```bash
java -version
javac -version
```

### Menjalankan Contoh Program

Pastikan terminal berada di root repository **Belajar Java**.

Setiap contoh dapat dikompilasi dan dijalankan secara terpisah.

**01. Try-Catch**

```powershell
javac -d out src/pertemuan_11/materi/contoh/contoh_01_try_catch/DemoTryCatch.java

java -cp out pertemuan_11.materi.contoh.contoh_01_try_catch.DemoTryCatch
```

**02. Multi-Catch**

```powershell
javac -d out src/pertemuan_11/materi/contoh/contoh_02_multi_catch/DemoMultiCatch.java

java -cp out pertemuan_11.materi.contoh.contoh_02_multi_catch.DemoMultiCatch
```

**03. Exception Catch**

```powershell
javac -d out src/pertemuan_11/materi/contoh/contoh_03_exception_catch/DemoExceptionCatch.java

java -cp out pertemuan_11.materi.contoh.contoh_03_exception_catch.DemoExceptionCatch
```

**04. Try-Finally**

```powershell
javac -d out src/pertemuan_11/materi/contoh/contoh_04_try_finally/DemoTryFinally.java

java -cp out pertemuan_11.materi.contoh.contoh_04_try_finally.DemoTryFinally
```

**05. Throw Exception**

```powershell
javac -d out src/pertemuan_11/materi/contoh/contoh_05_throw_exception/DemoThrowException.java

java -cp out pertemuan_11.materi.contoh.contoh_05_throw_exception.DemoThrowException
```

**06. Validasi Input**

```powershell
javac -d out src/pertemuan_11/materi/contoh/contoh_06_validasi_input/DemoValidasiInput.java

java -cp out pertemuan_11.materi.contoh.contoh_06_validasi_input.DemoValidasiInput
```

**Catatan:** Folder `out/` digunakan untuk menyimpan hasil kompilasi file `.class`. Folder tersebut dapat digunakan bersama untuk seluruh contoh program.

---

## 🛠️ Teknologi yang Digunakan

| Teknologi | Keterangan |
|---|---|
| Java | Bahasa pemrograman utama |
| JDK | Java Development Kit |
| Visual Studio Code | Editor kode |
| Java Extension Pack | Ekstensi pengembangan Java |
| Git | Version Control |
| GitHub | Penyimpanan dan dokumentasi repository |

---

## 📈 Progress Pembelajaran

| No. | Materi | Status |
|---:|---|---|
| 01 | Try-Catch | Selesai disiapkan |
| 02 | Multi-Catch | Selesai disiapkan |
| 03 | Exception Catch | Selesai disiapkan |
| 04 | Try-Finally | Selesai disiapkan |
| 05 | Throw Exception | Selesai disiapkan |
| 06 | Validasi Input | Selesai disiapkan |
| 07 | Implementasi Exception Handling pada EcoCycle | Belum dikerjakan |

---

## 📝 Kesimpulan

Pertemuan 11 mempelajari Exception Handling sebagai mekanisme untuk menangani berbagai kesalahan yang dapat terjadi selama program Java dijalankan.

Melalui enam contoh program, mahasiswa mempelajari penggunaan `try-catch`, Multi-Catch, class `Exception`, `finally`, `throw`, serta validasi input.

Setiap contoh dikembangkan secara terpisah agar mahasiswa dapat memahami fungsi dan cara kerja masing-masing konsep sebelum menggabungkannya ke dalam sebuah aplikasi.

Tahap selanjutnya adalah menerapkan konsep Exception Handling pada project EcoCycle agar aplikasi dapat menangani kesalahan input dan menjaga validitas data transaksi setoran sampah.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling

**Language:** Java