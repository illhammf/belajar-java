# 01 — ArrayList Basic

Contoh program ini merupakan bagian dari materi **Pertemuan 12 — Java Collections Framework** pada mata kuliah Pemrograman Berorientasi Objek (PBO).

Program memperkenalkan penggunaan `ArrayList` dalam Java untuk menyimpan dan mengelola sekumpulan data secara dinamis.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami pengertian dan fungsi `ArrayList`.
2. Mengimpor class `ArrayList` dari package `java.util`.
3. Membuat objek `ArrayList` menggunakan generic type.
4. Menambahkan data menggunakan `add()`.
5. Mengambil data menggunakan `get()`.
6. Mengetahui jumlah elemen menggunakan `size()`.
7. Menampilkan seluruh elemen menggunakan perulangan.

## 📂 Struktur Folder

```text
_01_arraylist/
├── DemoArrayList.java
└── README.md
```

## 💻 Penjelasan Program

### 1. Import ArrayList

```java
import java.util.ArrayList;
```

Statement `import` digunakan untuk mengimpor class `ArrayList` dari package bawaan Java, yaitu `java.util`.

Dengan import tersebut, program dapat menggunakan fitur ArrayList.

### 2. Deklarasi ArrayList

```java
ArrayList<String> daftarMahasiswa = new ArrayList<>();
```

Penjelasan:

- `ArrayList`: Class collection yang digunakan untuk menyimpan sekumpulan elemen.
- `<String>`: Generic type yang menentukan bahwa elemen yang disimpan bertipe String.
- `daftarMahasiswa`: Nama variabel yang digunakan untuk mengakses collection.
- `new ArrayList<>()`: Membuat objek ArrayList baru.

Penggunaan generic type membantu memastikan bahwa data yang dimasukkan sesuai dengan tipe yang telah ditentukan.

### 3. Menambahkan Data dengan add()

```java
daftarMahasiswa.add("Ilham");
daftarMahasiswa.add("Adelia");
daftarMahasiswa.add("Dafa");
daftarMahasiswa.add("Angga");
```

Method `add()` digunakan untuk menambahkan elemen ke dalam ArrayList.

Setiap elemen yang ditambahkan akan ditempatkan pada bagian akhir collection.

### 4. Mengambil Jumlah Data dengan size()

```java
daftarMahasiswa.size();
```

Method `size()` digunakan untuk mengetahui jumlah elemen yang tersimpan di dalam ArrayList.

Berbeda dengan array yang menggunakan properti `length`, ArrayList menggunakan method `size()`.

### 5. Mengambil Data dengan get()

```java
daftarMahasiswa.get(0);
```

Method `get()` digunakan untuk mengambil elemen berdasarkan indeks.

Indeks ArrayList dimulai dari angka 0.

Contoh:

| Indeks | Data |
|---|---|
| 0 | Ilham |
| 1 | Adelia |
| 2 | Dafa |
| 3 | Angga |

Dengan demikian, `get(0)` akan menghasilkan data `Ilham`.

### 6. Iterasi Menggunakan For Loop

```java
for (int i = 0; i < daftarMahasiswa.size(); i++) {
    System.out.println(
        (i + 1) + ". " + daftarMahasiswa.get(i)
    );
}
```

Perulangan digunakan untuk menampilkan seluruh elemen dalam ArrayList.

- `int i = 0`: Memulai indeks dari 0.
- `i < daftarMahasiswa.size()`: Perulangan berjalan selama indeks masih berada dalam batas jumlah elemen.
- `i++`: Menambahkan nilai indeks setiap iterasi.
- `get(i)`: Mengambil data berdasarkan indeks saat ini.

## 🖥️ Output Program

```text
=== DAFTAR MAHASISWA ===
1. Ilham
2. Adelia
3. Dafa
4. Angga

Jumlah mahasiswa: 4
Mahasiswa indeks ke-0: Ilham
```

## ▶️ Cara Menjalankan Program

Pastikan terminal berada di root repository **Belajar Java**.

Periksa instalasi Java:

```bash
java -version
javac -version
```

### 1. Kompilasi

```bash
javac -d out src/pertemuan_12/materi/contoh/_01_arraylist/DemoArrayList.java
```

### 2. Jalankan Program

```bash
java -cp out pertemuan_12.materi.contoh._01_arraylist.DemoArrayList
```

## 🧠 Kesimpulan

`ArrayList` merupakan salah satu implementasi collection dalam Java yang memungkinkan penyimpanan data secara dinamis.

Melalui contoh ini, mahasiswa mempelajari cara membuat ArrayList, menentukan tipe data menggunakan generic, menambahkan elemen, mengambil elemen, mengetahui jumlah data, serta melakukan iterasi.

Konsep dasar ini menjadi landasan untuk mempelajari operasi ArrayList yang lebih lengkap pada contoh berikutnya.

---

**Author:** Ilham Firmansyah  
**Course:** Object-Oriented Programming (CSF308)  
**Repository:** Belajar Java  
**Meeting:** Pertemuan 12  
**Topic:** Java Collections Framework — ArrayList Basic  
**Language:** Java