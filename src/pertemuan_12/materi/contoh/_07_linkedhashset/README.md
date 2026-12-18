# Contoh 07 – LinkedHashSet

## Deskripsi

Contoh ini membahas penggunaan `LinkedHashSet` dalam Java Collections Framework.

`LinkedHashSet` merupakan implementasi dari interface `Set` yang digunakan untuk menyimpan sekumpulan elemen unik sekaligus mempertahankan urutan penyisipan (*insertion order*).

Berbeda dengan `HashSet` yang tidak menjamin urutan iterasi, `LinkedHashSet` mempertahankan urutan elemen berdasarkan waktu penambahannya.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep `LinkedHashSet`.
2. Membuat objek `LinkedHashSet`.
3. Menambahkan elemen menggunakan `add()`.
4. Memahami cara kerja elemen unik.
5. Mempertahankan urutan penyisipan data.
6. Memeriksa elemen menggunakan `contains()`.
7. Menghapus elemen menggunakan `remove()`.
8. Menggunakan `size()`, `clear()`, dan `isEmpty()`.

## Struktur Folder

```text
_07_linkedhashset/
├── DemoLinkedHashSet.java
└── README.md
```

## Source Code

File utama:

- [DemoLinkedHashSet.java](./DemoLinkedHashSet.java)

Program menggunakan `LinkedHashSet<String>` untuk menyimpan nama mahasiswa.

## Konsep yang Digunakan

### 1. Membuat LinkedHashSet

```java
LinkedHashSet<String> daftarMahasiswa = new LinkedHashSet<>();
```

Deklarasi tersebut membuat collection yang menyimpan elemen bertipe `String` tanpa duplikasi dan mempertahankan urutan penyisipan.

### 2. Menambahkan Elemen

```java
daftarMahasiswa.add("Ilham");
daftarMahasiswa.add("Adelia");
daftarMahasiswa.add("Dafa");
```

Method `add()` digunakan untuk memasukkan elemen ke dalam collection.

Jika elemen yang sama ditambahkan kembali, elemen tersebut tidak akan diduplikasi.

### 3. Mempertahankan Urutan Penyisipan

```java
daftarMahasiswa.add("Ilham");
daftarMahasiswa.add("Adelia");
daftarMahasiswa.add("Dafa");
daftarMahasiswa.add("Angga");
```

Hasil iterasi mempertahankan urutan:

```text
Ilham
Adelia
Dafa
Angga
```

Urutan tersebut mengikuti urutan elemen ketika pertama kali ditambahkan.

### 4. Memeriksa Data

```java
daftarMahasiswa.contains("Ilham");
```

Method `contains()` digunakan untuk memeriksa apakah elemen tertentu tersedia.

### 5. Menghapus Data

```java
daftarMahasiswa.remove("Dafa");
```

Method `remove()` menghapus elemen yang ditentukan.

### 6. Menghapus Seluruh Data

```java
daftarMahasiswa.clear();
```

Method `clear()` menghapus seluruh elemen dalam collection.

## Alur Program

1. Membuat objek `LinkedHashSet`.
2. Menambahkan beberapa nama mahasiswa.
3. Mencoba menambahkan nama yang sama.
4. Menampilkan seluruh data.
5. Memeriksa jumlah dan keberadaan elemen.
6. Menghapus salah satu elemen.
7. Menambahkan elemen baru.
8. Menghapus seluruh data.
9. Memeriksa kondisi collection.

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_07_linkedhashset/DemoLinkedHashSet.java
```

Menjalankan:

```bash
java -cp out pertemuan_12.materi.contoh._07_linkedhashset.DemoLinkedHashSet
```

## Perbedaan HashSet, LinkedHashSet, dan TreeSet

| Collection | Duplikasi | Urutan Elemen |
|---|---|---|
| HashSet | Tidak diperbolehkan | Tidak dijamin |
| LinkedHashSet | Tidak diperbolehkan | Berdasarkan urutan penyisipan |
| TreeSet | Tidak diperbolehkan | Berdasarkan pengurutan |

## Kesimpulan

`LinkedHashSet` merupakan collection yang cocok digunakan ketika program membutuhkan kumpulan data unik dengan urutan penyisipan yang tetap terjaga.

Dengan memahami `HashSet`, `TreeSet`, dan `LinkedHashSet`, mahasiswa dapat membedakan beberapa implementasi interface `Set` dalam Java Collections Framework.