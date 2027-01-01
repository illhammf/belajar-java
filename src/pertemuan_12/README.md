# Pertemuan 12 — Collections Framework

![Java](https://img.shields.io/badge/Java-JDK%2025-orange?logo=openjdk)
![Materi](https://img.shields.io/badge/Materi-Collections%20Framework-blue)
![Status](https://img.shields.io/badge/Status-Pembelajaran%20Pendukung-success)

## Deskripsi Pertemuan

Pertemuan 12 membahas **Collections Framework** pada Java, yaitu sekumpulan interface dan class yang digunakan untuk menyimpan, mengelola, serta memanipulasi sekumpulan objek secara lebih fleksibel.

Pada pertemuan ini, mahasiswa mempelajari berbagai struktur data yang tersedia dalam Java, seperti `List`, `Set`, `Queue`, dan `Map`, beserta implementasinya. Pembelajaran juga mencakup penggunaan `Iterator` dan `ListIterator` untuk melakukan traversal atau penelusuran elemen dalam koleksi.

Materi dilengkapi dengan contoh program Java yang disusun secara bertahap agar mahasiswa dapat memahami cara kerja setiap struktur data melalui implementasi langsung.

## Tujuan Pembelajaran

Setelah mempelajari materi pada pertemuan ini, mahasiswa diharapkan mampu:

1. Memahami konsep dan fungsi Java Collections Framework.
2. Menjelaskan perbedaan antara Array dan ArrayList.
3. Menggunakan ArrayList untuk menyimpan dan mengelola data.
4. Memahami konsep Generic Collection.
5. Menggunakan HashSet, LinkedHashSet, dan TreeSet.
6. Memahami penggunaan Queue, PriorityQueue, dan Deque.
7. Menggunakan Map, HashMap, LinkedHashMap, dan TreeMap.
8. Memahami perbedaan karakteristik setiap implementasi Collection.
9. Menggunakan Iterator dan ListIterator untuk menelusuri elemen koleksi.
10. Mengimplementasikan struktur data koleksi dalam program Java sederhana.

## Struktur Folder

Berikut struktur direktori pembelajaran Pertemuan 12:

```text
pertemuan_12/
├── materi/
│   ├── contoh/
│   │   ├── _01_arraylist/
│   │   │   ├── DemoArrayList.java
│   │   │   └── README.md
│   │   │
│   │   ├── _02_arraylist_operations/
│   │   │   ├── DemoArrayListOperations.java
│   │   │   └── README.md
│   │   │
│   │   ├── _03_generic_collection/
│   │   │   ├── DemoGenericCollection.java
│   │   │   └── README.md
│   │   │
│   │   ├── _04_array_vs_arraylist/
│   │   │   ├── DemoArrayVsArrayList.java
│   │   │   └── README.md
│   │   │
│   │   ├── _05_hashset/
│   │   │   ├── DemoHashSet.java
│   │   │   └── README.md
│   │   │
│   │   ├── _06_treeset/
│   │   │   ├── DemoTreeSet.java
│   │   │   └── README.md
│   │   │
│   │   ├── _07_linkedhashset/
│   │   │   ├── DemoLinkedHashSet.java
│   │   │   └── README.md
│   │   │
│   │   ├── _08_queue/
│   │   │   ├── DemoQueue.java
│   │   │   └── README.md
│   │   │
│   │   ├── _09_priorityqueue/
│   │   │   ├── DemoPriorityQueue.java
│   │   │   └── README.md
│   │   │
│   │   ├── _10_deque/
│   │   │   ├── DemoDeque.java
│   │   │   └── README.md
│   │   │
│   │   ├── _11_map/
│   │   │   ├── DemoMap.java
│   │   │   └── README.md
│   │   │
│   │   ├── _12_linkedhashmap/
│   │   │   ├── DemoLinkedHashMap.java
│   │   │   └── README.md
│   │   │
│   │   ├── _13_treemap/
│   │   │   ├── DemoTreeMap.java
│   │   │   └── README.md
│   │   │
│   │   └── _14_iterator/
│   │       ├── DemoIterator.java
│   │       ├── DemoListIterator.java
│   │       └── README.md
│   │
│   └── README.md
│
├── kuis/
│   ├── soal_1/
│   │   ├── Hewan.java
│   │   ├── Kucing.java
│   │   ├── Anjing.java
│   │   ├── Main.java
│   │   └── README.md
│   │
│   ├── soal_2/
│   │   ├── Kendaraan.java
│   │   ├── Motor.java
│   │   ├── Mobil.java
│   │   ├── Bus.java
│   │   ├── Main.java
│   │   └── README.md
│   │
│   ├── soal_3/
│   │   ├── Pengiriman.java
│   │   ├── Reguler.java
│   │   ├── Express.java
│   │   ├── ExpressPremium.java
│   │   ├── Main.java
│   │   └── README.md
│   │
│   └── README.md
│
├── README.md
├── Kuis praktikum PBO 2.pdf
└── Week 12 -  Standard Template Library.pdf
```

Keterangan:

- `README.md`: dokumentasi utama Pertemuan 12.
- `materi/`: dokumentasi materi dan kumpulan contoh implementasi Collections Framework.
- `materi/contoh/`: source code setiap contoh program.
- `kuis/`: tempat latihan atau kuis untuk menguji pemahaman mahasiswa.

## Daftar Materi Pembelajaran

Materi disusun menjadi beberapa bagian agar mahasiswa dapat mempelajari Collections Framework secara bertahap.

| No. | Materi | Pembahasan |
|---|---|---|
| 01 | ArrayList | Pengenalan dan penggunaan ArrayList |
| 02 | ArrayList Operations | Operasi penambahan, pengambilan, perubahan, dan penghapusan data |
| 03 | Generic Collection | Penggunaan Generic pada Collection |
| 04 | Array vs ArrayList | Perbandingan Array dan ArrayList |
| 05 | HashSet | Koleksi dengan elemen unik tanpa jaminan urutan |
| 06 | TreeSet | Koleksi unik dengan pengurutan elemen |
| 07 | LinkedHashSet | Koleksi unik dengan urutan penyisipan |
| 08 | Queue | Konsep antrean dan FIFO |
| 09 | PriorityQueue | Antrean berdasarkan prioritas |
| 10 | Deque | Double-ended queue |
| 11 | Map | Penyimpanan data menggunakan pasangan key-value |
| 12 | LinkedHashMap | Map yang mempertahankan urutan penyisipan |
| 13 | TreeMap | Map yang mengurutkan data berdasarkan key |
| 14 | Iterator | Penelusuran koleksi menggunakan Iterator dan ListIterator |

Untuk melihat penjelasan setiap materi dan mengakses contoh program, silakan buka:

**[Buka Dokumentasi Materi Pertemuan 12](./materi/README.md)**

## Ringkasan Konsep Collections Framework

Collections Framework menyediakan beberapa struktur data dengan karakteristik yang berbeda.

### 1. List

`List` merupakan koleksi yang mempertahankan urutan elemen dan memungkinkan elemen duplikat.

Contoh implementasi:
- `ArrayList`
- `LinkedList`

### 2. Set

`Set` merupakan koleksi yang tidak memperbolehkan elemen duplikat.

Contoh implementasi:
- `HashSet`
- `LinkedHashSet`
- `TreeSet`

### 3. Queue

`Queue` merupakan struktur data yang umumnya menerapkan konsep FIFO (*First In, First Out*).

Contoh implementasi:
- `PriorityQueue`
- `LinkedList`

### 4. Deque

`Deque` merupakan singkatan dari *Double Ended Queue*, yaitu struktur data yang memungkinkan penambahan dan penghapusan elemen dari kedua ujung.

Contoh implementasi:
- `ArrayDeque`
- `LinkedList`

### 5. Map

`Map` menyimpan data dalam bentuk pasangan key-value. Setiap key harus unik, sedangkan value dapat memiliki nilai yang sama.

Contoh implementasi:
- `HashMap`
- `LinkedHashMap`
- `TreeMap`

## Perbandingan Struktur Data

| Struktur Data | Duplikat Elemen | Urutan |
|---|---|---|
| ArrayList | Diperbolehkan | Urutan penyisipan |
| HashSet | Tidak diperbolehkan | Tidak dijamin |
| LinkedHashSet | Tidak diperbolehkan | Urutan penyisipan |
| TreeSet | Tidak diperbolehkan | Terurut |
| Queue | Bergantung implementasi | Umumnya FIFO |
| PriorityQueue | Diperbolehkan | Berdasarkan prioritas saat diambil |
| HashMap | Key tidak boleh duplikat | Tidak dijamin |
| LinkedHashMap | Key tidak boleh duplikat | Urutan penyisipan |
| TreeMap | Key tidak boleh duplikat | Terurut berdasarkan key |

Catatan: Karakteristik urutan pada tabel mengikuti perilaku implementasi standar yang dibahas dalam materi ini.

## Persiapan Lingkungan

Sebelum menjalankan contoh program, pastikan perangkat telah memiliki:

| Kebutuhan | Keterangan |
|---|---|
| Java Development Kit | JDK 25 |
| Code Editor | Visual Studio Code |
| Extension | Extension Pack for Java |
| Terminal | PowerShell, Command Prompt, atau terminal VS Code |
| Git | Opsional, untuk mengelola repository |

Periksa instalasi Java melalui terminal:

```bash
java -version
javac -version
```

Pastikan kedua perintah menampilkan versi Java yang sesuai.

## Cara Menjalankan Contoh Program

Seluruh contoh program dapat dijalankan secara mandiri dari root repository.

Sebagai contoh, untuk menjalankan program ArrayList:

**1. Kompilasi program**

```bash
javac -d out src/pertemuan_12/materi/contoh/_01_arraylist/*.java
```

**2. Jalankan program**

Gunakan nama package dan class utama sesuai source code. Contoh format perintah:

```bash
java -cp out pertemuan_12.materi.contoh._01_arraylist.NamaClass
```

Ganti `NamaClass` dengan nama class yang memiliki method `main()`.

Setiap contoh memiliki dokumentasi tersendiri yang menjelaskan source code, konsep, dan cara menjalankannya.

## Urutan Belajar yang Disarankan

Agar proses pembelajaran lebih terarah, mahasiswa dapat mengikuti urutan berikut:

1. Pelajari konsep dasar Collections Framework.
2. Pahami penggunaan ArrayList dan operasinya.
3. Pelajari Generic Collection serta perbedaan Array dan ArrayList.
4. Pelajari Set beserta implementasinya.
5. Pahami Queue, PriorityQueue, dan Deque.
6. Pelajari Map beserta implementasinya.
7. Pelajari Iterator dan ListIterator.
8. Jalankan seluruh contoh program.
9. Kerjakan latihan atau kuis setelah memahami materi.

## Referensi Pembelajaran

Dokumentasi resmi Java dapat digunakan sebagai referensi tambahan:

- [Java Collections Framework](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/package-summary.html)
- [Interface Collection](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collection.html)
- [Interface List](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html)
- [Interface Set](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Set.html)
- [Interface Queue](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Queue.html)
- [Interface Map](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Map.html)
- [Interface Iterator](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Iterator.html)

## Penutup

Melalui Pertemuan 12, mahasiswa diharapkan mampu memahami penggunaan Collections Framework sebagai salah satu bagian penting dalam pemrograman Java.

Pemahaman terhadap berbagai struktur data seperti List, Set, Queue, dan Map akan membantu mahasiswa dalam mengembangkan program yang lebih terstruktur, fleksibel, dan mudah dikelola.

Jangan hanya membaca source code. Cobalah menjalankan program, mengubah data, memodifikasi operasi, dan mengamati hasilnya agar pemahaman terhadap setiap struktur data menjadi lebih kuat.

---

## Kuis Praktikum

Selain materi pembelajaran, Pertemuan 12 dilengkapi dengan kuis praktikum
untuk menguji pemahaman mahasiswa terhadap konsep OOP.

Kuis terdiri dari tiga studi kasus:

1. [Soal 1 — Program Suara Hewan](./kuis/soal_1/README.md)
2. [Soal 2 — Biaya Parkir Kendaraan](./kuis/soal_2/README.md)
3. [Soal 3 — Jasa Pengiriman Barang](./kuis/soal_3/README.md)

[Buka Dokumentasi Kuis Pertemuan 12](./kuis/README.md)

---

**Pemrograman Berorientasi Objek (PBO)**  
Materi Pembelajaran Java — Pertemuan 12  
*Collections Framework*