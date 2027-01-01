# Latihan Pertemuan 11 — Exception Handling

## Deskripsi

Latihan Pertemuan 11 merupakan kumpulan soal untuk menguji pemahaman mahasiswa mengenai konsep **Exception Handling** dalam bahasa pemrograman Java.

Latihan ini terdiri dari lima soal yang mencakup analisis output, identifikasi jenis Exception, debugging, penggunaan `throw` dan `throws`, serta implementasi Multi-Catch dengan perulangan dan blok `finally`.

Beberapa soal dilengkapi dengan source code Java yang dapat dikompilasi dan dijalankan secara langsung.

## 📚 Daftar Isi

- [Tujuan Latihan](#-tujuan-latihan)
- [Struktur Folder](#-struktur-folder)
- [Soal 1 — Tebak Output](#-soal-1--tebak-output)
- [Soal 2 — Identifikasi Jenis Exception](#-soal-2--identifikasi-jenis-exception)
- [Soal 3 — Debugging](#-soal-3--cari-dan-perbaiki-bug-debugging)
- [Soal 4 — Throw dan Throws](#-soal-4--penggunaan-throw-dan-throws)
- [Soal 5 — Multi-Catch, Loop, dan Finally](#-soal-5--multi-catch-loop-dan-finally)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Kesimpulan](#-kesimpulan)

---

## 🎯 Tujuan Latihan

1. Memahami alur eksekusi `try`, `catch`, dan `finally`.
2. Mengidentifikasi jenis Exception berdasarkan kondisi program.
3. Menemukan dan memperbaiki kesalahan pada implementasi Exception Handling.
4. Memahami perbedaan keyword `throw` dan `throws`.
5. Mengimplementasikan Multi-Catch menggunakan operator `|`.
6. Menggabungkan Exception Handling dengan perulangan.
7. Memahami penggunaan `finally` dalam setiap percobaan input.

---

## 📂 Struktur Folder

```text
kuis/
│
├── soal_03_debugging/
│   └── Soal3.java
│
├── soal_04_throw_throws/
│   └── Soal4.java
│
├── soal_05_multicatch/
│   └── Soal5.java
│
└── README.md
```

### Keterangan File

| File | Fungsi |
|---|---|
| `README.md` | Dokumentasi soal dan pembahasan jawaban |
| `Soal3.java` | Implementasi perbaikan kode debugging |
| `Soal4.java` | Implementasi method menggunakan `throw` dan `throws` |
| `Soal5.java` | Implementasi Multi-Catch, Loop, dan Finally |

**Catatan:** Soal 1 dan Soal 2 merupakan soal analisis sehingga tidak memerlukan file Java tersendiri.

---

# 📝 Soal 1 — Tebak Output

### Pertanyaan

Perhatikan kode program yang menggunakan array, `try`, `catch`, dan `finally`.

Tentukan output lengkap program serta jelaskan apakah baris `"B"` ikut tercetak.

### Jawaban

Output program:

```text
A
C
D
E
```

### Pembahasan

Perhatikan bagian kode berikut:

```java
int[] angka = {10, 20, 30};

try {
    System.out.println("A");
    System.out.println(angka[3]);
    System.out.println("B");

} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("C");

} finally {
    System.out.println("D");
}

System.out.println("E");
```

Penjelasan urutan eksekusi:

1. Program mencetak `"A"` karena pernyataan pertama dalam blok `try` berhasil dijalankan.
2. Program mencoba mengakses `angka[3]`.
3. Array hanya memiliki tiga elemen dengan indeks 0, 1, dan 2.
4. Akses indeks 3 menghasilkan `ArrayIndexOutOfBoundsException`.
5. Eksekusi blok `try` dihentikan dan berpindah ke blok `catch`.
6. Program mencetak `"C"`.
7. Setelah itu, blok `finally` dijalankan dan mencetak `"D"`.
8. Program melanjutkan eksekusi setelah struktur `try-catch-finally` dan mencetak `"E"`.

### Mengapa B Tidak Tercetak?

Baris:

```java
System.out.println("B");
```

**Tidak ikut tercetak**, karena Exception sudah terjadi ketika program mencoba mengakses `angka[3]`.

Setelah Exception terjadi, Java menghentikan sisa pernyataan pada blok `try` dan langsung menjalankan blok `catch` yang sesuai.

Dengan demikian, baris `"B"` tidak pernah dieksekusi.

---

# 📝 Soal 2 — Identifikasi Jenis Exception

### Pertanyaan

Tentukan nama class Exception yang muncul pada masing-masing potongan kode.

### Jawaban dan Pembahasan

**1. Pembagian dengan nol**

```java
int hasil = 15 / 0;
```

Jawaban:

```java
ArithmeticException
```

Penjelasan:

`ArithmeticException` terjadi karena program mencoba melakukan operasi pembagian bilangan bulat dengan nol.

**2. Mengakses method dari objek null**

```java
String nama = null;
System.out.println(nama.length());
```

Jawaban:

```java
NullPointerException
```

Penjelasan:

`NullPointerException` terjadi karena program mencoba memanggil method `length()` melalui variabel yang tidak menunjuk pada objek String.

**3. Konversi String menjadi integer**

```java
int nilai = Integer.parseInt("sepuluh");
```

Jawaban:

```java
NumberFormatException
```

Penjelasan:

`NumberFormatException` terjadi karena String `"sepuluh"` tidak dapat dikonversi menjadi bilangan bulat.

**4. Mengakses indeks array di luar batas**

```java
int[] data = {1, 2};
System.out.println(data[5]);
```

Jawaban:

```java
ArrayIndexOutOfBoundsException
```

Penjelasan:

`ArrayIndexOutOfBoundsException` terjadi karena program mencoba mengakses indeks 5, sedangkan array hanya memiliki indeks 0 dan 1.

### Ringkasan Jawaban

| No. | Kondisi | Exception |
|---:|---|---|
| 1 | Pembagian dengan nol | `ArithmeticException` |
| 2 | Mengakses method dari objek null | `NullPointerException` |
| 3 | Konversi String tidak valid | `NumberFormatException` |
| 4 | Indeks array di luar batas | `ArrayIndexOutOfBoundsException` |

---

# 📝 Soal 3 — Cari dan Perbaiki Bug (Debugging)

### Pertanyaan

Memperbaiki program input umur yang menggunakan `Scanner`, `while`, dan Exception Handling.

Terdapat dua kesalahan pada kode awal.

### Jawaban

**Kesalahan 1 — Urutan blok catch tidak tepat**

Kode awal:

```java
catch (Exception e) {
    System.out.println("Terjadi error lain.");
} catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
}
```

`InputMismatchException` merupakan subclass dari `Exception`.

Karena `Exception` sudah menangkap jenis Exception yang lebih umum, blok `catch` untuk `InputMismatchException` setelahnya menjadi tidak dapat dijangkau.

Perbaikannya adalah menempatkan Exception yang lebih spesifik terlebih dahulu.

```java
catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
} catch (Exception e) {
    System.out.println("Terjadi error lain.");
}
```

**Kesalahan 2 — Input yang salah tidak dibersihkan**

Ketika pengguna memasukkan teks pada `sc.nextInt()`, Scanner menghasilkan `InputMismatchException`.

Token yang salah masih berada di dalam Scanner. Jika tidak dibersihkan, perulangan akan membaca token yang sama kembali dan menghasilkan kesalahan terus-menerus.

Perbaikannya:

```java
catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
    sc.nextLine();
}
```

Method `nextLine()` digunakan untuk mengonsumsi sisa input pada baris tersebut.

### Source Code Hasil Perbaikan

File: `Soal3.java`

**[📂 Buka Folder Soal 3](soal_03_debugging/)**

**[💻 Lihat Source Code Soal3.java](soal_03_debugging/Soal3.java)**

Program juga dilengkapi validasi tambahan agar umur harus lebih besar dari nol.

### Contoh Output

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 0
Umur harus lebih dari 0!
Masukkan umur: 21
Umur: 21
Input berhasil!
```

---

# 📝 Soal 4 — Penggunaan throw dan throws

### Pertanyaan

Membuat method:

```java
public static void tarikSaldo(int saldo, int jumlah) throws Exception
```

Ketentuan:

1. Jika jumlah penarikan kurang dari atau sama dengan nol, lempar Exception.
2. Jika jumlah penarikan melebihi saldo, lempar Exception.
3. Jika valid, tampilkan sisa saldo.
4. Panggil method dari `main()` menggunakan `try-catch`.

### Jawaban

File: `Soal4.java`

**[📂 Buka Folder Soal 4](soal_04_throw_throws/)**

**[💻 Lihat Source Code Soal4.java](soal_04_throw_throws/Soal4.java)**

### Penjelasan Method

```java
public static void tarikSaldo(int saldo, int jumlah) throws Exception {
```

Method tersebut memiliki dua parameter:

- `saldo`: jumlah saldo yang tersedia.
- `jumlah`: nominal penarikan yang diminta.

Keyword `throws Exception` menunjukkan bahwa method dapat meneruskan Exception kepada pemanggilnya.

### Validasi Jumlah Penarikan

```java
if (jumlah <= 0) {
    throw new Exception(
        "Jumlah penarikan harus lebih dari 0"
    );
}
```

Jika jumlah penarikan tidak lebih dari nol, program melontarkan Exception.

### Validasi Saldo

```java
if (jumlah > saldo) {
    throw new Exception(
        "Saldo tidak mencukupi"
    );
}
```

Jika jumlah penarikan lebih besar daripada saldo, transaksi ditolak.

### Menampilkan Sisa Saldo

```java
System.out.println(
    "Penarikan berhasil. Sisa saldo: " + (saldo - jumlah)
);
```

Jika seluruh validasi berhasil, program menampilkan sisa saldo setelah penarikan.

### Memanggil Method dengan Try-Catch

```java
try {
    tarikSaldo(saldo, jumlah);
} catch (Exception e) {
    System.out.println("Penarikan gagal!");
    System.out.println("Error: " + e.getMessage());
}
```

Blok `try-catch` digunakan untuk menangani Exception yang dilontarkan oleh method `tarikSaldo()`.

### Contoh Output

Pengujian menggunakan saldo Rp50.000 dan penarikan Rp100.000.

```text
Penarikan gagal!
Error: Saldo tidak mencukupi
```

### Perbedaan throw dan throws

| Keyword | Fungsi |
|---|---|
| `throw` | Melontarkan Exception |
| `throws` | Mendeklarasikan kemungkinan Exception pada method |

---

# 📝 Soal 5 — Multi-Catch, Loop, dan Finally

### Pertanyaan

Membuat program kalkulator pembagian yang meminta dua bilangan bulat dari pengguna.

Ketentuan:

1. Menangani input bukan angka menggunakan `InputMismatchException`.
2. Menangani pembagian dengan nol menggunakan `ArithmeticException`.
3. Menggunakan `while (true)` untuk mengulang input sampai berhasil.
4. Menggunakan Multi-Catch.
5. Menggunakan `finally` untuk menampilkan pesan pada setiap percobaan.

### Jawaban

File: `Soal5.java`

**[📂 Buka Folder Soal 5](soal_05_multicatch/)**

**[💻 Lihat Source Code Soal5.java](soal_05_multicatch/Soal5.java)**

### Penjelasan Program

**1. Menggunakan Scanner**

```java
Scanner input = new Scanner(System.in);
```

Scanner digunakan untuk membaca dua bilangan bulat dari pengguna.

**2. Menggunakan while (true)**

```java
while (true) {
    // Proses pembagian
}
```

Perulangan digunakan agar program dapat meminta input kembali apabila terjadi kesalahan.

**3. Menggunakan Multi-Catch**

```java
catch (InputMismatchException | ArithmeticException e) {
    // Penanganan Exception
}
```

Operator `|` digunakan untuk menangani kedua jenis Exception dalam satu blok `catch`.

**4. Menggunakan instanceof**

```java
if (e instanceof InputMismatchException) {
    // Penanganan input bukan angka
} else {
    // Penanganan pembagian dengan nol
}
```

`instanceof` digunakan untuk mengetahui jenis Exception yang sedang ditangani.

Dengan demikian, masing-masing kesalahan dapat menampilkan pesan yang berbeda.

**5. Membersihkan Input Scanner**

```java
input.nextLine();
```

Digunakan ketika terjadi `InputMismatchException` agar input yang salah tidak dibaca berulang kali.

**6. Menggunakan finally**

```java
finally {
    System.out.println(
        "--- Proses pengecekan selesai ---"
    );
}
```

Blok `finally` dijalankan pada setiap percobaan, baik ketika operasi berhasil maupun ketika terjadi Exception yang ditangani.

### Contoh Output

```text
=== KALKULATOR PEMBAGIAN ===
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Error: Pembagian dengan nol tidak diperbolehkan!
--- Proses pengecekan selesai ---

=== KALKULATOR PEMBAGIAN ===
Masukkan bilangan a: abc
Error: Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---

=== KALKULATOR PEMBAGIAN ===
Masukkan bilangan a: 20
Masukkan bilangan b: 4

=== HASIL PEMBAGIAN ===
Bilangan a : 20
Bilangan b : 4
Hasil      : 5
--- Proses pengecekan selesai ---

Program selesai.
```

**Catatan:** Pesan `finally` tetap ditampilkan pada percobaan terakhir yang berhasil. Setelah itu, `break` menghentikan perulangan.

---

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Periksa instalasi Java:

```powershell
java -version
javac -version
```

Pastikan terminal berada di root repository **Belajar Java**.

### 1. Menjalankan Soal 3

Kompilasi:

```powershell
javac -d out src/pertemuan_11/kuis/soal_03_debugging/Soal3.java
```

Jalankan:

```powershell
java -cp out pertemuan_11.kuis.soal_03_debugging.Soal3
```

### 2. Menjalankan Soal 4

Kompilasi:

```powershell
javac -d out src/pertemuan_11/kuis/soal_04_throw_throws/Soal4.java
```

Jalankan:

```powershell
java -cp out pertemuan_11.kuis.soal_04_throw_throws.Soal4
```

### 3. Menjalankan Soal 5

Kompilasi:

```powershell
javac -d out src/pertemuan_11/kuis/soal_05_multicatch/Soal5.java
```

Jalankan:

```powershell
java -cp out pertemuan_11.kuis.soal_05_multicatch.Soal5
```

---

## 🧠 Ringkasan Konsep yang Digunakan

| Konsep | Soal |
|---|---|
| `try-catch-finally` | 1 |
| `ArrayIndexOutOfBoundsException` | 1 |
| `ArithmeticException` | 2 |
| `NullPointerException` | 2 |
| `NumberFormatException` | 2 |
| `InputMismatchException` | 3 dan 5 |
| Urutan blok `catch` | 3 |
| `throw` dan `throws` | 4 |
| Multi-Catch | 5 |
| `while (true)` | 3 dan 5 |
| `finally` | 1 dan 5 |

## 📝 Kesimpulan

Latihan Pertemuan 11 menguji pemahaman mahasiswa mengenai Exception Handling melalui berbagai bentuk permasalahan dalam pemrograman Java.

Melalui lima soal, mahasiswa mempelajari bagaimana Exception terjadi, bagaimana kesalahan dapat ditangani, bagaimana menemukan bug pada program, serta bagaimana membuat validasi menggunakan `throw` dan `throws`.

Latihan ini juga menggabungkan penggunaan Multi-Catch, perulangan, Scanner, dan `finally` dalam sebuah program sederhana.

Dengan menyelesaikan latihan ini, mahasiswa diharapkan dapat menerapkan Exception Handling secara lebih terstruktur ketika mengembangkan aplikasi Java.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling — Latihan

**Language:** Java