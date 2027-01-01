# Pertemuan 12 – Collections Framework

<p align="center">
  <img src="https://img.shields.io/badge/Java-JDK%2025-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java JDK 25">
  <img src="https://img.shields.io/badge/Material-Collections%20Framework-blue?style=for-the-badge" alt="Collections Framework">
  <img src="https://img.shields.io/badge/Examples-14-green?style=for-the-badge" alt="14 Examples">
</p>

## Deskripsi Materi

**Collections Framework** merupakan bagian dari Java yang menyediakan sekumpulan interface, class, dan algoritma untuk mengelola kumpulan objek secara lebih fleksibel dan terstruktur.

Melalui materi ini, mahasiswa mempelajari berbagai struktur penyimpanan data dalam Java, mulai dari `List`, `Set`, `Queue`, hingga `Map`.

Materi disusun secara bertahap melalui 14 contoh program yang mencakup penggunaan berbagai implementasi Collection, pengelolaan data, operasi penambahan dan penghapusan, pengurutan, pencarian, serta iterasi.

Setiap contoh dilengkapi dengan source code Java dan dokumentasi `README.md` agar mahasiswa dapat mempelajari konsep sekaligus mencoba implementasinya secara langsung.

## Tujuan Pembelajaran

Setelah menyelesaikan materi ini, mahasiswa diharapkan mampu:

1. Memahami konsep dan fungsi Java Collections Framework.
2. Memahami perbedaan Array, ArrayList, dan Generic Collection.
3. Mengimplementasikan struktur data List.
4. Mengelola elemen menggunakan Set dan memahami konsep data unik.
5. Mengimplementasikan Queue dan Deque.
6. Memahami konsep antrean FIFO dan PriorityQueue.
7. Mengelola pasangan data Key-Value menggunakan Map.
8. Memahami perbedaan HashMap, LinkedHashMap, dan TreeMap.
9. Menggunakan Iterator dan ListIterator untuk menelusuri elemen Collection.
10. Memilih struktur data yang sesuai berdasarkan kebutuhan program.

## Daftar Materi dan Contoh

Seluruh contoh program tersedia di dalam folder `contoh/`.

| No. | Materi | Folder | Dokumentasi |
|:---:|---|---|---|
| 01 | ArrayList | `_01_arraylist` | [README](./contoh/_01_arraylist/README.md) |
| 02 | ArrayList Operations | `_02_arraylist_operations` | [README](./contoh/_02_arraylist_operations/README.md) |
| 03 | Generic Collection | `_03_generic_collection` | [README](./contoh/_03_generic_collection/README.md) |
| 04 | Array vs ArrayList | `_04_array_vs_arraylist` | [README](./contoh/_04_array_vs_arraylist/README.md) |
| 05 | HashSet | `_05_hashset` | [README](./contoh/_05_hashset/README.md) |
| 06 | TreeSet | `_06_treeset` | [README](./contoh/_06_treeset/README.md) |
| 07 | LinkedHashSet | `_07_linkedhashset` | [README](./contoh/_07_linkedhashset/README.md) |
| 08 | Queue | `_08_queue` | [README](./contoh/_08_queue/README.md) |
| 09 | PriorityQueue | `_09_priorityqueue` | [README](./contoh/_09_priorityqueue/README.md) |
| 10 | Deque | `_10_deque` | [README](./contoh/_10_deque/README.md) |
| 11 | Map | `_11_map` | [README](./contoh/_11_map/README.md) |
| 12 | LinkedHashMap | `_12_linkedhashmap` | [README](./contoh/_12_linkedhashmap/README.md) |
| 13 | TreeMap | `_13_treemap` | [README](./contoh/_13_treemap/README.md) |
| 14 | Iterator dan ListIterator | `_14_iterator` | [README](./contoh/_14_iterator/README.md) |

## Pembahasan Materi

### 1. List

`List` merupakan struktur data yang menyimpan elemen berdasarkan urutan indeks.

Karakteristik:
- Mempertahankan urutan elemen.
- Memungkinkan elemen duplikat.
- Mendukung akses elemen berdasarkan indeks.

Implementasi yang dipelajari:

- `ArrayList`
- Operasi ArrayList
- Generic Collection

### 2. Array dan ArrayList

Bagian ini membahas perbedaan penggunaan Array dan ArrayList dalam Java.

Pembahasan meliputi:
- Perbedaan ukuran penyimpanan.
- Cara deklarasi dan inisialisasi.
- Pengaksesan elemen.
- Penambahan dan penghapusan data.
- Fleksibilitas pengelolaan elemen.

### 3. Set

`Set` merupakan struktur data yang menyimpan elemen unik tanpa duplikasi.

Implementasi yang dipelajari:

| Implementasi | Karakteristik |
|---|---|
| `HashSet` | Tidak menjamin urutan iterasi |
| `TreeSet` | Mengurutkan elemen berdasarkan aturan pengurutan |
| `LinkedHashSet` | Mempertahankan urutan penyisipan |

### 4. Queue

`Queue` merupakan struktur data antrean yang umumnya menggunakan prinsip FIFO (*First In, First Out*).

Pembahasan meliputi:

- `Queue`
- `PriorityQueue`
- `Deque`

Perbedaan utama:

| Struktur | Karakteristik |
|---|---|
| Queue | Antrean berdasarkan urutan masuk |
| PriorityQueue | Elemen diproses berdasarkan prioritas |
| Deque | Penambahan dan penghapusan dari kedua ujung |

### 5. Map

`Map` digunakan untuk menyimpan data dalam bentuk pasangan Key-Value.

Karakteristik:
- Key harus unik.
- Value dapat memiliki nilai yang sama.
- Data dapat diakses berdasarkan Key.

Implementasi yang dipelajari:

| Implementasi | Karakteristik |
|---|---|
| `HashMap` | Tidak menjamin urutan iterasi |
| `LinkedHashMap` | Mempertahankan urutan penyisipan |
| `TreeMap` | Mengurutkan pasangan berdasarkan Key |

**Catatan:** Map merupakan bagian dari Java Collections Framework, tetapi tidak mewarisi interface `Collection`.

### 6. Iterator dan ListIterator

Iterator digunakan untuk menelusuri elemen dalam Collection.

Pembahasan meliputi:

- `Iterator`
- `ListIterator`
- Iterasi maju dan mundur.
- Penghapusan elemen saat iterasi.
- Penambahan dan pembaruan elemen melalui ListIterator.

## Perbandingan Struktur Data

| Struktur | Duplikasi | Urutan |
|---|---|---|
| ArrayList | Boleh | Urutan penyisipan |
| HashSet | Tidak | Tidak dijamin |
| LinkedHashSet | Tidak | Urutan penyisipan |
| TreeSet | Tidak | Terurut |
| Queue | Boleh | Urutan antrean |
| PriorityQueue | Boleh | Berdasarkan prioritas |
| Deque | Boleh | Operasi dua arah |
| HashMap | Key tidak boleh duplikat | Tidak dijamin |
| LinkedHashMap | Key tidak boleh duplikat | Urutan penyisipan |
| TreeMap | Key tidak boleh duplikat | Terurut berdasarkan Key |

## Persiapan Pembelajaran

Sebelum menjalankan contoh program, pastikan perangkat sudah memiliki:

1. **Java Development Kit (JDK) 25**
2. **Visual Studio Code**
3. **Extension Pack for Java**
4. **Git** (opsional, untuk mengambil repository)

Periksa instalasi Java melalui terminal:

```bash
java -version
javac -version
```

Pastikan kedua perintah menampilkan versi Java yang terpasang.

## Cara Menjalankan Program

Setiap contoh dapat dikompilasi dan dijalankan secara terpisah dari root repository.

Sebagai contoh, untuk menjalankan ArrayList:

**Kompilasi:**

```bash
javac -d out src/pertemuan_12/materi/contoh/_01_arraylist/*.java
```

**Eksekusi:**

```bash
java -cp out pertemuan_12.materi.contoh._01_arraylist.NamaClass
```

Ganti `NamaClass` dengan nama class yang memiliki method `main()` pada contoh tersebut.

Untuk contoh lainnya, sesuaikan alamat folder dan nama package berdasarkan masing-masing source code.

## Struktur Folder

```text
materi/
├── contoh/
│   ├── _01_arraylist/
│   │   ├── DemoArrayList.java
│   │   └── README.md
│   │
│   ├── _02_arraylist_operations/
│   │   ├── DemoArrayListOperations.java
│   │   └── README.md
│   │
│   ├── _03_generic_collection/
│   │   ├── DemoGenericCollection.java
│   │   └── README.md
│   │
│   ├── _04_array_vs_arraylist/
│   │   ├── DemoArrayVsArrayList.java
│   │   └── README.md
│   │
│   ├── _05_hashset/
│   │   ├── DemoHashSet.java
│   │   └── README.md
│   │
│   ├── _06_treeset/
│   │   ├── DemoTreeSet.java
│   │   └── README.md
│   │
│   ├── _07_linkedhashset/
│   │   ├── DemoLinkedHashSet.java
│   │   └── README.md
│   │
│   ├── _08_queue/
│   │   ├── DemoQueue.java
│   │   └── README.md
│   │
│   ├── _09_priorityqueue/
│   │   ├── DemoPriorityQueue.java
│   │   └── README.md
│   │
│   ├── _10_deque/
│   │   ├── DemoDeque.java
│   │   └── README.md
│   │
│   ├── _11_map/
│   │   ├── DemoMap.java
│   │   └── README.md
│   │
│   ├── _12_linkedhashmap/
│   │   ├── DemoLinkedHashMap.java
│   │   └── README.md
│   │
│   ├── _13_treemap/
│   │   ├── DemoTreeMap.java
│   │   └── README.md
│   │
│   └── _14_iterator/
│       ├── DemoIterator.java
│       ├── DemoListIterator.java
│       └── README.md
│
└── README.md
```

Setiap folder contoh memiliki source code Java dan dokumentasi tersendiri untuk memudahkan proses pembelajaran.

## Urutan Pembelajaran yang Disarankan

Untuk mendapatkan pemahaman yang lebih baik, pelajari materi secara berurutan:

1. Mulai dari ArrayList dan operasi dasarnya.
2. Pahami Generic Collection serta perbedaan Array dan ArrayList.
3. Pelajari Set melalui HashSet, TreeSet, dan LinkedHashSet.
4. Lanjutkan ke Queue, PriorityQueue, dan Deque.
5. Pelajari Map melalui HashMap, LinkedHashMap, dan TreeMap.
6. Akhiri dengan Iterator dan ListIterator.

## Referensi

- [Oracle Java Documentation – Collections Framework](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/package-summary.html)
- [Oracle Java Tutorials – Collections](https://docs.oracle.com/javase/tutorial/collections/)

---

<p align="center">
  **Pemrograman Berorientasi Objek (PBO)**
  <br>
  Java Collections Framework – Pertemuan 12
  <br><br>
  <i>Learn, Practice, and Build with Java.</i>
</p>