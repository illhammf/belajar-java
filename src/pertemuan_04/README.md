# Pertemuan 4 — Function and Parameter

## 📖 Deskripsi

Pertemuan ini membahas penggunaan function dan parameter dalam pemrograman Java. Function digunakan untuk memisahkan proses tertentu menjadi bagian program yang dapat dipanggil ketika diperlukan.

Materi ini mencakup function dengan nilai balik (*return value*), function `void`, parameter, fungsi rekursif, serta array.

> **Catatan:** slide Pertemuan 04 tidak membahas cara memakai array. Materi array dan kuisnya ditambahkan di sini karena array dipakai pada contoh program di Pertemuan 07, 10, dan 11.

## 🎯 Tujuan Pembelajaran

- Memahami konsep function dalam Java.
- Membuat dan memanggil function.
- Menggunakan parameter dan argument.
- Memahami function dengan return value dan `void`.
- Memahami perbedaan value parameter dan perubahan atribut object.
- Memahami konsep recursive function.
- Membuat, membaca, dan mengubah isi array.
- Mengolah isi array menggunakan perulangan.
- Menggunakan array sebagai parameter dan return value.

## 📂 Struktur Folder

```text
pertemuan_04/
├── contoh/
│   ├── Mainparameter2.java
│   ├── Fungsireturnvalue.java
│   ├── Fungsinonreturn.java
│   ├── parametervalue.java
│   ├── Person.java
│   ├── FakRekursif.java
│   ├── ArrayDasar.java
│   ├── ArrayPerulangan.java
│   ├── ArrayNilai.java
│   ├── ArrayInput.java
│   ├── ArrayParameter.java
│   └── ArrayDuaDimensi.java
│
├── quiz/
│   ├── BalikArray.java
│   ├── CariNama.java
│   └── JumlahLulus.java
│
├── README.md
└── Week 4 - Function and Parameter.pptx
```

PPT pertemuan ini tidak menyediakan kuis. Isi folder `quiz/` adalah latihan tambahan untuk array.

## 🧠 Ringkasan Materi

### 1. Function

Function merupakan bagian program yang berisi instruksi untuk menjalankan tugas tertentu. Dalam Java, function biasanya disebut method ketika didefinisikan di dalam class.

Contoh:

```java
public static void sapa() {
    System.out.println("Halo!");
}
```

Function tersebut dapat dipanggil menggunakan `sapa();`.

### 2. Parameter dan Argument

Parameter merupakan variabel yang ditulis pada deklarasi method, sedangkan argument merupakan nilai yang diberikan ketika method dipanggil.

```java
public static void mahasiswa(String nama, int umur) {
    System.out.println(nama + " berumur " + umur + "th");
}
```

Pemanggilan:

```java
mahasiswa("Raihan", 19);
```

Pada contoh tersebut, `nama` dan `umur` merupakan parameter, sedangkan `"Raihan"` dan `19` merupakan argument.

### 3. Function dengan Return Value

Method dengan return value mengembalikan hasil menggunakan `return`.

```java
public static int area(int panjang, int lebar) {
    return panjang * lebar;
}
```

Pemanggilan:

```java
int luas = area(4, 5);
System.out.println(luas);
```

Output:

```text
20
```

### 4. Function `void`

Method `void` digunakan untuk menjalankan proses tanpa mengembalikan nilai.

```java
public static void printHello(String nama) {
    System.out.println("Hello World, " + nama);
}
```

Pemanggilan:

```java
printHello("PBO");
```

Output:

```text
Hello World, PBO
```

### 5. Value Parameter dan Object

Pada contoh parameter bertipe primitif, perubahan terhadap parameter di dalam method tidak mengubah variabel primitif asal.

Sementara itu, method yang menerima referensi object dapat mengubah atribut object tersebut. Java tetap meneruskan nilai parameter berdasarkan mekanisme *pass-by-value*, termasuk ketika nilainya berupa referensi object.

### 6. Recursive Function

Recursive function adalah method yang memanggil dirinya sendiri. Rekursi memerlukan kondisi dasar (*base case*) agar pemanggilan dapat berhenti.

Contoh faktorial:

```java
public static int faktorial(int n) {
    if (n == 1) {
        return 1;
    }

    return n * faktorial(n - 1);
}
```

Contoh di atas mengikuti pola faktorial pada materi. Implementasi tersebut ditujukan untuk bilangan bulat positif mulai dari 1; nilai 0 dan bilangan negatif belum ditangani.

### 7. Array

Array menyimpan **beberapa data bertipe sama** dalam satu variabel.

Tanpa array, setiap data memerlukan variabel sendiri:

```java
String nama1 = "Ilham";
String nama2 = "Adelia";
String nama3 = "Dafa";
```

Dengan array, semuanya cukup disimpan dalam satu variabel:

```java
String[] nama = {"Ilham", "Adelia", "Dafa"};
```

Setiap data memiliki nomor urut yang disebut **index**. Index dimulai dari **0**, bukan 1.

| Index | 0 | 1 | 2 |
|---|---|---|---|
| Isi | `"Ilham"` | `"Adelia"` | `"Dafa"` |

Index dipakai untuk membaca atau mengganti isi array, sedangkan `length` berisi jumlah datanya:

```java
System.out.println(nama[0]);      // Ilham
System.out.println(nama.length);  // 3

nama[1] = "Angga";                // "Adelia" diganti menjadi "Angga"
```

Jika isinya belum diketahui, tentukan ukurannya lebih dulu:

```java
int[] nilai = new int[3];
nilai[0] = 80;
nilai[1] = 75;
```

Bagian yang belum diisi memiliki nilai bawaan: `0` untuk `int`, `0.0` untuk `double`, `false` untuk `boolean`, dan `null` untuk `String`. Pada contoh ini, `nilai[2]` berisi `0`.

Ukuran array **tidak dapat diubah** setelah dibuat. Jika jumlah datanya sering bertambah atau berkurang, gunakan `ArrayList` yang dipelajari di [Pertemuan 12](../pertemuan_12/README.md).

### 8. Membaca Array dengan Perulangan

Isi array biasanya dibaca menggunakan [perulangan](../pertemuan_03/README.md#8-perulangan). Ada dua bentuk yang sering dipakai.

`for` digunakan ketika nomor index-nya dibutuhkan:

```java
for (int i = 0; i < nama.length; i++) {
    System.out.println((i + 1) + ". " + nama[i]);
}
```

`for-each` digunakan ketika hanya isinya yang dibutuhkan:

```java
for (String n : nama) {
    System.out.println("- " + n);
}
```

Baris `for (String n : nama)` dapat dibaca "untuk setiap `n` di dalam `nama`". Pada setiap putaran, `n` berisi satu data dari array.

| Kebutuhan | Gunakan |
|---|---|
| Menampilkan atau menjumlahkan seluruh isi | `for-each` |
| Menampilkan nomor urut | `for` |
| Mengganti isi array | `for` |
| Membaca dari belakang | `for` |

### 9. Mengolah Isi Array

Contoh berikut mencari total dan nilai terbesar:

```java
int[] nilai = {80, 75, 90, 60, 97};

int total = 0;
int terbesar = nilai[0];

for (int n : nilai) {
    total = total + n;

    if (n > terbesar) {
        terbesar = n;
    }
}

double rataRata = (double) total / nilai.length;
```

Hasilnya, `total` berisi `402`, `terbesar` berisi `97`, dan `rataRata` berisi `80.4`.

- `terbesar` dimulai dari `nilai[0]`, bukan `0`. Jika dimulai dari `0`, hasilnya salah ketika semua nilainya negatif.
- `(double)` diperlukan karena pembagian dua `int` membuang angka di belakang koma. Tanpa `(double)`, hasilnya menjadi `80.0`.

### 10. Array sebagai Parameter dan Return Value

Array dapat dikirim ke method seperti data lainnya:

```java
public static int hitungTotal(int[] data) {
    int total = 0;

    for (int angka : data) {
        total = total + angka;
    }

    return total;
}
```

Method juga dapat mengembalikan array dengan menuliskan `int[]` sebagai tipe return value, misalnya `public static int[] buatKelipatan(int angka, int jumlah)`.

Array termasuk object. Karena itu, perubahan isi array di dalam method **ikut mengubah array aslinya**, seperti pada [bagian 5](#5-value-parameter-dan-object).

```java
public static void tambahBonus(int[] data, int bonus) {
    for (int i = 0; i < data.length; i++) {
        data[i] = data[i] + bonus;
    }
}
```

```java
int[] nilai = {80, 75, 90};
tambahBonus(nilai, 5);
System.out.println(Arrays.toString(nilai));
```

Output:

```text
[85, 80, 95]
```

`Arrays.toString()` mengubah isi array menjadi teks. Tambahkan `import java.util.Arrays;` di bagian atas file untuk menggunakannya.

### 11. Array Dua Dimensi

Array dua dimensi menyimpan data dalam bentuk baris dan kolom, seperti tabel.

```java
int[][] nilai = {
    {80, 75, 90},
    {70, 85, 88}
};
```

| | Kolom 0 | Kolom 1 | Kolom 2 |
|---|---:|---:|---:|
| **Baris 0** | 80 | 75 | 90 |
| **Baris 1** | 70 | 85 | 88 |

Data dibaca dengan `nilai[baris][kolom]`. Contohnya, `nilai[0][2]` berisi `90`. Untuk membaca seluruh isinya, gunakan perulangan bersarang seperti pada [`ArrayDuaDimensi.java`](./contoh/ArrayDuaDimensi.java).

### 12. Kesalahan yang Sering Terjadi pada Array

| Kesalahan | Akibat | Perbaikan |
|---|---|---|
| Membaca `nama[3]` pada array berisi 3 data | `ArrayIndexOutOfBoundsException` | Index terakhir adalah `length - 1`, yaitu 2 |
| Menulis `i <= nama.length` pada perulangan | `ArrayIndexOutOfBoundsException` | Gunakan `i < nama.length` |
| Mencetak array langsung dengan `println(nilai)` | Muncul teks seperti `[I@1b6d3586` | Gunakan `Arrays.toString(nilai)` atau perulangan |
| Menulis `nama.length()` | Kode tidak dapat dikompilasi | Pada array, tulis `length` tanpa tanda kurung |
| Menulis `int[] salinan = nilai;` untuk menyalin | Keduanya menunjuk array yang sama | Gunakan `nilai.clone()` |

Cara menangani `ArrayIndexOutOfBoundsException` dipelajari di [Pertemuan 11](../pertemuan_11/README.md).

## 💻 Daftar Contoh Program

| No. | Nama File | Materi |
|---:|---|---|
| 1 | [`Mainparameter2.java`](./contoh/Mainparameter2.java) | Function dengan dua parameter dan input pengguna |
| 2 | [`Fungsireturnvalue.java`](./contoh/Fungsireturnvalue.java) | Function yang mengembalikan nilai |
| 3 | [`Fungsinonreturn.java`](./contoh/Fungsinonreturn.java) | Function `void` |
| 4 | [`parametervalue.java`](./contoh/parametervalue.java) | Value parameter |
| 5 | [`Person.java`](./contoh/Person.java) | Perubahan atribut object melalui parameter |
| 6 | [`FakRekursif.java`](./contoh/FakRekursif.java) | Recursive function untuk faktorial |
| 7 | [`ArrayDasar.java`](./contoh/ArrayDasar.java) | Membuat, membaca, dan mengganti isi array |
| 8 | [`ArrayPerulangan.java`](./contoh/ArrayPerulangan.java) | Membaca array dengan `for` dan `for-each` |
| 9 | [`ArrayNilai.java`](./contoh/ArrayNilai.java) | Total, rata-rata, nilai terbesar, dan nilai terkecil |
| 10 | [`ArrayInput.java`](./contoh/ArrayInput.java) | Mengisi array dari input pengguna |
| 11 | [`ArrayParameter.java`](./contoh/ArrayParameter.java) | Array sebagai parameter dan return value |
| 12 | [`ArrayDuaDimensi.java`](./contoh/ArrayDuaDimensi.java) | Array dua dimensi |

## 🧩 Quiz

Kerjakan sendiri lebih dulu, lalu bandingkan dengan jawabannya.

### Quiz 1 — Membalik Urutan

Buatlah program yang meminta lima angka, lalu menampilkannya dalam urutan terbalik.

Contoh: jika pengguna memasukkan `1`, `2`, `3`, `4`, `5`, hasilnya `5 4 3 2 1`.

👉 [Jawaban: BalikArray.java](./quiz/BalikArray.java)

### Quiz 2 — Mencari Nama

Buatlah program yang mencari sebuah nama di dalam array, lalu menampilkan urutannya. Buat pencariannya sebagai method tersendiri, dan tampilkan pesan jika namanya tidak ditemukan.

Contoh: jika pengguna memasukkan `dafa`, hasilnya `Dafa ditemukan di urutan ke-3.`

👉 [Jawaban: CariNama.java](./quiz/CariNama.java)

### Quiz 3 — Jumlah yang Lulus

Buatlah program dengan dua array, yaitu nama dan nilai mahasiswa. Pengguna memasukkan batas nilai lulus, lalu program menampilkan status setiap mahasiswa dan jumlah yang lulus.

Contoh: dengan nilai `85`, `90`, `60`, `75` dan batas `75`, jumlah yang lulus adalah 3.

👉 [Jawaban: JumlahLulus.java](./quiz/JumlahLulus.java)

## ▶️ Cara Menjalankan Program

Pastikan JDK sudah terpasang. Buka terminal VS Code di direktori utama repository.

Setiap contoh merupakan program terpisah. Kompilasi dan jalankan satu per satu, misalnya:

```powershell
javac -d out -sourcepath src src/pertemuan_04/contoh/Mainparameter2.java
java -cp out pertemuan_04.contoh.Mainparameter2
```

Contoh lain:

```powershell
javac -d out -sourcepath src src/pertemuan_04/contoh/Fungsireturnvalue.java
java -cp out pertemuan_04.contoh.Fungsireturnvalue
```

```powershell
javac -d out -sourcepath src src/pertemuan_04/contoh/Fungsinonreturn.java
java -cp out pertemuan_04.contoh.Fungsinonreturn
```

Untuk contoh array dan quiz:

```powershell
javac -d out -sourcepath src src/pertemuan_04/contoh/ArrayDasar.java
java -cp out pertemuan_04.contoh.ArrayDasar
```

```powershell
javac -d out -sourcepath src src/pertemuan_04/quiz/CariNama.java
java -cp out pertemuan_04.quiz.CariNama
```

Untuk menjalankan contoh lain, ganti nama file pada perintah `javac` dan nama class pada perintah `java` sesuai contoh yang ingin diuji.

## 📝 Catatan

- Setiap file contoh dipelajari secara terpisah.
- `Mainparameter2.java`, `ArrayInput.java`, dan semua program di folder `quiz/` meminta input dari pengguna.
- Harga, ukuran, atau nilai yang digunakan pada contoh merupakan data latihan sesuai kebutuhan program.
- Materi pada pertemuan berikutnya akan dikembangkan secara bertahap sesuai topik perkuliahan.

## 📚 Referensi Materi

**Week 4 — Function and Parameter**

Mata Kuliah: Pemrograman Berorientasi Objek (PBO)

Bahasa Pemrograman: Java