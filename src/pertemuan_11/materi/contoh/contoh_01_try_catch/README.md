# Demo Try-Catch — Exception Handling

Contoh program ini merupakan implementasi materi **Exception Handling** pada Pertemuan 11 mata kuliah Object-Oriented Programming menggunakan bahasa pemrograman Java.

Program mendemonstrasikan penggunaan pernyataan `try-catch` untuk menangani kesalahan ketika pengguna mengakses indeks array yang tidak valid.

Selain itu, program menggunakan `while (true)` untuk meminta input kembali sampai pengguna memasukkan indeks yang valid.

## 📚 Daftar Isi

- [Tujuan Pembelajaran](#-tujuan-pembelajaran)
- [Struktur Folder](#-struktur-folder)
- [Source Code](#-source-code)
- [Penjelasan Program](#-penjelasan-program)
- [Konsep Exception Handling](#-konsep-exception-handling)
- [Alur Program](#-alur-program)
- [Output Program](#-output-program)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Kesimpulan](#-kesimpulan)

## 🎯 Tujuan Pembelajaran

1. Memahami pengertian Exception Handling.
2. Memahami fungsi pernyataan `try-catch`.
3. Mengetahui cara menangani `ArrayIndexOutOfBoundsException`.
4. Memahami penggunaan `NumberFormatException`.
5. Menggunakan `while (true)` untuk mengulang proses input.
6. Memahami penggunaan `break` untuk menghentikan perulangan.
7. Membuat program yang tetap dapat berjalan ketika terjadi kesalahan input tertentu.

## 📂 Struktur Folder

```text
contoh_01_try_catch/
│
├── DemoTryCatch.java
└── README.md
```

## 💻 Source Code

File utama: `DemoTryCatch.java`

Program menggunakan array berisi lima nilai, kemudian meminta pengguna memasukkan indeks untuk mengakses salah satu elemen array.

## 🔍 Penjelasan Program

### 1. Import Scanner

```java
import java.util.Scanner;
```

`Scanner` merupakan class dari Java yang digunakan untuk menerima input pengguna.

Pada program ini, Scanner digunakan untuk membaca indeks array yang dimasukkan melalui terminal.

### 2. Membuat Array

```java
int[] data = {12, 24, 36, 48, 60};
```

Array digunakan untuk menyimpan beberapa nilai dengan tipe data yang sama.

Pada contoh ini terdapat lima elemen.

Indeks array dimulai dari angka 0, sehingga pembagiannya adalah:

| Indeks | Nilai |
|---:|---:|
| 0 | 12 |
| 1 | 24 |
| 2 | 36 |
| 3 | 48 |
| 4 | 60 |

Indeks yang dapat digunakan adalah 0 sampai 4.

### 3. Menampilkan Isi Array

```java
for (int i = 0; i < data.length; i++) {
    System.out.println("Index " + i + " : " + data[i]);
}
```

Perulangan `for` digunakan untuk menampilkan seluruh elemen array.

`data.length` digunakan untuk mengetahui jumlah elemen yang tersedia dalam array.

### 4. Penggunaan while (true)

```java
while (true) {
    // Proses input dan penanganan exception
}
```

`while (true)` merupakan perulangan yang akan terus berjalan selama tidak dihentikan secara eksplisit.

Dalam program ini, perulangan digunakan agar pengguna dapat memasukkan indeks kembali apabila terjadi kesalahan.

### 5. Pernyataan try

```java
try {
    System.out.print("\nMasukkan indeks array: ");
    int index = Integer.parseInt(input.nextLine());

    System.out.println(
        "Data pada index " + index + " = " + data[index]
    );

    break;
}
```

Blok `try` digunakan untuk menempatkan pernyataan yang berpotensi menghasilkan Exception.

Pada program ini terdapat dua operasi yang berpotensi mengalami kesalahan:

- `Integer.parseInt()` dapat menghasilkan `NumberFormatException` apabila input bukan angka yang valid.
- `data[index]` dapat menghasilkan `ArrayIndexOutOfBoundsException` apabila indeks berada di luar batas array.

Jika kedua operasi berhasil, program menampilkan nilai array dan menjalankan `break`.

### 6. Menangani ArrayIndexOutOfBoundsException

```java
catch (ArrayIndexOutOfBoundsException e) {

    System.out.println("Error: Indeks array tidak valid!");

    System.out.println(
        "Masukkan indeks antara 0 sampai " + (data.length - 1)
    );
}
```

`ArrayIndexOutOfBoundsException` terjadi ketika program mencoba mengakses indeks array yang tidak tersedia.

Contohnya, array hanya memiliki indeks 0 sampai 4, tetapi pengguna memasukkan indeks 8.

Blok `catch` menangkap Exception tersebut dan menampilkan pesan kesalahan.

Setelah itu, program kembali ke awal perulangan `while`.

### 7. Menangani NumberFormatException

```java
catch (NumberFormatException e) {

    System.out.println("Error: Input harus berupa angka!");
}
```

`NumberFormatException` terjadi ketika sebuah String tidak dapat dikonversi menjadi tipe angka yang diminta.

Contohnya:

```java
Integer.parseInt("abc");
```

Karena teks `abc` bukan representasi bilangan bulat yang valid, Java menghasilkan `NumberFormatException`.

Program menangkap Exception tersebut agar pengguna dapat memasukkan angka kembali.

### 8. Penggunaan break

```java
break;
```

`break` digunakan untuk menghentikan perulangan.

Pada program ini, `break` hanya dijalankan ketika proses akses array berhasil.

Jika terjadi Exception, program masuk ke blok `catch` dan perulangan tetap berjalan.

### 9. Menutup Scanner

```java
input.close();
```

Method `close()` digunakan untuk menutup objek Scanner setelah proses input selesai.

## 🧠 Konsep Exception Handling

| Konsep | Implementasi |
|---|---|
| Exception Handling | Menangani kesalahan selama eksekusi program |
| `try` | Menempatkan pernyataan yang berpotensi menghasilkan Exception |
| `catch` | Menangkap dan menangani Exception |
| `ArrayIndexOutOfBoundsException` | Menangani indeks array yang tidak valid |
| `NumberFormatException` | Menangani konversi String ke angka yang gagal |
| `while (true)` | Mengulang proses input |
| `break` | Menghentikan perulangan ketika input berhasil |
| `Scanner` | Membaca input pengguna |

## 🔄 Alur Program

1. Program dimulai melalui method `main()`.
2. Program membuat objek Scanner.
3. Program membuat array berisi lima nilai.
4. Program menampilkan seluruh elemen array.
5. Program meminta pengguna memasukkan indeks.
6. Program mencoba mengonversi input menjadi bilangan bulat.
7. Program mencoba mengakses elemen array berdasarkan indeks.
8. Jika indeks tidak valid, `ArrayIndexOutOfBoundsException` ditangkap.
9. Jika input bukan angka, `NumberFormatException` ditangkap.
10. Program meminta input kembali melalui perulangan.
11. Jika input valid, program menampilkan nilai array dan menghentikan perulangan.
12. Program menampilkan pesan selesai dan menutup Scanner.

## 🖥️ Output Program

Contoh ketika pengguna memasukkan indeks yang tidak valid:

```text
Masukkan indeks array: 8
Error: Indeks array tidak valid!
Masukkan indeks antara 0 sampai 4
```

Contoh ketika pengguna memasukkan teks:

```text
Masukkan indeks array: abc
Error: Input harus berupa angka!
```

Contoh ketika pengguna memasukkan indeks yang valid:

```text
Masukkan indeks array: 2
Data pada index 2 = 36

Program berhasil diselesaikan.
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
javac -d out src/pertemuan_11/materi/contoh/contoh_01_try_catch/DemoTryCatch.java
```

### 2. Menjalankan Program

```bash
java -cp out pertemuan_11.materi.contoh.contoh_01_try_catch.DemoTryCatch
```

## 📝 Kesimpulan

Program Demo Try-Catch menunjukkan bagaimana Exception Handling dapat digunakan untuk menangani kesalahan yang terjadi ketika program dijalankan.

Melalui `try-catch`, program dapat menangani `ArrayIndexOutOfBoundsException` dan `NumberFormatException` tanpa langsung menghentikan proses aplikasi.

Penggunaan `while (true)` memungkinkan pengguna memasukkan data kembali setelah terjadi kesalahan, sedangkan `break` digunakan untuk menghentikan perulangan ketika input berhasil.

Dengan demikian, program menjadi lebih terkontrol dan mampu menangani beberapa kondisi input yang tidak sesuai.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling — Try-Catch

**Language:** Java