# Pertemuan 03 — Control Statement

## 📚 Deskripsi

Pada pertemuan ketiga, pembelajaran Java berfokus pada **Control Statement** atau pernyataan pengendali alur program.

Control Statement digunakan untuk menentukan statement yang akan dieksekusi berdasarkan kondisi tertentu.

Pada pertemuan ini dipelajari dua kelompok Control Statement:

| Kelompok | Kegunaan | Bentuk |
|---|---|---|
| Percabangan | Memilih statement yang dijalankan | `if`, `if-else`, `if-else if-else`, `switch` |
| Perulangan | Menjalankan statement berulang kali | `for`, `while`, `do-while` |

Selain itu, dipelajari juga `break`, `continue`, dan `return` untuk mengubah alur program.

> **Catatan:** slide Pertemuan 03 hanya membahas percabangan. Materi perulangan ditambahkan di sini karena dipakai pada contoh program mulai Pertemuan 07.

---

## 🎯 Tujuan Pembelajaran

Setelah mempelajari materi ini, mahasiswa diharapkan mampu:

- Memahami konsep Control Statement dalam Java.
- Memahami percabangan menggunakan `if`.
- Menggunakan `if-else` untuk dua kondisi.
- Menggunakan `if-else if-else` untuk beberapa kondisi.
- Menggunakan `switch` untuk beberapa pilihan berdasarkan nilai.
- Memahami penggunaan `break` pada `switch`.
- Menggunakan `for`, `while`, dan `do-while` untuk menjalankan statement berulang kali.
- Memilih jenis perulangan yang sesuai dengan kebutuhan program.
- Menggunakan `break` dan `continue` di dalam perulangan.
- Mengimplementasikan Control Statement ke dalam program Java.

---

# 1. Control Statement

Control Statement merupakan mekanisme untuk mengendalikan jalannya alur program berdasarkan kondisi tertentu.

Secara sederhana:

```text
Program
   ↓
Kondisi
   ↓
┌───────────────┐
│ Kondisi benar │
│ atau salah?   │
└───────────────┘
   ↓
Menentukan statement
yang akan dijalankan
```

Dalam materi ini, percabangan dilakukan menggunakan:

```text
if - else
switch - break
```

Sementara itu, perulangan dilakukan menggunakan:

```text
for
while
do - while
```

---

# 2. `if` Statement

`if` digunakan ketika program hanya membutuhkan satu kondisi.

Bentuk dasar:

```java
if (kondisi) {
    statement;
}
```

Contoh:

```java
int nilai = 80;

if (nilai >= 75) {
    System.out.println("Lulus");
}
```

Jika kondisi:

```java
nilai >= 75
```

bernilai `true`, maka statement di dalam `if` akan dijalankan.

---

## 2.1 `if` dengan Beberapa Statement

Jika terdapat lebih dari satu statement, gunakan `{}`.

```java
if (nilai >= 75) {

    System.out.println("Nilai memenuhi syarat.");
    System.out.println("Mahasiswa dinyatakan lulus.");

}
```

---

# 3. `if-else`

`if-else` digunakan ketika terdapat dua kemungkinan kondisi.

Bentuk dasar:

```java
if (kondisi) {

    // Statement jika kondisi benar

} else {

    // Statement jika kondisi salah

}
```

Contoh:

```java
int nilai = 60;

if (nilai >= 75) {

    System.out.println("Lulus");

} else {

    System.out.println("Tidak Lulus");

}
```

Output:

```text
Tidak Lulus
```

---

# 4. `if-else if-else`

Jika terdapat tiga kondisi atau lebih, kita dapat menggunakan `else if`.

Bentuk dasar:

```java
if (kondisi1) {

    statement;

} else if (kondisi2) {

    statement;

} else {

    statement;

}
```

Contoh:

```java
int nilai = 85;

if (nilai >= 90) {

    System.out.println("A");

} else if (nilai >= 80) {

    System.out.println("B");

} else if (nilai >= 70) {

    System.out.println("C");

} else {

    System.out.println("D");

}
```

Output:

```text
B
```

Program akan mengevaluasi kondisi dari atas ke bawah.

---

# 5. `switch`

Selain `if`, percabangan dengan beberapa pilihan dapat dibuat menggunakan `switch`.

Bentuk dasar:

```java
switch (ekspresi) {

    case nilai1:
        statement;
        break;

    case nilai2:
        statement;
        break;

    default:
        statement;
}
```

Contoh:

```java
int kodeHari = 1;

switch (kodeHari) {

    case 0:
        System.out.println("Minggu");
        break;

    case 1:
        System.out.println("Senin");
        break;

    case 2:
        System.out.println("Selasa");
        break;

    default:
        System.out.println("Kode tidak valid");
}
```

Output:

```text
Senin
```

---

# 6. `break`

`break` digunakan untuk menghentikan eksekusi pada `switch`.

Contoh:

```java
switch (kode) {

    case 1:
        System.out.println("Pilihan 1");
        break;

    case 2:
        System.out.println("Pilihan 2");
        break;

}
```

Jika `break` tidak digunakan, program dapat melanjutkan eksekusi ke `case` berikutnya.

`break` juga dapat menghentikan perulangan. Penggunaannya dijelaskan di [bagian 12](#12-break-dan-continue-pada-perulangan).

---

# 7. `return`

`return` digunakan untuk mengembalikan nilai dari sebuah method atau menghentikan eksekusi method.

Contoh:

```java
static int tambah(int a, int b) {

    return a + b;

}
```

Method tersebut mengembalikan hasil:

```java
a + b
```

yang bertipe `int`.

---

# 8. Perulangan

Perulangan atau **loop** menjalankan statement yang sama berulang kali selama kondisinya bernilai `true`.

Tanpa perulangan, menampilkan lima baris memerlukan lima statement:

```java
System.out.println("Perulangan ke-1");
System.out.println("Perulangan ke-2");
System.out.println("Perulangan ke-3");
System.out.println("Perulangan ke-4");
System.out.println("Perulangan ke-5");
```

Dengan perulangan, statement tersebut cukup ditulis satu kali:

```java
for (int i = 1; i <= 5; i++) {
    System.out.println("Perulangan ke-" + i);
}
```

Setiap perulangan memerlukan tiga hal:

1. **Nilai awal**, yaitu dari mana hitungan dimulai.
2. **Kondisi**, yaitu sampai kapan perulangan dijalankan.
3. **Perubahan nilai**, agar kondisinya suatu saat menjadi `false`.

---

# 9. `for`

`for` digunakan ketika **jumlah perulangannya sudah diketahui**.

Bentuk dasar:

```java
for (nilai awal; kondisi; perubahan nilai) {
    statement;
}
```

Contoh:

```java
for (int i = 1; i <= 3; i++) {
    System.out.println(i);
}
```

Urutan jalannya program:

| Putaran | Nilai `i` | `i <= 3` | Yang terjadi |
|---:|---:|---|---|
| 1 | 1 | `true` | Mencetak 1, lalu `i` menjadi 2 |
| 2 | 2 | `true` | Mencetak 2, lalu `i` menjadi 3 |
| 3 | 3 | `true` | Mencetak 3, lalu `i` menjadi 4 |
| - | 4 | `false` | Perulangan berhenti |

`i++` berarti nilai `i` ditambah 1. Untuk menghitung mundur, gunakan `i--`.

## 9.1 Menjumlahkan Nilai

Perulangan sering dipakai untuk menjumlahkan nilai. Variabel penampungnya dibuat **di luar** perulangan agar tidak kembali ke 0 pada setiap putaran.

```java
int total = 0;

for (int i = 1; i <= 10; i++) {

    // Hanya bilangan genap yang dijumlahkan
    if (i % 2 == 0) {
        total = total + i;
        System.out.println("Ditambah " + i + ", total = " + total);
    }
}
```

Output:

```text
Ditambah 2, total = 2
Ditambah 4, total = 6
Ditambah 6, total = 12
Ditambah 8, total = 20
Ditambah 10, total = 30
```

Contoh ini juga menunjukkan bahwa percabangan dapat ditulis di dalam perulangan.

---

# 10. `while`

`while` digunakan ketika **jumlah perulangannya belum diketahui**, tetapi kondisi berhentinya diketahui.

Bentuk dasar:

```java
while (kondisi) {
    statement;
}
```

Contoh: menabung Rp30.000 setiap minggu sampai mencapai Rp100.000.

```java
int target = 100000;
int tabungan = 0;
int minggu = 0;

// Jumlah minggunya belum diketahui, sehingga memakai while
while (tabungan < target) {
    minggu++;
    tabungan = tabungan + 30000;
    System.out.println("Minggu " + minggu + ": Rp" + tabungan);
}
```

Output:

```text
Minggu 1: Rp30000
Minggu 2: Rp60000
Minggu 3: Rp90000
Minggu 4: Rp120000
```

Kondisi diperiksa **sebelum** setiap putaran. Jika sejak awal bernilai `false`, statement di dalamnya tidak dijalankan sama sekali.

---

# 11. `do-while`

`do-while` mirip dengan `while`, tetapi kondisinya diperiksa **setelah** statement dijalankan. Akibatnya, statement dijalankan minimal satu kali.

Bentuk dasar:

```java
do {
    statement;
} while (kondisi);
```

Perhatikan tanda titik koma setelah `while (kondisi)`.

`do-while` cocok untuk meminta input, karena pertanyaannya harus muncul setidaknya satu kali:

```java
do {
    System.out.print("Masukkan nilai (0-100): ");
    nilai = ctk.nextInt();

    if (nilai < 0 || nilai > 100) {
        System.out.println("Nilai tidak valid, coba lagi.");
    }

} while (nilai < 0 || nilai > 100);
```

Contoh hasil ketika pengguna memasukkan `120`, lalu `85`:

```text
Masukkan nilai (0-100): 120
Nilai tidak valid, coba lagi.
Masukkan nilai (0-100): 85
Nilai yang disimpan: 85
```

---

# 12. `break` dan `continue` pada Perulangan

| Keyword | Kegunaan |
|---|---|
| `break` | Menghentikan seluruh perulangan |
| `continue` | Melewati sisa putaran saat ini, lalu lanjut ke putaran berikutnya |

Contoh:

```java
for (int i = 1; i <= 10; i++) {

    // continue melewati sisa putaran ini, lalu lanjut ke i berikutnya
    if (i == 3) {
        continue;
    }

    // break menghentikan seluruh perulangan
    if (i == 6) {
        break;
    }

    System.out.println("Nilai i: " + i);
}
```

Output:

```text
Nilai i: 1
Nilai i: 2
Nilai i: 4
Nilai i: 5
```

Angka 3 dilewati oleh `continue`. Angka 6 dan seterusnya tidak dicetak karena perulangan dihentikan oleh `break`.

---

# 13. Perulangan Bersarang

Perulangan dapat ditulis di dalam perulangan lain. Setiap satu putaran perulangan luar, perulangan dalam dijalankan sampai selesai.

```java
// Perulangan luar menentukan nomor baris
for (int baris = 1; baris <= 4; baris++) {

    // Perulangan dalam mencetak bintang sebanyak nomor barisnya
    for (int kolom = 1; kolom <= baris; kolom++) {
        System.out.print("* ");
    }

    // Pindah ke baris baru setelah semua bintang dicetak
    System.out.println();
}
```

Output:

```text
*
* *
* * *
* * * *
```

---

# 14. Memilih Jenis Perulangan

| Jenis | Kondisi diperiksa | Dijalankan minimal | Gunakan ketika |
|---|---|---|---|
| `for` | Sebelum putaran | 0 kali | Jumlah perulangannya sudah diketahui |
| `while` | Sebelum putaran | 0 kali | Yang diketahui hanya kondisi berhentinya |
| `do-while` | Setelah putaran | 1 kali | Statement harus dijalankan setidaknya satu kali |

Java juga memiliki bentuk `for-each` untuk membaca isi array dan collection. Penjelasannya tersedia di [Pertemuan 04](../pertemuan_04/README.md#8-membaca-array-dengan-perulangan).

## 14.1 Kesalahan yang Sering Terjadi

| Kesalahan | Akibat | Perbaikan |
|---|---|---|
| Lupa menulis `i++` atau mengubah nilai di dalam `while` | Perulangan tidak pernah berhenti | Pastikan kondisinya suatu saat menjadi `false` |
| Menulis `i < 5`, padahal ingin sampai 5 | Kurang satu putaran | Gunakan `i <= 5` |
| Menulis titik koma setelah `for (...)` | Isi `{}` hanya dijalankan satu kali atau muncul error | Hapus titik komanya |
| Membuat `int total = 0;` di dalam perulangan | Total selalu kembali ke 0 | Pindahkan ke luar perulangan |

Jika perulangan tidak berhenti, tekan **Ctrl + C** di terminal untuk menghentikan program.

---

# 💻 Daftar Contoh Program

| No. | File | Materi |
|---:|---|---|
| 1 | [`IfSatu1.java`](./contoh/IfSatu1.java) | `if` dengan satu kondisi |
| 2 | [`IfSatu2.java`](./contoh/IfSatu2.java) | `if` untuk memeriksa huruf vokal |
| 3 | [`IfDua1.java`](./contoh/IfDua1.java) | `if-else` untuk membandingkan angka |
| 4 | [`IfDua2.java`](./contoh/IfDua2.java) | `if-else` untuk huruf vokal dan konsonan |
| 5 | [`IfTiga1.java`](./contoh/IfTiga1.java) | `if-else if-else` dengan input pengguna |
| 6 | [`Switch4.java`](./contoh/Switch4.java) | `switch` dengan `break` |
| 7 | [`Switch4_.java`](./contoh/Switch4_.java) | `switch` tanpa `break` |
| 8 | [`For1.java`](./contoh/For1.java) | `for` untuk hitung maju dan mundur |
| 9 | [`For2.java`](./contoh/For2.java) | `for` untuk menjumlahkan bilangan genap |
| 10 | [`While1.java`](./contoh/While1.java) | `while` untuk menghitung tabungan |
| 11 | [`DoWhile1.java`](./contoh/DoWhile1.java) | `do-while` untuk memeriksa input |
| 12 | [`BreakContinue1.java`](./contoh/BreakContinue1.java) | `break` dan `continue` |
| 13 | [`ForBersarang1.java`](./contoh/ForBersarang1.java) | Perulangan bersarang |

---

# ▶️ Cara Menjalankan Program

Jalankan perintah dari direktori utama repository. Contohnya untuk `For1.java`:

```powershell
javac -d out -sourcepath src src/pertemuan_03/contoh/For1.java
java -cp out pertemuan_03.contoh.For1
```

Untuk program di folder `quiz`:

```powershell
javac -d out -sourcepath src src/pertemuan_03/quiz/TebakAngka.java
java -cp out pertemuan_03.quiz.TebakAngka
```

Ganti nama file dan nama class sesuai program yang ingin dijalankan.

---

# 🧩 Quiz

Pada pertemuan ini terdapat tujuh latihan program. Quiz 1–4 berasal dari slide, sedangkan Quiz 5–7 adalah latihan tambahan untuk perulangan.

---

## Quiz 1 — Bilangan Terbesar

Buatlah program untuk menentukan bilangan terbesar di antara dua bilangan menggunakan `if-else`.

Source code:

👉 [Bilangan Terbesar](./quiz/BilanganTerbesar.java)

Konsep yang digunakan:

- Variabel
- Input
- `if-else`
- Comparison Operator
- Output

---

## Quiz 2 — Bilangan Ganjil atau Genap

Buatlah program untuk menentukan apakah sebuah bilangan merupakan bilangan ganjil atau genap menggunakan `if-else`.

Source code:

👉 [Ganjil Genap](./quiz/GanjilGenap.java)

Konsep yang digunakan:

- Variabel
- Operator modulus `%`
- `if-else`
- Output

---

## Quiz 3 — Pemberian Diskon

Buatlah program pemberian diskon berdasarkan jumlah pembelian tertentu.

Source code:

👉 [Diskon Pembelian](./quiz/DiskonPembelian.java)

Konsep yang digunakan:

- Variabel
- Input
- `if-else`
- Arithmetic Operator
- Perhitungan harga
- Output

---

## Quiz 4 — Menentukan Nama Hari

Buatlah program untuk menentukan nama hari berdasarkan kode:

| Kode | Hari |
|---:|---|
| 0 | Minggu |
| 1 | Senin |
| 2 | Selasa |
| 3 | Rabu |
| 4 | Kamis |
| 5 | Jumat |
| 6 | Sabtu |

Program menggunakan percabangan untuk menentukan nama hari.

Source code:

👉 [Nama Hari](./quiz/NamaHari.java)

Konsep yang digunakan:

- Variabel
- Input
- `switch`
- `case`
- `break`
- `default`
- Output

---

## Quiz 5 — Jumlah Bilangan

Buatlah program untuk menjumlahkan bilangan 1 sampai bilangan yang dimasukkan pengguna.

Contoh: jika pengguna memasukkan `10`, hasilnya `55`.

Source code:

👉 [Jumlah Bilangan](./quiz/JumlahBilangan.java)

Konsep yang digunakan:

- Input
- `for`
- Variabel penampung total
- Output

---

## Quiz 6 — Tabel Perkalian

Buatlah program untuk menampilkan tabel perkalian 1 sampai 10 dari sebuah bilangan.

Contoh: jika pengguna memasukkan `7`, baris pertamanya `7 x 1 = 7` dan baris terakhirnya `7 x 10 = 70`.

Source code:

👉 [Tabel Perkalian](./quiz/TabelPerkalian.java)

Konsep yang digunakan:

- Input
- `for`
- Arithmetic Operator
- Output

---

## Quiz 7 — Tebak Angka

Buatlah permainan menebak angka 1 sampai 10. Program memberi tahu apakah tebakannya terlalu kecil atau terlalu besar, lalu mengulang sampai tebakannya benar.

Source code:

👉 [Tebak Angka](./quiz/TebakAngka.java)

Konsep yang digunakan:

- Input
- `while`
- `if-else if`
- `Math.random()`
- Output

---

# 📂 Struktur Folder

```text
pertemuan_03/
├── contoh/
│   ├── IfSatu1.java
│   ├── IfSatu2.java
│   ├── IfDua1.java
│   ├── IfDua2.java
│   ├── IfTiga1.java
│   ├── Switch4.java
│   ├── Switch4_.java
│   ├── For1.java
│   ├── For2.java
│   ├── While1.java
│   ├── DoWhile1.java
│   ├── BreakContinue1.java
│   └── ForBersarang1.java
│
├── quiz/
│   ├── BilanganTerbesar.java
│   ├── GanjilGenap.java
│   ├── DiskonPembelian.java
│   ├── NamaHari.java
│   ├── JumlahBilangan.java
│   ├── TabelPerkalian.java
│   └── TebakAngka.java
│
├── README.md
└── Week 3 - Control Statement.pptx
```

---

# 🚀 Project

Pada pertemuan ini, project yang telah ditentukan pada Pertemuan 2 dilanjutkan dengan menambahkan **Control Statement**.

Implementasi disesuaikan dengan tahap awal project masing-masing mahasiswa.

Konsep yang dapat ditambahkan:

```text
Project Pertemuan 2
        ↓
Data & Variable
        ↓
Method & Expression
        ↓
Control Statement
        ↓
if / if-else / switch
for / while / do-while
```

Project akan terus dikembangkan pada pertemuan-pertemuan berikutnya sesuai dengan materi yang dipelajari.

---

# 📌 Kesimpulan

Pada Pertemuan 3 dipelajari bagaimana mengendalikan alur program menggunakan percabangan dan perulangan.

Konsep utama:

```text
if
│
├── Satu kondisi
│
└── if-else
    │
    └── Dua kondisi
        │
        └── else-if
            │
            └── Banyak kondisi


switch
│
├── case
├── break
└── default


perulangan
│
├── for        → jumlah perulangan sudah diketahui
├── while      → hanya kondisi berhentinya yang diketahui
└── do-while   → dijalankan minimal satu kali
```

Control Statement merupakan salah satu dasar penting dalam pembuatan program karena memungkinkan program mengambil keputusan dan mengulang pekerjaan berdasarkan kondisi tertentu.