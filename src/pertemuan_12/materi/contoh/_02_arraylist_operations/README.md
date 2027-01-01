# ArrayList Operations — Java Collection

Contoh implementasi berbagai operasi dasar pada `ArrayList` menggunakan bahasa pemrograman Java.

Materi ini merupakan bagian dari **Pertemuan 12 — Java Collections Framework** pada mata kuliah Pemrograman Berorientasi Objek.

## 📚 Daftar Isi

- [Tujuan Pembelajaran](#-tujuan-pembelajaran)
- [Lokasi Folder](#-lokasi-folder)
- [Struktur Folder](#-struktur-folder)
- [Mengenal ArrayList Operations](#-mengenal-arraylist-operations)
- [Penjelasan Source Code](#-penjelasan-source-code)
- [Output Program](#-output-program)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Kesimpulan](#-kesimpulan)

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami berbagai operasi dasar pada `ArrayList`.
2. Menambahkan elemen menggunakan `add()`.
3. Mengambil elemen menggunakan `get()`.
4. Mengubah elemen menggunakan `set()`.
5. Menghapus elemen menggunakan `remove()`.
6. Memeriksa keberadaan elemen menggunakan `contains()`.
7. Mencari posisi elemen menggunakan `indexOf()`.
8. Menghitung jumlah elemen menggunakan `size()`.
9. Memeriksa kondisi collection menggunakan `isEmpty()`.
10. Menghapus seluruh elemen menggunakan `clear()`.

## 📂 Lokasi Folder

Lokasi materi ini berada pada:

`src/pertemuan_12/materi/contoh/_02_arraylist_operations/`

## 📂 Struktur Folder

```text
_02_arraylist_operations/
├── DemoArrayListOperations.java
└── README.md
```

| File | Fungsi |
|---|---|
| `DemoArrayListOperations.java` | Program utama untuk mendemonstrasikan operasi ArrayList |
| `README.md` | Dokumentasi materi dan penjelasan program |

## 📖 Mengenal ArrayList Operations

`ArrayList` merupakan salah satu implementasi dari interface `List` pada Java Collections Framework.

ArrayList memungkinkan program menyimpan sekumpulan elemen secara dinamis. Artinya, jumlah elemen dapat bertambah atau berkurang selama program berjalan.

Selain menambahkan data, ArrayList menyediakan berbagai method untuk mengelola elemen.

### 1. add()

Method `add()` digunakan untuk menambahkan elemen ke dalam ArrayList.

Contoh:

```java
ArrayList<String> daftarMahasiswa = new ArrayList<>();

daftarMahasiswa.add("Ilham");
daftarMahasiswa.add("Adelia");
daftarMahasiswa.add("Dafa");
```

Data akan ditambahkan ke bagian akhir ArrayList.

### 2. get()

Method `get()` digunakan untuk mengambil elemen berdasarkan indeks.

Contoh:

```java
String mahasiswa = daftarMahasiswa.get(0);
```

Indeks ArrayList dimulai dari angka 0.

Dengan demikian, `get(0)` mengambil elemen pertama.

### 3. set()

Method `set()` digunakan untuk mengubah elemen pada indeks tertentu.

Contoh:

```java
daftarMahasiswa.set(2, "Muhammad Dafa");
```

Kode tersebut mengubah elemen pada indeks 2 menjadi `Muhammad Dafa`.

Method ini tidak menambahkan elemen baru, melainkan mengganti nilai yang sudah tersedia.

### 4. remove()

Method `remove()` digunakan untuk menghapus elemen.

Terdapat dua penggunaan yang diperlihatkan pada contoh:

**Menghapus berdasarkan indeks:**

```java
daftarMahasiswa.remove(3);
```

**Menghapus berdasarkan nilai:**

```java
daftarMahasiswa.remove("Adelia");
```

Keduanya memiliki tujuan yang sama, tetapi menggunakan parameter berbeda.

### 5. contains()

Method `contains()` digunakan untuk memeriksa apakah suatu elemen terdapat dalam ArrayList.

Contoh:

```java
boolean tersedia = daftarMahasiswa.contains("Ilham");
```

Method ini menghasilkan nilai boolean:

- `true` jika elemen ditemukan.
- `false` jika elemen tidak ditemukan.

### 6. indexOf()

Method `indexOf()` digunakan untuk mencari posisi suatu elemen.

Contoh:

```java
int indeks = daftarMahasiswa.indexOf("Muhammad Dafa");
```

Jika elemen ditemukan, method mengembalikan indeksnya. Jika tidak ditemukan, hasilnya adalah `-1`.

### 7. size()

Method `size()` digunakan untuk mengetahui jumlah elemen yang tersimpan.

Contoh:

```java
int jumlah = daftarMahasiswa.size();
```

Berbeda dengan indeks, `size()` menunjukkan jumlah seluruh elemen, bukan posisi elemen terakhir.

### 8. isEmpty()

Method `isEmpty()` digunakan untuk memeriksa apakah ArrayList tidak memiliki elemen.

Contoh:

```java
boolean kosong = daftarMahasiswa.isEmpty();
```

Hasilnya:

- `true` jika ArrayList kosong.
- `false` jika ArrayList memiliki elemen.

### 9. clear()

Method `clear()` digunakan untuk menghapus seluruh elemen dalam ArrayList.

Contoh:

```java
daftarMahasiswa.clear();
```

Setelah method tersebut dipanggil, seluruh data di dalam ArrayList akan dihapus.

Objek ArrayList-nya sendiri tetap tersedia dan dapat digunakan kembali.

## 💻 Penjelasan Source Code

Program `DemoArrayListOperations.java` menggunakan satu objek ArrayList untuk menyimpan nama mahasiswa.

```java
ArrayList<String> daftarMahasiswa = new ArrayList<>();
```

Penjelasan:

- `ArrayList`: class collection yang digunakan.
- `String`: tipe data elemen yang disimpan.
- `daftarMahasiswa`: nama variabel collection.
- `new ArrayList<>()`: membuat objek ArrayList baru.

Program kemudian menjalankan berbagai operasi secara berurutan agar perubahan data dapat diamati secara langsung.

### Alur perubahan data

| Tahapan | Isi ArrayList |
|---|---|
| Data awal | `[]` |
| Setelah `add()` | `[Ilham, Adelia, Dafa, Angga]` |
| Setelah `set()` | `[Ilham, Adelia, Muhammad Dafa, Angga]` |
| Setelah `remove(3)` | `[Ilham, Adelia, Muhammad Dafa]` |
| Setelah `remove("Adelia")` | `[Ilham, Muhammad Dafa]` |
| Setelah `clear()` | `[]` |

Melalui tahapan tersebut, mahasiswa dapat melihat bahwa setiap operasi memengaruhi isi ArrayList.

## 🖥️ Output Program

Berikut gambaran output ketika program dijalankan:

```text
====================================
       DEMO ARRAYLIST OPERATIONS
====================================

1. MENAMBAHKAN DATA
Daftar mahasiswa: [Ilham, Adelia, Dafa, Angga]

2. MENGAMBIL DATA
Mahasiswa indeks 0: Ilham

3. MENGUBAH DATA
Setelah perubahan: [Ilham, Adelia, Muhammad Dafa, Angga]

4. MENGHAPUS DATA
Setelah menghapus indeks 3: [Ilham, Adelia, Muhammad Dafa]
Setelah menghapus Adelia: [Ilham, Muhammad Dafa]

5. MEMERIKSA DATA
Apakah Ilham terdaftar? true
Apakah Adelia terdaftar? false

6. MENCARI INDEKS
Indeks Muhammad Dafa: 1

7. MENGHITUNG JUMLAH DATA
Jumlah mahasiswa: 2

8. MEMERIKSA COLLECTION
Apakah daftar kosong? false

9. MENGHAPUS SELURUH DATA
Daftar setelah clear(): []
Apakah daftar kosong sekarang? true

====================================
       DEMO SELESAI
====================================
```

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Periksa instalasi Java:

```bash
java -version
javac -version
```

Pastikan terminal berada di root repository `Belajar Java`.

### 1. Kompilasi Program

```bash
javac -d out src/pertemuan_12/materi/contoh/_02_arraylist_operations/DemoArrayListOperations.java
```

Perintah tersebut digunakan untuk mengompilasi file Java dan menyimpan hasil kompilasi ke folder `out`.

### 2. Menjalankan Program

```bash
java -cp out pertemuan_12.materi.contoh._02_arraylist_operations.DemoArrayListOperations
```

Jika kompilasi berhasil, program akan menampilkan seluruh demonstrasi operasi ArrayList.

## 🧠 Kesimpulan

Melalui contoh ini, mahasiswa mempelajari bahwa ArrayList tidak hanya digunakan untuk menyimpan kumpulan data, tetapi juga menyediakan berbagai operasi untuk mengelola data tersebut.

Method seperti `add()`, `get()`, `set()`, dan `remove()` digunakan untuk memanipulasi elemen. Sementara itu, `contains()`, `indexOf()`, `size()`, dan `isEmpty()` membantu program memeriksa kondisi collection.

Dengan memahami operasi dasar ini, mahasiswa memiliki fondasi untuk mempelajari collection yang lebih kompleks serta mengimplementasikannya pada project Java.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Topic:** Java Collections Framework — ArrayList Operations

**Language:** Java