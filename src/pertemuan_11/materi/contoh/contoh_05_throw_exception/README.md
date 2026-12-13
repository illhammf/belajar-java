# Demo Throw Exception — Exception Handling

## Deskripsi

Contoh program ini merupakan implementasi materi **Throw Exception** pada Pertemuan 11 mata kuliah Object-Oriented Programming menggunakan bahasa pemrograman Java.

Program mendemonstrasikan penggunaan keyword `throw` untuk melontarkan Exception secara sengaja ketika ditemukan kondisi yang tidak valid.

Studi kasus yang digunakan adalah validasi pendaftaran mahasiswa berdasarkan umur. Program memeriksa apakah umur yang dimasukkan memenuhi ketentuan pendaftaran.

Apabila umur tidak memenuhi aturan, program melontarkan `IllegalArgumentException`. Exception tersebut kemudian ditangkap menggunakan blok `catch` untuk menampilkan pesan kesalahan kepada pengguna.

## 🎯 Tujuan Pembelajaran

1. Memahami konsep pelontaran Exception dalam Java.
2. Memahami fungsi keyword `throw`.
3. Membuat objek Exception menggunakan keyword `new`.
4. Menggunakan `IllegalArgumentException` untuk menangani nilai yang tidak valid.
5. Membuat validasi menggunakan percabangan `if`.
6. Memahami hubungan antara `throw` dan `catch`.
7. Menggunakan `getMessage()` untuk menampilkan pesan Exception.
8. Memahami urutan penanganan Exception berdasarkan hubungan inheritance.

## 📂 Struktur Folder

```text
contoh_05_throw_exception/
│
├── DemoThrowException.java
└── README.md
```

## 💻 Studi Kasus

Program validasi pendaftaran mahasiswa berdasarkan umur.

Ketentuan pendaftaran pada contoh program:

| Kondisi Umur | Hasil |
|---|---|
| Umur kurang dari atau sama dengan 0 | Pendaftaran ditolak |
| Umur di bawah 17 tahun | Pendaftaran ditolak |
| Umur 17 tahun atau lebih | Pendaftaran diterima |
| Input bukan angka | Program menampilkan pesan kesalahan |

**Catatan:** Batas umur 17 tahun merupakan aturan simulasi yang digunakan pada contoh pembelajaran, bukan ketentuan resmi pendaftaran universitas.

## 🔍 Penjelasan Program

### 1. Membuat Method validasiUmur()

```java
static void validasiUmur(int umur) {
    // Proses validasi umur
}
```

Method `validasiUmur()` digunakan untuk memeriksa umur mahasiswa.

Parameter `int umur` menerima nilai umur yang dimasukkan pengguna.

Dengan memisahkan proses validasi ke dalam method tersendiri, struktur program menjadi lebih terorganisasi.

### 2. Menggunakan Percabangan if

```java
if (umur <= 0) {
    throw new IllegalArgumentException(
        "Umur harus lebih dari 0!"
    );
}
```

Percabangan `if` digunakan untuk memeriksa apakah umur memenuhi ketentuan.

Jika umur kurang dari atau sama dengan nol, program melontarkan Exception.

### 3. Menggunakan Keyword throw

```java
throw new IllegalArgumentException(
    "Umur minimal untuk pendaftaran adalah 17 tahun!"
);
```

Keyword `throw` digunakan untuk melontarkan Exception secara sengaja.

Penjelasan:

| Bagian | Fungsi |
|---|---|
| `throw` | Melontarkan Exception |
| `new` | Membuat objek baru |
| `IllegalArgumentException` | Jenis Exception yang digunakan |
| String pesan | Menjelaskan alasan kesalahan |

Pada program ini, `IllegalArgumentException` digunakan ketika nilai umur tidak memenuhi aturan validasi.

### 4. Menggunakan Catch

```java
catch (IllegalArgumentException e) {
    System.out.println("Pendaftaran ditolak!");
    System.out.println("Alasan: " + e.getMessage());
}
```

Blok `catch` digunakan untuk menangkap Exception yang dilontarkan melalui `throw`.

Ketika Exception berhasil ditangkap, program menampilkan pesan kesalahan kepada pengguna.

### 5. Menggunakan getMessage()

```java
e.getMessage()
```

Method `getMessage()` digunakan untuk mengambil pesan yang diberikan ketika objek Exception dibuat.

Contoh:

```java
throw new IllegalArgumentException(
    "Umur harus lebih dari 0!"
);
```

Pesan yang dapat diperoleh melalui `getMessage()` adalah:

```text
Umur harus lebih dari 0!
```

### 6. Menangani NumberFormatException

```java
catch (NumberFormatException e) {
    System.out.println("Error: Umur harus berupa angka!");
}
```

`NumberFormatException` terjadi ketika input String tidak dapat dikonversi menjadi integer.

Contohnya ketika pengguna memasukkan `abc` sebagai umur.

Exception ini ditangani secara khusus agar program dapat memberikan pesan yang sesuai.

### 7. Memahami Urutan Catch

```java
catch (NumberFormatException e) {
    // Penanganan input bukan angka
} catch (IllegalArgumentException e) {
    // Penanganan nilai umur yang tidak valid
}
```

`NumberFormatException` merupakan subclass dari `IllegalArgumentException`.

Oleh karena itu, Exception yang lebih spesifik harus ditulis sebelum Exception yang lebih umum.

Jika urutannya dibalik, blok `catch` untuk `NumberFormatException` tidak dapat dijangkau.

### 8. Menggunakan Finally

```java
finally {
    input.close();
    System.out.println("Proses program selesai.");
}
```

Blok `finally` digunakan untuk menjalankan proses akhir setelah blok `try` dan `catch` selesai.

Pada contoh ini, Scanner ditutup menggunakan method `close()`.

## 🧠 Konsep Exception Handling

| Konsep | Implementasi |
|---|---|
| Exception Handling | Menangani kondisi kesalahan program |
| `throw` | Melontarkan Exception secara sengaja |
| `new` | Membuat objek Exception |
| `IllegalArgumentException` | Menangani argumen atau nilai yang tidak valid |
| `NumberFormatException` | Menangani kegagalan konversi String menjadi angka |
| `if` | Memeriksa kondisi validasi |
| `catch` | Menangkap Exception |
| `getMessage()` | Mengambil pesan Exception |
| `finally` | Menjalankan proses akhir |

## 🔄 Perbedaan throw dan catch

### throw

```java
throw new IllegalArgumentException(
    "Umur tidak valid!"
);
```

`throw` digunakan untuk melontarkan Exception.

Program dapat menggunakan `throw` ketika menemukan kondisi yang tidak sesuai dengan aturan yang telah ditentukan.

### catch

```java
catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

`catch` digunakan untuk menangkap dan menangani Exception yang terjadi.

**Kesimpulan perbedaan:**

- `throw` digunakan untuk melontarkan Exception.
- `catch` digunakan untuk menangani Exception.

Keduanya dapat digunakan bersama agar program dapat melakukan validasi dan menangani kesalahan secara terstruktur.

## 🔄 Alur Program

1. Program dimulai melalui method `main()`.
2. Program membuat objek Scanner.
3. Program meminta pengguna memasukkan nama mahasiswa.
4. Program meminta pengguna memasukkan umur.
5. Input umur dikonversi menjadi integer.
6. Method `validasiUmur()` dipanggil.
7. Program memeriksa apakah umur lebih dari nol.
8. Program memeriksa apakah umur minimal 17 tahun.
9. Jika umur tidak memenuhi ketentuan, program melontarkan `IllegalArgumentException`.
10. Jika input bukan angka, program menangani `NumberFormatException`.
11. Jika umur valid, program menampilkan data pendaftaran.
12. Blok `finally` dijalankan dan Scanner ditutup.

## 🖥️ Output Program

### Pengujian 1 — Pendaftaran Berhasil

```text
Masukkan nama mahasiswa: Ilham
Masukkan umur mahasiswa: 21

Validasi umur berhasil.

=== DATA PENDAFTARAN ===
Nama : Ilham
Umur : 21 tahun
Pendaftaran berhasil!

Proses program selesai.
```

### Pengujian 2 — Umur Tidak Memenuhi Ketentuan

```text
Masukkan nama mahasiswa: Budi
Masukkan umur mahasiswa: 15

Pendaftaran ditolak!
Alasan: Umur minimal untuk pendaftaran adalah 17 tahun!

Proses program selesai.
```

### Pengujian 3 — Umur Negatif

```text
Masukkan nama mahasiswa: Andi
Masukkan umur mahasiswa: -5

Pendaftaran ditolak!
Alasan: Umur harus lebih dari 0!

Proses program selesai.
```

### Pengujian 4 — Input Bukan Angka

```text
Masukkan nama mahasiswa: Rina
Masukkan umur mahasiswa: abc

Error: Umur harus berupa angka!

Proses program selesai.
```

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Periksa instalasi Java:

```bash
java -version
javac -version
```

Pastikan terminal berada di root repository **Belajar Java**.

### 1. Kompilasi Program

```bash
javac -d out src/pertemuan_11/materi/contoh/contoh_05_throw_exception/DemoThrowException.java
```

### 2. Menjalankan Program

```bash
java -cp out pertemuan_11.materi.contoh.contoh_05_throw_exception.DemoThrowException
```

## 📝 Kesimpulan

Keyword `throw` digunakan untuk melontarkan Exception secara sengaja ketika program menemukan kondisi yang tidak valid.

Pada contoh ini, `IllegalArgumentException` digunakan untuk menolak umur yang tidak memenuhi aturan pendaftaran mahasiswa.

Exception yang dilontarkan kemudian ditangkap menggunakan blok `catch`, sehingga program dapat menampilkan pesan kesalahan yang sesuai.

Melalui materi ini, dapat dipahami bahwa Exception Handling tidak hanya digunakan untuk menangani kesalahan yang muncul secara otomatis, tetapi juga dapat diterapkan sebagai bagian dari validasi aturan program.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling — Throw Exception

**Language:** Java