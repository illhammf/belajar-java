# Demo Multi-Catch — Exception Handling

## Deskripsi

Contoh program ini merupakan implementasi materi **Multi-Catch** pada Pertemuan 11 mata kuliah Object-Oriented Programming menggunakan bahasa pemrograman Java.

Multi-Catch merupakan fitur Java yang memungkinkan beberapa jenis Exception ditangani menggunakan satu blok `catch` dengan operator `|`.

Pada contoh ini, program menggunakan studi kasus kalkulator pembagian sederhana. Pengguna diminta memasukkan dua bilangan, kemudian program melakukan operasi pembagian.

Program menangani dua kemungkinan kesalahan, yaitu `NumberFormatException` ketika input tidak dapat dikonversi menjadi angka dan `ArithmeticException` ketika terjadi pembagian dengan nol.

## 🎯 Tujuan Pembelajaran

1. Memahami konsep Multi-Catch dalam Java.
2. Memahami penggunaan operator `|` pada blok `catch`.
3. Menangani beberapa jenis Exception menggunakan satu blok `catch`.
4. Memahami `NumberFormatException`.
5. Memahami `ArithmeticException`.
6. Menggunakan `getMessage()` untuk memperoleh pesan Exception.
7. Memahami perbedaan beberapa blok `catch` dan Multi-Catch.

## 📂 Struktur Folder

```text
contoh_02_multi_catch/
│
├── DemoMultiCatch.java
└── README.md
```

## 💻 Studi Kasus

Program kalkulator pembagian sederhana yang menerima dua bilangan dari pengguna.

Program melakukan operasi:

**Hasil = Angka Pertama / Angka Kedua**

Kemungkinan kondisi yang terjadi:

| Kondisi | Exception | Penjelasan |
|---|---|---|
| Input bukan angka | `NumberFormatException` | String tidak dapat dikonversi menjadi integer |
| Pembagi bernilai nol | `ArithmeticException` | Operasi pembagian bilangan bulat dengan nol tidak diperbolehkan |
| Input valid | Tidak ada Exception | Perhitungan berhasil dilakukan |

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

Objek Scanner digunakan untuk membaca angka pertama dan angka kedua yang dimasukkan pengguna.

### 3. Mengubah String Menjadi Integer

```java
int angkaPertama = Integer.parseInt(input.nextLine());
int angkaKedua = Integer.parseInt(input.nextLine());
```

`nextLine()` membaca input dalam bentuk String.

Kemudian `Integer.parseInt()` mengonversi String tersebut menjadi bilangan bulat.

Apabila input tidak dapat dikonversi, Java akan menghasilkan `NumberFormatException`.

### 4. Melakukan Operasi Pembagian

```java
int hasil = angkaPertama / angkaKedua;
```

Operasi ini digunakan untuk membagi angka pertama dengan angka kedua.

Apabila angka kedua bernilai nol, Java akan menghasilkan `ArithmeticException`.

### 5. Implementasi Multi-Catch

```java
catch (NumberFormatException | ArithmeticException e) {

    System.out.println("Terjadi kesalahan!");

    System.out.println("Pesan: " + e.getMessage());

    System.out.println(
        "Pastikan input berupa angka dan pembagi tidak boleh nol."
    );
}
```

Bagian ini merupakan implementasi utama Multi-Catch.

Operator `|` digunakan untuk menggabungkan beberapa jenis Exception dalam satu blok `catch`.

Dengan demikian, satu blok penanganan dapat digunakan untuk menangani:

- `NumberFormatException`
- `ArithmeticException`

### 6. Penggunaan getMessage()

```java
e.getMessage()
```

Method `getMessage()` digunakan untuk memperoleh pesan yang menjelaskan penyebab Exception.

Contoh:

```text
/ by zero
```

Pesan tersebut menunjukkan bahwa program mengalami pembagian dengan nol.

Pesan aktual dapat berbeda bergantung pada jenis Exception dan versi Java.

### 7. Menutup Scanner

```java
input.close();
```

Method `close()` digunakan untuk menutup Scanner setelah proses input selesai.

## 🧠 Konsep Exception Handling

| Konsep | Implementasi |
|---|---|
| Exception Handling | Menangani kesalahan ketika program berjalan |
| `try` | Menempatkan operasi yang berpotensi menghasilkan Exception |
| `catch` | Menangkap dan menangani Exception |
| Multi-Catch | Menangani beberapa Exception dalam satu blok |
| `\|` | Operator pemisah jenis Exception dalam Multi-Catch |
| `NumberFormatException` | Menangani kegagalan konversi String ke integer |
| `ArithmeticException` | Menangani kesalahan operasi aritmatika |
| `getMessage()` | Mengambil pesan Exception |
| `Scanner` | Menerima input pengguna |

## 🔄 Perbedaan Multi-Catch dan Multiple Catch

### Multiple Catch

Menggunakan beberapa blok `catch` secara terpisah.

```java
try {
    // Operasi program
} catch (NumberFormatException e) {
    System.out.println("Input bukan angka!");
} catch (ArithmeticException e) {
    System.out.println("Operasi aritmatika tidak valid!");
}
```

### Multi-Catch

Menggunakan satu blok `catch` untuk beberapa jenis Exception.

```java
try {
    // Operasi program
} catch (NumberFormatException | ArithmeticException e) {
    System.out.println("Terjadi kesalahan!");
}
```

Perbedaannya terletak pada cara penanganan Exception.

Multiple Catch digunakan ketika setiap jenis Exception membutuhkan penanganan berbeda, sedangkan Multi-Catch cocok ketika beberapa jenis Exception membutuhkan penanganan yang sama.

**Catatan:** Jenis Exception yang digabungkan dalam Multi-Catch tidak boleh memiliki hubungan pewarisan superclass-subclass.

## 🔄 Alur Program

1. Program dimulai melalui method `main()`.
2. Program membuat objek Scanner.
3. Program menampilkan judul aplikasi.
4. Program meminta pengguna memasukkan angka pertama.
5. Program meminta pengguna memasukkan angka kedua.
6. Program mengonversi input menjadi integer.
7. Program melakukan operasi pembagian.
8. Jika input bukan angka, `NumberFormatException` ditangani.
9. Jika terjadi pembagian dengan nol, `ArithmeticException` ditangani.
10. Jika tidak terjadi Exception, program menampilkan hasil perhitungan.
11. Program menampilkan pesan selesai.
12. Scanner ditutup.

## 🖥️ Output Program

### Pengujian 1 — Input Valid

```text
Masukkan angka pertama: 20
Masukkan angka kedua: 4

=== HASIL PERHITUNGAN ===
Angka pertama : 20
Angka kedua   : 4
Hasil         : 5

Program selesai.
```

### Pengujian 2 — Input Bukan Angka

```text
Masukkan angka pertama: abc

Terjadi kesalahan!
Pesan: For input string: "abc"
Pastikan input berupa angka dan pembagi tidak boleh nol.

Program selesai.
```

### Pengujian 3 — Pembagian dengan Nol

```text
Masukkan angka pertama: 20
Masukkan angka kedua: 0

Terjadi kesalahan!
Pesan: / by zero
Pastikan input berupa angka dan pembagi tidak boleh nol.

Program selesai.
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
javac -d out src/pertemuan_11/materi/contoh/contoh_02_multi_catch/DemoMultiCatch.java
```

### 2. Menjalankan Program

```bash
java -cp out pertemuan_11.materi.contoh.contoh_02_multi_catch.DemoMultiCatch
```

## 📝 Kesimpulan

Multi-Catch merupakan fitur Exception Handling pada Java yang memungkinkan beberapa jenis Exception ditangani menggunakan satu blok `catch`.

Melalui operator `|`, program dapat menangani beberapa Exception yang membutuhkan tindakan penanganan sama tanpa harus menuliskan blok `catch` secara terpisah.

Pada contoh ini, `NumberFormatException` dan `ArithmeticException` ditangani menggunakan satu blok Multi-Catch.

Dengan memahami konsep ini, struktur penanganan kesalahan dalam program Java dapat ditulis secara lebih ringkas dan terorganisasi.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling — Multi-Catch

**Language:** Java