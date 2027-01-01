# Kuis Praktikum — Pertemuan 12

![Java](https://img.shields.io/badge/Java-JDK%2025-orange?logo=openjdk)
![Assessment](https://img.shields.io/badge/Assessment-Praktikum-blue)
![Total Score](https://img.shields.io/badge/Total%20Poin-100-success)
![Duration](https://img.shields.io/badge/Durasi-100%20Menit-informational)

## Deskripsi

Folder ini berisi kumpulan soal kuis praktikum Pemrograman Berorientasi Objek (PBO) yang berfokus pada penerapan tiga konsep utama dalam pemrograman berorientasi objek, yaitu:

1. Inheritance
2. Polymorphism
3. Exception Handling

Kuis terdiri dari tiga studi kasus dengan tingkat kesulitan yang berbeda, mulai dari mudah, menengah, hingga sulit. Setiap soal dirancang untuk menguji kemampuan mahasiswa dalam merancang struktur class, menerapkan pewarisan, melakukan overriding, menggunakan polymorphism, serta menangani kesalahan input dan proses menggunakan exception handling.

Seluruh program dikerjakan menggunakan Java melalui Visual Studio Code dengan pendekatan console-based application.

## Informasi Kuis

| Keterangan | Detail |
|---|---|
| Mata Kuliah | Pemrograman Berorientasi Objek |
| Jenis Penilaian | Kuis Praktikum |
| Metode Pengerjaan | Individu |
| Bahasa Pemrograman | Java |
| Editor | Visual Studio Code |
| Durasi | 100 menit |
| Total Nilai | 100 poin |
| Materi Utama | Inheritance, Polymorphism, Exception Handling |

## Pembagian Soal

| No. | Tingkat | Studi Kasus | Poin | Durasi |
|---|---|---|---:|---:|
| 01 | Mudah | Program Suara Hewan | 20 | 20 menit |
| 02 | Menengah | Biaya Parkir Kendaraan | 30 | 30 menit |
| 03 | Sulit | Jasa Pengiriman Barang | 50 | 50 menit |
| | **Total** | | **100** | **100 menit** |

## Struktur Folder

```text
kuis/
├── soal_1/
│   ├── Hewan.java
│   ├── Kucing.java
│   ├── Anjing.java
│   ├── Main.java
│   └── README.md
│
├── soal_2/
│   ├── Kendaraan.java
│   ├── Motor.java
│   ├── Mobil.java
│   ├── Bus.java
│   ├── Main.java
│   └── README.md
│
├── soal_3/
│   ├── Pengiriman.java
│   ├── Reguler.java
│   ├── Express.java
│   ├── ExpressPremium.java
│   ├── Main.java
│   └── README.md
│
└── README.md
```

## Daftar Soal

### 1. Program Suara Hewan

**Tingkat:** Mudah

**Bobot:** 20 poin

Membuat aplikasi sederhana yang menampilkan suara hewan berdasarkan pilihan pengguna.

Konsep yang diuji:
- Superclass dan subclass.
- Inheritance menggunakan `extends`.
- Method overriding.
- Runtime polymorphism.
- Exception handling menggunakan `try-catch`.

Dokumentasi: [Buka Soal 1 — Program Suara Hewan](./soal_1/README.md)

### 2. Biaya Parkir Kendaraan

**Tingkat:** Menengah

**Bobot:** 30 poin

Membuat program perhitungan biaya parkir berdasarkan jenis kendaraan dan lama parkir.

Konsep yang diuji:
- Hierarchical inheritance.
- Method overriding.
- Runtime polymorphism.
- Multiple catch.
- `throw` dan `IllegalArgumentException`.
- Perulangan menggunakan `while`.
- Penggunaan `finally`.

Dokumentasi: [Buka Soal 2 — Biaya Parkir Kendaraan](./soal_2/README.md)

### 3. Jasa Pengiriman Barang

**Tingkat:** Sulit

**Bobot:** 50 poin

Membuat sistem sederhana untuk menghitung biaya pengiriman barang berdasarkan jenis layanan, berat barang, dan biaya tambahan.

Program juga harus mampu mengelola transaksi, menangani kesalahan, serta menghasilkan rekap pendapatan dari transaksi yang berhasil.

Konsep yang diuji:
- Hierarchical inheritance.
- Multilevel inheritance.
- Penggunaan `super`.
- Method overriding.
- Runtime polymorphism.
- Array of objects.
- Multiple catch.
- `throw` dan `throws`.
- Perulangan transaksi.
- Rekapitulasi pendapatan.

Dokumentasi: [Buka Soal 3 — Jasa Pengiriman Barang](./soal_3/README.md)

## Ketentuan Umum Pengerjaan

1. Seluruh soal dikerjakan secara individu.
2. Mahasiswa wajib mengerjakan ketiga soal.
3. Setiap program wajib menerapkan inheritance, polymorphism, dan exception handling.
4. Gunakan `Scanner` untuk menerima input dari pengguna.
5. Program berbasis console, tanpa GUI dan database.
6. Tampilkan hasil pengujian menggunakan input benar dan input salah.
7. Siapkan source code dan bukti output untuk dikumpulkan.
8. Mahasiswa harus mampu menjelaskan kode program yang dibuat.

## Penilaian

Penilaian menggunakan rubrik analitik pada masing-masing soal.

| Soal | Bobot |
|---|---:|
| Soal 1 — Mudah | 20 poin |
| Soal 2 — Menengah | 30 poin |
| Soal 3 — Sulit | 50 poin |
| **Total** | **100 poin** |

Pedoman pemberian nilai berdasarkan pemenuhan setiap kriteria:

| Pemenuhan | Kategori |
|---|---|
| 100% | Sangat Baik |
| 75% | Baik |
| 50% | Cukup |
| 25% | Kurang |
| 0% | Tidak Terpenuhi |

Nilai akhir merupakan penjumlahan nilai Soal 1, Soal 2, dan Soal 3.

## Pengumpulan

Berkas yang harus disiapkan:

- Source code Java untuk ketiga soal.
- Bukti output pengujian input benar dan input salah.
- Nama dan NIM mahasiswa.

Pastikan seluruh program dapat dijalankan dan mahasiswa memahami implementasi kode yang dikumpulkan.

---

**Pemrograman Berorientasi Objek (PBO)**  
Kuis Praktikum — Pertemuan 12

*Inheritance • Polymorphism • Exception Handling*