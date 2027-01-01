# Soal 3 — Jasa Pengiriman Barang

![Difficulty](https://img.shields.io/badge/Tingkat-Sulit-critical)
![Score](https://img.shields.io/badge/Poin-50-blue)
![Duration](https://img.shields.io/badge/Waktu-50%20Menit-orange)

## Deskripsi Soal

### Studi Kasus

Sebuah perusahaan menyediakan beberapa layanan pengiriman barang, yaitu Reguler, Express, dan Express Premium.

Perusahaan membutuhkan program sederhana untuk menghitung biaya pengiriman berdasarkan jenis layanan dan berat barang.

Selain melakukan perhitungan biaya, program harus mampu menangani kesalahan input, memproses beberapa transaksi, serta menampilkan rekapitulasi jumlah transaksi berhasil dan total pendapatan.

### Tujuan Pembelajaran

Melalui soal ini, mahasiswa diharapkan mampu:

1. Mengimplementasikan hierarchical inheritance.
2. Mengimplementasikan multilevel inheritance.
3. Menggunakan `extends` dan `super`.
4. Melakukan method overriding.
5. Menerapkan runtime polymorphism.
6. Menggunakan array of objects.
7. Mengimplementasikan multiple catch.
8. Memahami `throw` dan `throws`.
9. Menggunakan `finally` dan perulangan.
10. Mengelola transaksi dan rekapitulasi pendapatan.

## Struktur Folder

```text
soal_3/
├── Pengiriman.java
├── Reguler.java
├── Express.java
├── ExpressPremium.java
├── Main.java
└── README.md
```

## Ketentuan Program

### 1. Struktur Class

Buat class berikut:

| Class | Keterangan |
|---|---|
| `Pengiriman` | Superclass utama |
| `Reguler` | Subclass dari Pengiriman |
| `Express` | Subclass dari Pengiriman |
| `ExpressPremium` | Subclass dari Express |
| `Main` | Class utama program |

Struktur inheritance:

```text
                 Pengiriman
                 /        \
                /          \
            Reguler       Express
                             |
                             |
                      ExpressPremium
```

Struktur tersebut menggabungkan hierarchical inheritance dan multilevel inheritance.

### 2. Tarif Layanan

Gunakan ketentuan biaya berikut:

| Layanan | Tarif per Kg | Biaya Tambahan |
|---|---:|---:|
| Reguler | Rp10.000 | Rp0 |
| Express | Rp20.000 | Rp5.000 |
| Express Premium | Rp20.000 | Rp15.000 |

Rumus perhitungan:

```text
Total = (Berat × Tarif) + Biaya Tambahan
```

Ketentuan khusus:

- Express Premium menggunakan biaya Express ditambah Rp10.000.
- Biaya tambahan Express Premium menjadi Rp15.000.
- Transaksi gagal tidak boleh masuk ke rekap pendapatan.

### 3. Inheritance dan Method Overriding

Ketentuan:

- `Reguler` dan `Express` mewarisi class `Pengiriman`.
- `ExpressPremium` mewarisi class `Express`.
- Gunakan `extends` dan `super` untuk memanfaatkan kembali kode superclass.
- Setiap subclass wajib melakukan override terhadap method `hitungBiaya(int berat)`.

Rumus perhitungan biaya harus berada pada class layanan masing-masing, bukan seluruhnya diletakkan dalam `Main`.

### 4. Runtime Polymorphism dan Array of Objects

Buat array objek bertipe `Pengiriman` yang berisi objek:

- `Reguler`
- `Express`
- `ExpressPremium`

Panggil method `hitungBiaya(int berat)` melalui referensi superclass berdasarkan pilihan pengguna.

Tujuannya agar satu referensi superclass dapat menjalankan implementasi method yang berbeda sesuai objek aktual.

### 5. Input Pengguna

Program harus menyediakan menu:

```text
1. Reguler
2. Express
3. Express Premium
0. Keluar

Pilih layanan :
Nama pelanggan :
Berat barang :
```

Ketentuan berat barang:

- Harus berupa bilangan bulat.
- Minimal 1 kg.
- Maksimal 50 kg.

### 6. Exception Handling

Gunakan penanganan exception berikut:

| Kondisi Kesalahan | Exception |
|---|---|
| Pilihan atau berat bukan bilangan bulat | `InputMismatchException` |
| Indeks layanan tidak tersedia | `ArrayIndexOutOfBoundsException` |
| Berat kurang dari 1 atau lebih dari 50 kg | `Exception` yang dilempar menggunakan `throw` |

Ketentuan tambahan:

- Gunakan `throws Exception` pada deklarasi method yang relevan.
- Tangani exception pada class `Main` menggunakan beberapa blok `catch`.
- Gunakan `finally` pada setiap percobaan transaksi.
- Program harus tetap dapat menerima transaksi baru setelah terjadi kesalahan.

### 7. Pengelolaan Transaksi

Program harus terus menampilkan menu hingga pengguna memilih `0` untuk keluar.

Setiap transaksi yang berhasil harus:

1. Menghitung biaya pengiriman.
2. Menampilkan struk pengiriman.
3. Menambahkan jumlah transaksi berhasil.
4. Menambahkan biaya ke total pendapatan.

Transaksi gagal tidak boleh memengaruhi jumlah transaksi berhasil maupun total pendapatan.

Ketika pengguna memilih `0`, tampilkan laporan akhir.

## Contoh Output

### A. Transaksi Berhasil — Express Premium

```text
1. Reguler 2. Express
3. Express Premium 0. Keluar

Pilih layanan : 3
Nama pelanggan : Andi
Berat barang : 4

===== STRUK PENGIRIMAN =====
Nama pelanggan : Andi
Jenis layanan : Express Premium
Berat barang : 4 kg
Tarif per kg : Rp20000
Biaya tambahan : Rp15000
Total biaya : Rp95000

Transaksi berhasil.
Proses transaksi selesai.
```

### B. Transaksi Berhasil — Reguler

```text
Pilih layanan : 1
Nama pelanggan : Rina
Berat barang : 3

===== STRUK PENGIRIMAN =====
Nama pelanggan : Rina
Jenis layanan : Reguler
Berat barang : 3 kg
Tarif per kg : Rp10000
Biaya tambahan : Rp0
Total biaya : Rp30000

Transaksi berhasil.
Proses transaksi selesai.
```

### C. Berat Barang Melebihi Batas

```text
Pilih layanan : 1
Nama pelanggan : Budi
Berat barang : 60

Berat barang tidak boleh lebih dari 50 kg.
Transaksi gagal.
Proses transaksi selesai.
```

### D. Input Bukan Angka

```text
Pilih layanan : 2
Nama pelanggan : Siti
Berat barang : lima

Berat barang harus berupa bilangan bulat.
Transaksi gagal.
Proses transaksi selesai.
```

### E. Pilihan Tidak Tersedia

```text
Pilih layanan : 7

Pilihan layanan tidak tersedia.
Transaksi gagal.
Proses transaksi selesai.
```

### F. Keluar dan Laporan Akhir

```text
Pilih layanan : 0

Jumlah transaksi berhasil : 2
Total pendapatan : Rp125000

Terima kasih. Program selesai.
```

## Skenario Pengujian

Uji seluruh kondisi berikut:

| No. | Layanan | Berat | Hasil yang Diharapkan |
|---|---|---:|---|
| 1 | Reguler | 3 | Rp30.000 |
| 2 | Express | 5 | Rp105.000 |
| 3 | Express Premium | 4 | Rp95.000 |
| 4 | Express Premium | 1 | Rp35.000 |
| 5 | Reguler | 50 | Rp500.000 |
| 6 | Reguler | 0 | Exception berat tidak valid |
| 7 | Express | -5 | Exception berat tidak valid |
| 8 | Express Premium | 60 | Exception melebihi batas |
| 9 | Express | lima | `InputMismatchException` |
| 10 | Pilihan 7 | — | `ArrayIndexOutOfBoundsException` |

## Rubrik Penilaian

| No. | Aspek Penilaian | Poin |
|---|---|---:|
| 1 | Struktur class, atribut, dan method | 5 |
| 2 | Hierarchical inheritance | 5 |
| 3 | Multilevel inheritance dan super | 5 |
| 4 | Method overriding | 5 |
| 5 | Polymorphism dan array objek | 5 |
| 6 | Try-catch dan multiple catch | 5 |
| 7 | Throw dan throws | 5 |
| 8 | Finally dan perulangan | 5 |
| 9 | Perhitungan dan rekapitulasi transaksi | 5 |
| 10 | Keberhasilan program dan ketepatan output | 5 |
| | **Total** | **50** |

## Target Implementasi

Program yang dihasilkan diharapkan mampu:

- Mengelola tiga jenis layanan pengiriman.
- Mengimplementasikan hierarchical dan multilevel inheritance.
- Memanfaatkan kembali kode menggunakan `super`.
- Menerapkan polymorphism melalui array objek.
- Menghitung biaya berdasarkan jenis layanan dan berat.
- Memvalidasi berat barang.
- Menangani kesalahan menggunakan exception handling.
- Mengulang proses transaksi setelah terjadi kesalahan.
- Menghitung jumlah transaksi berhasil.
- Menghasilkan rekapitulasi total pendapatan.

## Catatan Pengerjaan

Soal ini memiliki tingkat kompleksitas paling tinggi dalam kuis praktikum.

Pastikan mahasiswa memahami hubungan antarkelas sebelum mulai mengimplementasikan program.

Perhatikan pula pemisahan tanggung jawab:

- Class layanan bertanggung jawab atas perhitungan biaya.
- Superclass menyediakan struktur dasar pengiriman.
- Class `Main` bertanggung jawab atas menu, input, transaksi, exception handling, dan rekapitulasi.

Uji transaksi berhasil dan gagal secara berurutan untuk memastikan transaksi gagal tidak memengaruhi laporan akhir.

---

**Kuis Praktikum PBO — Pertemuan 12**  
Soal 3: Jasa Pengiriman Barang