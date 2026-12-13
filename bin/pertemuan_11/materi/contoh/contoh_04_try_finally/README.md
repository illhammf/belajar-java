# Demo Try-Finally — Exception Handling

## Deskripsi

Contoh program ini merupakan implementasi materi **Exception Handling** pada Pertemuan 11 mata kuliah Object-Oriented Programming menggunakan bahasa pemrograman Java.

Program mendemonstrasikan penggunaan blok `try`, `catch`, dan `finally` untuk menangani kesalahan sekaligus menjalankan proses akhir setelah operasi program selesai.

Studi kasus yang digunakan adalah kalkulator pembagian sederhana. Pengguna memasukkan dua bilangan, kemudian program melakukan operasi pembagian.

Apabila terjadi kesalahan input atau pembagian dengan nol, program akan menangani Exception melalui blok `catch`. Setelah itu, blok `finally` tetap dijalankan untuk melakukan proses penutupan Scanner.

## 🎯 Tujuan Pembelajaran

1. Memahami konsep `try-finally` dalam Java.
2. Memahami fungsi blok `finally`.
3. Mengetahui hubungan antara `try`, `catch`, dan `finally`.
4. Memahami bahwa `finally` tetap dijalankan ketika terjadi Exception yang tertangani.
5. Menggunakan `finally` untuk melakukan proses pembersihan sumber daya.
6. Mengimplementasikan penanganan `NumberFormatException`.
7. Mengimplementasikan penanganan `ArithmeticException`.

## 📂 Struktur Folder

```text
contoh_04_try_finally/
│
├── DemoTryFinally.java
└── README.md
```

## 💻 Studi Kasus

Program kalkulator pembagian sederhana yang menerima dua angka dari pengguna.

Program melakukan operasi:

**Hasil = Angka Pertama / Angka Kedua**

Setelah proses perhitungan selesai, program menjalankan blok `finally` untuk menutup objek Scanner.

Kemungkinan kondisi:

| Kondisi | Penanganan |
|---|---|
| Input berupa angka valid | Perhitungan berhasil |
| Input bukan angka | `NumberFormatException` |
| Pembagi bernilai nol | `ArithmeticException` |
| Proses try atau catch selesai | Blok `finally` dijalankan |

## 🔍 Penjelasan Program

### 1. Import Scanner

```java
import java.util.Scanner;
```

Scanner digunakan untuk menerima input pengguna melalui terminal.

### 2. Membuat Objek Scanner

```java
Scanner input = new Scanner(System.in);
```

Objek Scanner digunakan untuk membaca angka pertama dan kedua yang dimasukkan pengguna.

### 3. Menggunakan Blok Try

```java
try {
    System.out.print("Masukkan angka pertama: ");
    int angkaPertama = Integer.parseInt(input.nextLine());

    System.out.print("Masukkan angka kedua: ");
    int angkaKedua = Integer.parseInt(input.nextLine());

    int hasil = angkaPertama / angkaKedua;
}
```

Blok `try` digunakan untuk menempatkan operasi yang berpotensi menghasilkan Exception.

Pada program ini terdapat dua operasi yang dapat menghasilkan kesalahan:

- `Integer.parseInt()` dapat menghasilkan `NumberFormatException`.
- Pembagian dengan angka nol dapat menghasilkan `ArithmeticException`.

### 4. Menggunakan Blok Catch

```java
catch (NumberFormatException e) {
    System.out.println("Error: Input harus berupa angka!");
} catch (ArithmeticException e) {
    System.out.println("Error: Pembagian dengan nol tidak diperbolehkan!");
}
```

Blok `catch` digunakan untuk menangani Exception yang terjadi di dalam blok `try`.

Pada contoh ini terdapat dua blok `catch` dengan penanganan berbeda.

**NumberFormatException**

Terjadi ketika input String tidak dapat dikonversi menjadi bilangan bulat.

**ArithmeticException**

Terjadi ketika program melakukan operasi pembagian bilangan bulat dengan nol.

### 5. Menggunakan Blok Finally

```java
finally {
    System.out.println("Blok finally sedang dijalankan.");
    input.close();
    System.out.println("Scanner berhasil ditutup.");
}
```

Blok `finally` digunakan untuk menjalankan pernyataan setelah blok `try` dan `catch` selesai.

Pada program ini, blok `finally` digunakan untuk menutup objek Scanner.

Berbeda dengan blok `catch`, `finally` tidak digunakan untuk menangkap Exception. Fungsinya adalah menjalankan proses akhir yang diperlukan.

### 6. Method close()

```java
input.close();
```

Method `close()` digunakan untuk menutup objek Scanner setelah proses input selesai.

Penutupan sumber daya merupakan salah satu contoh penggunaan blok `finally`.

## 🧠 Konsep Exception Handling

| Konsep | Implementasi |
|---|---|
| `try` | Menjalankan operasi yang berpotensi menghasilkan Exception |
| `catch` | Menangani Exception |
| `finally` | Menjalankan proses akhir setelah try dan catch |
| `NumberFormatException` | Menangani kesalahan konversi String menjadi angka |
| `ArithmeticException` | Menangani kesalahan operasi pembagian |
| `Scanner` | Menerima input pengguna |
| `close()` | Menutup objek Scanner |

## 🔄 Perbedaan Try-Catch dan Try-Finally

### Try-Catch

```java
try {
    // Operasi program
} catch (Exception e) {
    // Penanganan Exception
}
```

Try-Catch digunakan untuk menangani kesalahan yang terjadi selama program dijalankan.

### Try-Catch-Finally

```java
try {
    // Operasi program
} catch (Exception e) {
    // Penanganan Exception
} finally {
    // Proses akhir
}
```

Try-Catch-Finally memiliki tambahan blok `finally` untuk menjalankan proses akhir setelah blok penanganan selesai.

### Try-Finally tanpa Catch

Java juga memperbolehkan bentuk berikut:

```java
try {
    // Operasi program
} finally {
    // Proses akhir
}
```

Dalam bentuk ini, Exception yang terjadi tidak ditangani oleh blok `catch` pada struktur tersebut. Setelah `finally` dijalankan, Exception tetap diteruskan kepada pemanggil apabila tidak ditangani di tempat lain.

## 🔄 Alur Program

1. Program dimulai melalui method `main()`.
2. Program membuat objek Scanner.
3. Program menampilkan judul aplikasi.
4. Program meminta pengguna memasukkan angka pertama.
5. Program meminta pengguna memasukkan angka kedua.
6. Program melakukan operasi pembagian.
7. Jika input bukan angka, `NumberFormatException` ditangani.
8. Jika terjadi pembagian dengan nol, `ArithmeticException` ditangani.
9. Setelah proses try dan catch selesai, blok `finally` dijalankan.
10. Scanner ditutup menggunakan `close()`.
11. Program menyelesaikan proses akhirnya.

## 🖥️ Output Program

### Pengujian 1 — Perhitungan Berhasil

```text
Masukkan angka pertama: 20
Masukkan angka kedua: 4

=== HASIL PERHITUNGAN ===
Angka pertama : 20
Angka kedua   : 4
Hasil         : 5

================================
Blok finally sedang dijalankan.
Scanner berhasil ditutup.
Proses akhir program selesai.
================================
```

### Pengujian 2 — Input Bukan Angka

```text
Masukkan angka pertama: abc

Error: Input harus berupa angka!

================================
Blok finally sedang dijalankan.
Scanner berhasil ditutup.
Proses akhir program selesai.
================================
```

### Pengujian 3 — Pembagian dengan Nol

```text
Masukkan angka pertama: 20
Masukkan angka kedua: 0

Error: Pembagian dengan nol tidak diperbolehkan!

================================
Blok finally sedang dijalankan.
Scanner berhasil ditutup.
Proses akhir program selesai.
================================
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
javac -d out src/pertemuan_11/materi/contoh/contoh_04_try_finally/DemoTryFinally.java
```

### 2. Menjalankan Program

```bash
java -cp out pertemuan_11.materi.contoh.contoh_04_try_finally.DemoTryFinally
```

## 📝 Kesimpulan

Blok `finally` merupakan bagian dari struktur Exception Handling yang digunakan untuk menjalankan proses akhir setelah blok `try` dan `catch` selesai.

Pada contoh ini, blok `finally` digunakan untuk menutup objek Scanner menggunakan method `close()`.

Melalui pengujian input valid, input bukan angka, dan pembagian dengan nol, dapat diamati bahwa blok `finally` tetap dijalankan setelah proses `try` atau `catch` selesai.

Dengan memahami konsep ini, pengelolaan sumber daya dan proses akhir program Java dapat dilakukan secara lebih terstruktur.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling — Try-Finally

**Language:** Java