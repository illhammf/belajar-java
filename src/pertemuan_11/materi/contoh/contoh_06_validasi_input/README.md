# Demo Validasi Input — Exception Handling

## Deskripsi

Contoh program ini merupakan implementasi materi **Exception Handling** pada Pertemuan 11 mata kuliah Object-Oriented Programming menggunakan bahasa pemrograman Java.

Program mendemonstrasikan proses validasi input menggunakan kombinasi `try-catch`, `throw`, dan perulangan `while`.

Studi kasus yang digunakan adalah program untuk membaca bilangan positif. Pengguna diminta memasukkan sebuah bilangan bulat yang harus lebih besar dari nol.

Apabila input bukan angka, program menangani `NumberFormatException`. Apabila bilangan bernilai nol atau negatif, program melontarkan `IllegalArgumentException`.

Program akan meminta pengguna memasukkan data kembali sampai ditemukan nilai yang valid.

## 🎯 Tujuan Pembelajaran

1. Memahami proses validasi input dalam Java.
2. Mengimplementasikan Exception Handling untuk memeriksa input pengguna.
3. Memahami penggunaan `NumberFormatException`.
4. Memahami penggunaan `IllegalArgumentException`.
5. Menggunakan keyword `throw` untuk melontarkan Exception.
6. Menggunakan blok `try-catch` untuk menangani kesalahan.
7. Menggunakan `while (true)` untuk mengulang proses input.
8. Memahami penggunaan `return` untuk mengembalikan nilai dari method.
9. Menggabungkan beberapa konsep Exception Handling dalam satu program.

## 📂 Struktur Folder

```text
contoh_06_validasi_input/
│
├── DemoValidasiInput.java
└── README.md
```

## 💻 Studi Kasus

Program membaca sebuah bilangan positif dari pengguna.

Ketentuan input:

| Input | Hasil |
|---|---|
| Bilangan positif | Diterima |
| Bilangan nol | Ditolak |
| Bilangan negatif | Ditolak |
| Teks atau karakter nonangka | Ditolak |
| Bilangan positif setelah percobaan ulang | Diterima |

Program menggunakan dua jenis Exception:

| Exception | Fungsi |
|---|---|
| `NumberFormatException` | Menangani input yang tidak dapat dikonversi menjadi integer |
| `IllegalArgumentException` | Menangani nilai yang tidak sesuai aturan validasi |

## 🔍 Penjelasan Program

### 1. Import Scanner

```java
import java.util.Scanner;
```

Scanner digunakan untuk menerima input pengguna melalui terminal.

### 2. Membuat Method bacaBilanganPositif()

```java
static int bacaBilanganPositif(Scanner input) {
    // Proses validasi
}
```

Method ini digunakan untuk membaca dan memvalidasi bilangan positif.

Penjelasan:

- `static`: Method dapat dipanggil tanpa membuat objek dari class.
- `int`: Method mengembalikan nilai bertipe integer.
- `bacaBilanganPositif`: Nama method.
- `Scanner input`: Parameter untuk menerima objek Scanner.

### 3. Menggunakan while (true)

```java
while (true) {
    // Proses input dan validasi
}
```

Perulangan `while (true)` digunakan agar program dapat meminta input kembali apabila pengguna memasukkan nilai yang tidak valid.

Perulangan akan berhenti ketika method berhasil mengembalikan nilai menggunakan `return`.

### 4. Mengonversi Input Menjadi Integer

```java
int bilangan = Integer.parseInt(input.nextLine());
```

`nextLine()` membaca input pengguna dalam bentuk String.

Kemudian `Integer.parseInt()` mengonversi String tersebut menjadi bilangan bulat.

Jika pengguna memasukkan teks seperti `abc`, Java menghasilkan `NumberFormatException`.

### 5. Melakukan Validasi dengan if

```java
if (bilangan <= 0) {
    throw new IllegalArgumentException(
        "Bilangan harus lebih besar dari 0!"
    );
}
```

Percabangan `if` digunakan untuk memeriksa apakah bilangan memenuhi aturan yang telah ditentukan.

Jika bilangan kurang dari atau sama dengan nol, program melontarkan `IllegalArgumentException`.

### 6. Menangani NumberFormatException

```java
catch (NumberFormatException e) {
    System.out.println(
        "Error: Input harus berupa bilangan bulat!"
    );
}
```

Exception ini terjadi ketika input tidak dapat dikonversi menjadi integer.

Contohnya:

```text
abc
```

Program menangkap kesalahan tersebut dan meminta pengguna memasukkan data kembali.

### 7. Menangani IllegalArgumentException

```java
catch (IllegalArgumentException e) {
    System.out.println(
        "Error: " + e.getMessage()
    );
}
```

Exception ini digunakan ketika nilai yang dimasukkan tidak memenuhi aturan validasi.

Method `getMessage()` digunakan untuk mengambil pesan yang diberikan ketika Exception dilontarkan.

### 8. Menggunakan return

```java
return bilangan;
```

`return` digunakan untuk mengembalikan nilai dari method `bacaBilanganPositif()` kepada pemanggilnya.

Jika nilai sudah valid, method mengembalikan bilangan tersebut dan menghentikan perulangan.

### 9. Memanggil Method dari main()

```java
int bilangan = bacaBilanganPositif(input);
```

Method `bacaBilanganPositif()` dipanggil dari method `main()`.

Nilai yang dikembalikan kemudian disimpan ke variabel `bilangan`.

### 10. Menutup Scanner

```java
input.close();
```

Method `close()` digunakan untuk menutup Scanner setelah proses input selesai.

## 🧠 Konsep Exception Handling

| Konsep | Implementasi |
|---|---|
| Exception Handling | Menangani kesalahan input |
| `try` | Menjalankan proses input dan validasi |
| `catch` | Menangani Exception |
| `NumberFormatException` | Menangani input bukan angka |
| `IllegalArgumentException` | Menangani nilai yang tidak valid |
| `throw` | Melontarkan Exception secara sengaja |
| `getMessage()` | Mengambil pesan Exception |
| `while (true)` | Mengulang proses input |
| `if` | Memeriksa kondisi validasi |
| `return` | Mengembalikan nilai dari method |
| `Scanner` | Membaca input pengguna |

## 🔄 Alur Program

1. Program dimulai melalui method `main()`.
2. Program membuat objek Scanner.
3. Program menampilkan judul aplikasi.
4. Method `bacaBilanganPositif()` dipanggil.
5. Program meminta pengguna memasukkan bilangan.
6. Input dikonversi menjadi integer.
7. Program memeriksa apakah bilangan lebih besar dari nol.
8. Jika input bukan angka, `NumberFormatException` ditangani.
9. Jika bilangan nol atau negatif, `IllegalArgumentException` dilontarkan dan ditangani.
10. Program meminta pengguna memasukkan data kembali.
11. Jika bilangan valid, method mengembalikan nilainya menggunakan `return`.
12. Program menampilkan hasil validasi.
13. Scanner ditutup.

## 🖥️ Output Program

### Pengujian 1 — Bilangan Positif

```text
Masukkan bilangan positif: 25

=== HASIL VALIDASI ===
Bilangan yang dimasukkan: 25
Status: Input valid!
```

### Pengujian 2 — Bilangan Nol

```text
Masukkan bilangan positif: 0
Error: Bilangan harus lebih besar dari 0!
Silakan coba kembali.

Masukkan bilangan positif: 10

=== HASIL VALIDASI ===
Bilangan yang dimasukkan: 10
Status: Input valid!
```

### Pengujian 3 — Bilangan Negatif

```text
Masukkan bilangan positif: -5
Error: Bilangan harus lebih besar dari 0!
Silakan coba kembali.

Masukkan bilangan positif: 8

=== HASIL VALIDASI ===
Bilangan yang dimasukkan: 8
Status: Input valid!
```

### Pengujian 4 — Input Bukan Angka

```text
Masukkan bilangan positif: abc
Error: Input harus berupa bilangan bulat!
Silakan coba kembali.

Masukkan bilangan positif: 15

=== HASIL VALIDASI ===
Bilangan yang dimasukkan: 15
Status: Input valid!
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
javac -d out src/pertemuan_11/materi/contoh/contoh_06_validasi_input/DemoValidasiInput.java
```

### 2. Menjalankan Program

```bash
java -cp out pertemuan_11.materi.contoh.contoh_06_validasi_input.DemoValidasiInput
```

## 📝 Kesimpulan

Program Demo Validasi Input menunjukkan bagaimana Exception Handling dapat digunakan untuk memeriksa dan memastikan data yang dimasukkan pengguna sesuai dengan aturan program.

Melalui kombinasi `try-catch`, `throw`, dan `while (true)`, program dapat menangani kesalahan format input maupun nilai yang tidak valid.

Penggunaan method `bacaBilanganPositif()` juga menunjukkan bagaimana proses validasi dapat dipisahkan ke dalam method tersendiri agar kode lebih terstruktur dan mudah digunakan kembali.

Dengan memahami konsep ini, mahasiswa dapat mengembangkan program Java yang lebih aman, terkontrol, dan mampu menangani berbagai kondisi input yang tidak sesuai.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Meeting:** Pertemuan 11

**Topic:** Exception Handling — Validasi Input

**Language:** Java