# Soal 2 — Biaya Parkir Kendaraan

![Difficulty](https://img.shields.io/badge/Tingkat-Menengah-orange)
![Score](https://img.shields.io/badge/Poin-30-blue)
![Duration](https://img.shields.io/badge/Waktu-30%20Menit-orange)

## Deskripsi Soal

### Studi Kasus

Sebuah sistem parkir digunakan oleh petugas untuk menghitung biaya parkir berdasarkan jenis kendaraan dan lama parkir dalam satuan jam.

Setiap jenis kendaraan memiliki tarif parkir yang berbeda. Program harus dapat menghitung biaya berdasarkan jenis kendaraan yang dipilih pengguna.

### Tujuan Pembelajaran

Melalui soal ini, mahasiswa diharapkan mampu:

1. Mengimplementasikan hierarchical inheritance.
2. Menggunakan method overriding.
3. Menerapkan runtime polymorphism.
4. Menangani lebih dari satu jenis exception.
5. Menggunakan `throw` untuk menghasilkan exception.
6. Menggunakan perulangan untuk mengulang input yang salah.
7. Memahami penggunaan blok `finally`.

## Struktur Folder

```text
soal_2/
├── Kendaraan.java
├── Motor.java
├── Mobil.java
├── Bus.java
├── Main.java
└── README.md
```

## Ketentuan Program

### 1. Struktur Class

Buat lima class berikut:

| Class | Keterangan |
|---|---|
| `Kendaraan` | Superclass |
| `Motor` | Subclass dari Kendaraan |
| `Mobil` | Subclass dari Kendaraan |
| `Bus` | Subclass dari Kendaraan |
| `Main` | Class utama program |

Hubungan inheritance:

```text
              Kendaraan
                  |
         +--------+--------+
         |        |        |
       Motor    Mobil     Bus
```

### 2. Tarif Parkir

Gunakan tarif berikut:

| Kendaraan | Tarif per Jam |
|---|---:|
| Motor | Rp2.000 |
| Mobil | Rp5.000 |
| Bus | Rp10.000 |

Rumus perhitungan:

```text
Total biaya = Tarif per jam × Lama parkir
```

### 3. Method Overriding dan Polymorphism

Superclass `Kendaraan` memiliki method:

```java
hitungBiaya(int jam)
```

Setiap subclass wajib melakukan override terhadap method tersebut sesuai tarif masing-masing.

Gunakan referensi bertipe `Kendaraan` untuk memanggil method `hitungBiaya(int jam)`.

### 4. Input Pengguna

Gunakan `Scanner` untuk menerima:

- Pilihan jenis kendaraan.
- Lama parkir dalam bilangan bulat.

Menu kendaraan:

```text
1. Motor
2. Mobil
3. Bus
Pilih jenis kendaraan :
Masukkan lama parkir :
```

### 5. Exception Handling

Gunakan dua jenis exception:

| Exception | Kondisi |
|---|---|
| `InputMismatchException` | Input bukan bilangan bulat |
| `IllegalArgumentException` | Pilihan tidak tersedia atau lama parkir kurang dari atau sama dengan nol |

Gunakan `throw` untuk menghasilkan `IllegalArgumentException` ketika ditemukan input yang tidak valid.

### 6. Perulangan dan Finally

Ketentuan tambahan:

- Gunakan `while` untuk mengulang input yang salah.
- Gunakan `finally` untuk menampilkan pesan akhir setiap percobaan.
- Program berhenti setelah satu transaksi berhasil.
- Tampilkan struk biaya parkir setelah transaksi berhasil.

## Contoh Output

### A. Transaksi Berhasil

```text
1. Motor
2. Mobil
3. Bus
Pilih jenis kendaraan : 2
Masukkan lama parkir : 3

===== STRUK PARKIR =====
Jenis kendaraan : Mobil
Tarif per jam : Rp5000
Lama parkir : 3 jam
Total biaya : Rp15000

Proses pengecekan parkir selesai.
```

### B. Lama Parkir Tidak Valid

```text
Pilih jenis kendaraan : 1
Masukkan lama parkir : -2

Lama parkir harus lebih dari 0.
Proses pengecekan parkir selesai.
Silakan masukkan kembali data.
```

### C. Input Bukan Angka

```text
Pilih jenis kendaraan : 3
Masukkan lama parkir : tiga

Input harus berupa angka.
Proses pengecekan parkir selesai.
Silakan masukkan kembali data.
```

## Skenario Pengujian

Pastikan program mampu menangani seluruh kondisi berikut:

| No. | Pilihan | Lama Parkir | Hasil yang Diharapkan |
|---|---:|---:|---|
| 1 | 1 | 3 | Rp6.000 |
| 2 | 2 | 4 | Rp20.000 |
| 3 | 3 | 2 | Rp20.000 |
| 4 | 1 | -2 | Lama parkir tidak valid |
| 5 | 2 | 0 | Lama parkir tidak valid |
| 6 | 3 | dua | Input harus berupa angka |
| 7 | 5 | — | Pilihan tidak tersedia |

## Rubrik Penilaian

| No. | Aspek Penilaian | Poin |
|---|---|---:|
| 1 | Struktur superclass dan subclass | 4 |
| 2 | Hierarchical inheritance | 4 |
| 3 | Overriding dan polymorphism | 6 |
| 4 | Ketepatan perhitungan biaya parkir | 4 |
| 5 | Multiple catch dan throw | 6 |
| 6 | Finally dan perulangan | 4 |
| 7 | Ketepatan output | 2 |
| | **Total** | **30** |

## Target Implementasi

Program yang dibuat harus mampu:

- Mengelola tiga jenis kendaraan.
- Menghitung tarif berdasarkan jenis kendaraan.
- Menggunakan polymorphism untuk pemanggilan method.
- Menangani kesalahan input dan nilai parkir.
- Mengulang proses ketika terjadi kesalahan.
- Menghentikan program setelah transaksi berhasil.
- Menampilkan struk parkir yang sesuai.

## Catatan Pengerjaan

- Pastikan setiap subclass memiliki implementasi perhitungan biaya masing-masing.
- Jangan meletakkan seluruh rumus tarif hanya di class `Main`.
- Uji input benar, input bukan angka, pilihan tidak tersedia, dan lama parkir tidak valid.
- Perhatikan penggunaan `finally` pada setiap percobaan.

---

**Kuis Praktikum PBO — Pertemuan 12**  
Soal 2: Biaya Parkir Kendaraan