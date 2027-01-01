# Jenis dan Contoh Exception Handling

Folder ini berisi enam contoh **Exception Handling**, yaitu cara menangani kesalahan agar program tidak langsung berhenti. Pelajari sesuai urutan nomornya.

| No. | Contoh | Studi Kasus | Yang Dipelajari |
|---:|---|---|---|
| 01 | [Try-Catch](./contoh/contoh_01_try_catch/README.md) | Membaca isi array berdasarkan index | Menangani kesalahan dengan `try` dan `catch` |
| 02 | [Multi-Catch](./contoh/contoh_02_multi_catch/README.md) | Kalkulator pembagian | Beberapa jenis exception dalam satu `catch` |
| 03 | [Exception Catch](./contoh/contoh_03_exception_catch/README.md) | Mencari data mahasiswa berdasarkan index | Menangkap berbagai kesalahan dengan class `Exception` |
| 04 | [Try-Finally](./contoh/contoh_04_try_finally/README.md) | Kalkulator pembagian | `finally` yang selalu dijalankan |
| 05 | [Throw Exception](./contoh/contoh_05_throw_exception/README.md) | Pendaftaran mahasiswa berdasarkan umur | Membuat exception sendiri dengan `throw` |
| 06 | [Validasi Input](./contoh/contoh_06_validasi_input/README.md) | Membaca bilangan positif | Gabungan `try-catch`, `throw`, dan perulangan |

## Struktur Folder

```text
materi/
├── contoh/
│   ├── contoh_01_try_catch/
│   │   ├── DemoTryCatch.java
│   │   └── README.md
│   │
│   ├── contoh_02_multi_catch/
│   │   ├── DemoMultiCatch.java
│   │   └── README.md
│   │
│   ├── contoh_03_exception_catch/
│   │   ├── DemoExceptionCatch.java
│   │   └── README.md
│   │
│   ├── contoh_04_try_finally/
│   │   ├── DemoTryFinally.java
│   │   └── README.md
│   │
│   ├── contoh_05_throw_exception/
│   │   ├── DemoThrowException.java
│   │   └── README.md
│   │
│   └── contoh_06_validasi_input/
│       ├── DemoValidasiInput.java
│       └── README.md
│
└── README.md
```

## Cara Menjalankan

Jalankan dari direktori utama repository. Contohnya untuk Try-Catch:

```powershell
javac -d out -sourcepath src src/pertemuan_11/materi/contoh/contoh_01_try_catch/DemoTryCatch.java
java -cp out pertemuan_11.materi.contoh.contoh_01_try_catch.DemoTryCatch
```

Untuk contoh lain, ganti nama folder dan nama class sesuai struktur di atas. Semua program meminta input, jadi cobalah juga memasukkan data yang salah untuk melihat cara kesalahannya ditangani.

## Setelah Ini

- Kerjakan [Latihan Pertemuan 11](../kuis/README.md).
- Baca rangkuman konsepnya di [README Pertemuan 11](../README.md).
