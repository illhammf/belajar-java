# Array vs ArrayList — Java

## 📌 Deskripsi

Contoh ini membahas perbandingan antara **Array** dan **ArrayList** dalam bahasa pemrograman Java.

Keduanya digunakan untuk menyimpan sekumpulan data, tetapi memiliki karakteristik dan cara pengelolaan yang berbeda. Array memiliki ukuran tetap, sedangkan ArrayList memungkinkan penambahan dan penghapusan elemen secara dinamis.

## 📂 Struktur Folder

```text
_04_array_vs_arraylist/
├── DemoArrayVsArrayList.java
└── README.md
```

**Lokasi folder:**

`src/pertemuan_12/materi/contoh/_04_array_vs_arraylist/`

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami penggunaan array dalam Java.
2. Memahami penggunaan ArrayList.
3. Mengetahui perbedaan ukuran tetap dan ukuran dinamis.
4. Menggunakan operasi dasar untuk mengelola data.
5. Menentukan struktur penyimpanan yang sesuai dengan kebutuhan program.

## 💻 Konsep yang Digunakan

### 1. Array

Array merupakan struktur data yang dapat menyimpan beberapa elemen dengan tipe data yang sama.

Contoh:

```java
String[] daftarNama = {
    "Ilham", "Adelia", "Dafa"
};
```

Array memiliki ukuran tetap yang ditentukan ketika dibuat.

Untuk mengetahui jumlah elemen, gunakan:

```java
daftarNama.length
```

Untuk mengambil data:

```java
System.out.println(daftarNama[0]);
```

Indeks array dimulai dari `0`.

### 2. Menambahkan Elemen pada Array

Array tidak menyediakan method `add()` untuk menambahkan elemen.

Jika ingin memperbesar kapasitas array, kita dapat membuat array baru menggunakan `Arrays.copyOf()`.

```java
daftarNama = Arrays.copyOf(
    daftarNama,
    daftarNama.length + 1
);

daftarNama[3] = "Angga";
```

Proses tersebut membuat array baru dengan kapasitas lebih besar, kemudian menyalin data sebelumnya.

### 3. ArrayList

ArrayList merupakan implementasi dari Java Collection Framework yang dapat mengelola kumpulan data secara dinamis.

Contoh:

```java
ArrayList<String> daftarNama = new ArrayList<>();

daftarNama.add("Ilham");
daftarNama.add("Adelia");
daftarNama.add("Dafa");
```

Berbeda dengan array biasa, jumlah elemen ArrayList dapat bertambah atau berkurang sesuai kebutuhan.

### 4. Menambahkan Data

Method `add()` digunakan untuk menambahkan elemen.

```java
daftarNama.add("Angga");
```

### 5. Mengambil Data

Method `get(index)` digunakan untuk mengambil elemen berdasarkan indeks.

```java
System.out.println(daftarNama.get(0));
```

### 6. Menghapus Data

Method `remove()` digunakan untuk menghapus elemen.

```java
daftarNama.remove("Adelia");
```

ArrayList juga menyediakan penghapusan berdasarkan indeks:

```java
daftarNama.remove(0);
```

### 7. Menghitung Jumlah Elemen

Array dan ArrayList memiliki cara berbeda untuk menghitung jumlah elemen.

Array:

```java
daftarArray.length
```

ArrayList:

```java
daftarList.size()
```

Perhatikan bahwa `length` merupakan properti array, sedangkan `size()` merupakan method ArrayList.

## 📊 Perbandingan Array dan ArrayList

| Aspek | Array | ArrayList |
|---|---|---|
| Ukuran | Tetap | Dinamis |
| Penulisan | `String[]` | `ArrayList<String>` |
| Mengakses data | `data[index]` | `data.get(index)` |
| Mengubah data | `data[index] = nilai` | `data.set(index, nilai)` |
| Menambah data | Membuat array baru | `add()` |
| Menghapus data | Membuat array baru | `remove()` |
| Jumlah elemen | `length` | `size()` |
| Tipe data primitif | Bisa | Menggunakan wrapper class |

## ▶️ Cara Menjalankan Program

Pastikan terminal berada di direktori utama repository **Belajar Java**.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_04_array_vs_arraylist/DemoArrayVsArrayList.java
```

Jalankan:

```bash
java -cp out pertemuan_12.materi.contoh._04_array_vs_arraylist.DemoArrayVsArrayList
```

## 📷 Contoh Output

```text
=== PENGGUNAAN ARRAY ===
Daftar mahasiswa:
1. Ilham
2. Adelia
3. Dafa
Jumlah data: 3

Setelah menambahkan data:
- Ilham
- Adelia
- Dafa
- Angga

=== PENGGUNAAN ARRAYLIST ===
Daftar mahasiswa:
1. Ilham
2. Adelia
3. Dafa
Jumlah data: 3

Setelah menambahkan data:
- Ilham
- Adelia
- Dafa
- Angga

Setelah menghapus Adelia:
- Ilham
- Dafa
- Angga
Jumlah data akhir: 3

=== PERBANDINGAN ===
Jumlah elemen Array     : 4
Jumlah elemen ArrayList : 3
```

## 📝 Kesimpulan

Array dan ArrayList sama-sama digunakan untuk menyimpan sekumpulan data. Perbedaan utamanya terletak pada fleksibilitas ukuran dan cara pengelolaan elemen.

Array cocok ketika jumlah elemen sudah diketahui dan tidak perlu berubah. Sementara itu, ArrayList lebih fleksibel untuk kebutuhan penyimpanan data yang dapat bertambah atau berkurang selama program berjalan.

---

**Author:** Ilham Firmansyah  
**Repository:** Belajar Java  
**Materi:** Pertemuan 12 — Collections Framework