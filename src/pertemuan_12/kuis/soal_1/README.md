# Soal 1 — Program Suara Hewan

![Difficulty](https://img.shields.io/badge/Tingkat-Mudah-success)
![Score](https://img.shields.io/badge/Poin-20-blue)
![Duration](https://img.shields.io/badge/Waktu-20%20Menit-orange)

## Deskripsi Soal

### Studi Kasus

Sebuah aplikasi edukasi menampilkan suara hewan berdasarkan pilihan pengguna.

Setiap hewan memiliki suara yang berbeda, tetapi menggunakan nama method yang sama. Buatlah program Java dengan superclass `Hewan` serta dua subclass, yaitu `Kucing` dan `Anjing`.

Program harus dapat menerima pilihan pengguna dan menampilkan suara hewan sesuai objek yang dipilih.

### Tujuan Pembelajaran

Melalui soal ini, mahasiswa diharapkan mampu:

1. Membuat superclass dan subclass.
2. Mengimplementasikan inheritance menggunakan `extends`.
3. Melakukan method overriding.
4. Menerapkan runtime polymorphism.
5. Menangani kesalahan input menggunakan exception handling.

## Struktur Folder

```text
soal_1/
├── Hewan.java
├── Kucing.java
├── Anjing.java
├── Main.java
└── README.md
```

## Ketentuan Program

### 1. Struktur Class

Buat empat class berikut:

| Class | Keterangan |
|---|---|
| `Hewan` | Superclass dengan method `suara()` |
| `Kucing` | Subclass dari `Hewan` |
| `Anjing` | Subclass dari `Hewan` |
| `Main` | Class utama untuk menjalankan program |

Hubungan inheritance:

```text
             Hewan
               |
        +------+------+
        |             |
      Kucing        Anjing
```

### 2. Method Overriding

Subclass `Kucing` dan `Anjing` wajib melakukan override terhadap method `suara()`.

Perilaku yang diharapkan:

| Class | Output Suara |
|---|---|
| Kucing | Meong meong |
| Anjing | Guk guk |

### 3. Runtime Polymorphism

Gunakan referensi bertipe `Hewan` untuk memanggil method `suara()` dari objek yang dipilih.

Dengan demikian, pemanggilan method yang sama dapat menghasilkan output berbeda sesuai objek aktualnya.

### 4. Input Pengguna

Gunakan `Scanner` untuk menampilkan menu:

```text
1. Kucing
2. Anjing
Masukkan pilihan :
```

Ketentuan:
- Pilihan 1 menjalankan objek `Kucing`.
- Pilihan 2 menjalankan objek `Anjing`.
- Pilihan selain 1 dan 2 menampilkan pesan pilihan tidak tersedia.

### 5. Exception Handling

Gunakan `try-catch` untuk menangani input yang bukan angka.

Exception yang digunakan:

- `InputMismatchException`

Apabila pengguna memasukkan huruf atau input yang tidak dapat dibaca sebagai angka, tampilkan pesan:

```text
Terjadi kesalahan!
Input harus berupa angka.
```

## Contoh Output

### A. Input Benar — Kucing

```text
1. Kucing
2. Anjing
Masukkan pilihan : 1
Hewan yang dipilih : Kucing
Suara hewan : Meong meong
```

### B. Input Benar — Anjing

```text
1. Kucing
2. Anjing
Masukkan pilihan : 2
Hewan yang dipilih : Anjing
Suara hewan : Guk guk
```

### C. Input Bukan Angka

```text
Masukkan pilihan : satu
Terjadi kesalahan!
Input harus berupa angka.
```

### D. Pilihan Tidak Tersedia

```text
Masukkan pilihan : 5
Pilihan hewan tidak tersedia.
```

## Rubrik Penilaian

| No. | Aspek Penilaian | Poin |
|---|---|---:|
| 1 | Struktur superclass dan subclass | 4 |
| 2 | Inheritance menggunakan `extends` | 4 |
| 3 | Overriding dan polymorphism | 5 |
| 4 | Exception handling menggunakan try-catch | 5 |
| 5 | Ketepatan output | 2 |
| | **Total** | **20** |

## Target Implementasi

Mahasiswa diharapkan menghasilkan program yang:

- Memiliki struktur class sesuai ketentuan.
- Menggunakan inheritance dan overriding.
- Memanggil method melalui referensi superclass.
- Mampu menangani input bukan angka.
- Menampilkan hasil sesuai pilihan pengguna.

## Catatan Pengerjaan

- Gunakan nama class sesuai ketentuan soal.
- Pisahkan setiap class ke file Java masing-masing jika menggunakan class terpisah.
- Pastikan deklarasi package sesuai dengan lokasi folder apabila program ditempatkan dalam package.
- Uji seluruh kondisi input yang tersedia.
- Siapkan bukti output program.

---

**Kuis Praktikum PBO — Pertemuan 12**  
Soal 1: Program Suara Hewan