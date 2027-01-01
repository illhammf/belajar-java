# Generic Collection — Java

## 📌 Deskripsi

Contoh ini membahas penggunaan **Generics pada Java Collection**, khususnya `ArrayList`.

Generics memungkinkan kita menentukan tipe data elemen yang dapat disimpan dalam sebuah collection. Dengan begitu, program menjadi lebih aman dari kesalahan tipe data (*type safety*) dan mengurangi kebutuhan konversi tipe data secara manual.

## 📂 Struktur Folder

```text
_03_generic_collection/
├── DemoGenericCollection.java
└── README.md
```

**Lokasi folder:**

`src/pertemuan_12/materi/contoh/_03_generic_collection/`

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Generics pada Java.
2. Menentukan tipe data collection menggunakan type parameter.
3. Membuat `ArrayList` dengan tipe data tertentu.
4. Menambahkan dan mengambil data dari collection.
5. Memahami manfaat type safety dalam pemrograman Java.

## 💻 Konsep yang Digunakan

### 1. Generic Collection

Generics digunakan untuk menentukan tipe data yang dapat disimpan oleh collection.

Contoh:

```java
ArrayList<String> daftarNama = new ArrayList<>();
ArrayList<Integer> daftarNilai = new ArrayList<>();
```

Pada contoh tersebut:

- `String` menentukan bahwa collection menyimpan teks.
- `Integer` menentukan bahwa collection menyimpan bilangan bulat.
- Tipe data tersebut ditentukan melalui tanda kurung sudut (`<>`).

### 2. Type Safety

Generics membantu compiler memastikan bahwa data yang dimasukkan sesuai dengan tipe yang telah ditentukan.

Contohnya:

```java
ArrayList<String> daftarNama = new ArrayList<>();

daftarNama.add("Ilham"); // Valid
daftarNama.add("Adelia"); // Valid

// daftarNama.add(100); // Error: Integer bukan String
```

Kesalahan tipe data dapat diketahui ketika proses kompilasi, bukan baru ketika program berjalan.

### 3. Menambahkan Data

Method `add()` digunakan untuk memasukkan elemen ke dalam collection.

```java
daftarNama.add("Ilham");
daftarNama.add("Adelia");
```

### 4. Mengambil Data

Method `get(index)` digunakan untuk mengambil elemen berdasarkan indeks.

```java
System.out.println(daftarNama.get(0));
```

Indeks pada `ArrayList` dimulai dari `0`.

### 5. Menghitung Jumlah Data

Method `size()` digunakan untuk mengetahui jumlah elemen dalam collection.

```java
System.out.println(daftarNama.size());
```

### 6. Perulangan For-each

For-each digunakan untuk membaca seluruh elemen collection.

```java
for (String nama : daftarNama) {
    System.out.println(nama);
}
```

Variabel `nama` akan berisi setiap elemen dari `daftarNama` secara bergantian.

## ▶️ Cara Menjalankan Program

Pastikan terminal berada di direktori utama repository **Belajar Java**.

Kompilasi program:

```bash
javac -d out src/pertemuan_12/materi/contoh/_03_generic_collection/DemoGenericCollection.java
```

Jalankan program:

```bash
java -cp out pertemuan_12.materi.contoh._03_generic_collection.DemoGenericCollection
```

## 📷 Contoh Output

```text
=== DAFTAR MAHASISWA ===
Ilham
Adelia
Dafa

=== DAFTAR NILAI ===
85
90
78

Jumlah nilai : 3
Total nilai  : 253
Rata-rata    : 84.33333333333333

Mahasiswa pertama: Ilham
Nilai pertama    : 85
```

## 📝 Kesimpulan

Generics membantu Java Collection menyimpan data dengan tipe yang lebih terkontrol. Penggunaan `ArrayList<String>` dan `ArrayList<Integer>` menunjukkan bahwa satu jenis collection dapat digunakan untuk berbagai tipe data tanpa kehilangan keamanan tipe.

Konsep ini menjadi dasar penting sebelum mempelajari collection lain seperti `HashSet`, `TreeSet`, dan `LinkedHashSet`.

---

**Author:** Ilham Firmansyah  
**Repository:** Belajar Java  
**Materi:** Pertemuan 12 — Collections Framework