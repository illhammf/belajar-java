# Demo Exception Catch — Exception Handling

## Deskripsi

Contoh program ini merupakan implementasi materi **Exception Handling** pada Pertemuan 11 mata kuliah Object-Oriented Programming menggunakan bahasa pemrograman Java.

Program mendemonstrasikan penggunaan class `Exception` pada blok `catch` untuk menangani berbagai jenis kesalahan yang mungkin terjadi ketika program dijalankan.

Studi kasus yang digunakan adalah program pengambilan data mahasiswa berdasarkan indeks array.

Pengguna diminta memasukkan indeks mahasiswa, kemudian program menampilkan nama berdasarkan indeks tersebut. Apabila terjadi kesalahan, program akan menangkap Exception dan menampilkan informasi mengenai jenis serta pesan kesalahannya.

## 🎯 Tujuan Pembelajaran

1. Memahami penggunaan class `Exception` dalam blok `catch`.
2. Memahami hubungan superclass dan subclass pada Exception.
3. Menangani berbagai jenis Exception menggunakan satu blok `catch`.
4. Memahami penggunaan `getMessage()`.
5. Memahami penggunaan `getClass().getSimpleName()`.
6. Mengetahui perbedaan penanganan Exception spesifik dan Exception umum.
7. Memahami pentingnya urutan blok `catch`.

## 📂 Struktur Folder

```text
contoh_03_exception_catch/
│
├── DemoExceptionCatch.java
└── README.md
```

## 💻 Studi Kasus

Program pengambilan data mahasiswa berdasarkan indeks array.

Pengguna memasukkan angka yang akan digunakan sebagai indeks untuk mengakses nama mahasiswa.

Program menangani dua kemungkinan kesalahan:

| Kondisi | Exception | Penjelasan |
|---|---|---|
| Input bukan angka | `NumberFormatException` | Input tidak dapat dikonversi menjadi integer |
| Indeks tidak tersedia | `ArrayIndexOutOfBoundsException` | Indeks berada di luar batas array |
| Indeks valid | Tidak ada Exception | Data mahasiswa berhasil ditampilkan |

## 🔍 Penjelasan Program

### 1. Membuat Array Mahasiswa

```java
String[] mahasiswa = {
    "Ilham",
    "Adelia",
    "Dafa",
    "Angga",
    "Muhammad"
};
```

Array digunakan untuk menyimpan beberapa nama mahasiswa dalam satu variabel.

Setiap elemen memiliki indeks yang dimulai dari angka 0.

### 2. Menggunakan Blok Try

```java
try {
    System.out.print("\nMasukkan indeks mahasiswa: ");
    int index = Integer.parseInt(input.nextLine());

    System.out.println("Nama: " + mahasiswa[index]);
}
```

Blok `try` digunakan untuk menempatkan pernyataan yang berpotensi menghasilkan Exception.

Pada program ini, terdapat dua operasi yang dapat menghasilkan kesalahan:

- `Integer.parseInt()` dapat menghasilkan `NumberFormatException`.
- `mahasiswa[index]` dapat menghasilkan `ArrayIndexOutOfBoundsException`.

### 3. Menggunakan Catch (Exception e)

```java
catch (Exception e) {
    System.out.println("Terjadi kesalahan!");
}
```

`Exception` merupakan superclass dari berbagai jenis Exception yang dapat terjadi selama program dijalankan.

Dengan menggunakan `catch (Exception e)`, program dapat menangani beberapa jenis Exception turunan tanpa harus membuat blok `catch` secara terpisah.

### 4. Menggunakan getClass().getSimpleName()

```java
e.getClass().getSimpleName()
```

Method ini digunakan untuk memperoleh nama class dari Exception yang sedang ditangani.

Contohnya:

```text
NumberFormatException
```

atau:

```text
ArrayIndexOutOfBoundsException
```

### 5. Menggunakan getMessage()

```java
e.getMessage()
```

Method `getMessage()` digunakan untuk mendapatkan pesan yang menjelaskan penyebab terjadinya Exception.

Pesan tersebut dapat membantu mengetahui kesalahan yang terjadi selama program berjalan.

## 🧠 Konsep Exception Handling

| Konsep | Implementasi |
|---|---|
| Exception Handling | Menangani kesalahan ketika program berjalan |
| `try` | Menempatkan operasi yang berpotensi menghasilkan Exception |
| `catch` | Menangkap dan menangani Exception |
| `Exception` | Superclass dari berbagai jenis Exception |
| `NumberFormatException` | Kesalahan konversi String menjadi angka |
| `ArrayIndexOutOfBoundsException` | Kesalahan akses indeks array |
| `getMessage()` | Mengambil pesan Exception |
| `getClass()` | Mengambil informasi class dari objek Exception |
| `getSimpleName()` | Mengambil nama sederhana class Exception |

## 🔄 Perbedaan Exception Spesifik dan Exception Umum

### Exception Spesifik

```java
catch (NumberFormatException e) {
    System.out.println("Input harus berupa angka!");
}
```

Blok ini hanya menangani jenis Exception tertentu.

Penggunaan Exception spesifik cocok ketika setiap jenis kesalahan membutuhkan penanganan yang berbeda.

### Exception Umum

```java
catch (Exception e) {
    System.out.println("Terjadi kesalahan!");
}
```

Blok ini dapat menangani berbagai jenis Exception turunan dari `Exception`.

Penggunaan Exception umum cocok ketika beberapa jenis kesalahan membutuhkan penanganan yang sama.

### Urutan Blok Catch

Apabila menggunakan beberapa blok `catch`, Exception yang lebih spesifik harus ditulis sebelum Exception yang lebih umum.

Contoh:

```java
try {
    // Operasi program
} catch (NumberFormatException e) {
    System.out.println("Input bukan angka!");
} catch (Exception e) {
    System.out.println("Terjadi kesalahan lainnya!");
}
```

`NumberFormatException` harus ditulis terlebih dahulu karena merupakan turunan dari `Exception`.

## 🔄 Alur Program

1. Program dimulai melalui method `main()`.
2. Program membuat objek Scanner.
3. Program membuat array berisi nama mahasiswa.
4. Program menampilkan seluruh data mahasiswa.
5. Program meminta pengguna memasukkan indeks.
6. Program mengonversi input menjadi integer.
7. Program mencoba mengakses data berdasarkan indeks.
8. Jika terjadi kesalahan, Exception ditangkap oleh `catch (Exception e)`.
9. Program menampilkan jenis Exception dan pesan kesalahan.
10. Program menampilkan pesan selesai.
11. Scanner ditutup.

## 🖥️ Output Program

### Pengujian 1 — Indeks Valid

```text
Masukkan indeks mahasiswa: 2

=== DATA MAHASISWA ===
Nama: Dafa

Program selesai.
```

### Pengujian 2 — Indeks Tidak Valid

```text
Masukkan indeks mahasiswa: 8

Terjadi kesalahan!
Jenis Exception: ArrayIndexOutOfBoundsException
Pesan Exception: Index 8 out of bounds for length 5

Program selesai.
```

### Pengujian 3 — Input Bukan Angka

```text
Masukkan indeks mahasiswa: abc

Terjadi kesalahan!
Jenis Exception: NumberFormatException
Pesan Exception: For input string: "abc"

Program selesai.
```

**Catatan:** Pesan Exception aktual dapat berbeda bergantung versi Java.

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
javac -d out src/pertemuan_11/materi/contoh/contoh_03_exception_catch/DemoExceptionCatch.java
```

### 2. Menjalankan Program

```bash
java -cp out pertemuan_11.materi.contoh.contoh_03_exception_catch.DemoExceptionCatch
```

## 📝 Kesimpulan

Penggunaan class `Exception` pada blok `catch` memungkinkan program menangani berbagai jenis Exception melalui satu mekanisme penanganan umum.

Pada contoh ini, `NumberFormatException` dan `ArrayIndexOutOfBoundsException` dapat ditangani menggunakan `catch (Exception e)`.

Selain itu, penggunaan `getMessage()` dan `getClass().getSimpleName()` membantu program menampilkan informasi mengenai kesalahan yang terjadi.

Pemahaman mengenai Exception spesifik dan Exception umum juga penting agar penanganan kesalahan dapat disusun dengan tepat, termasuk memperhatikan urutan blok `catch`.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling — Exception Catch

**Language:** Java