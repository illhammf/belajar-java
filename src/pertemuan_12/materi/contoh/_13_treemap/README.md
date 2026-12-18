# Contoh 13 – TreeMap

## Deskripsi

Contoh ini membahas penggunaan `TreeMap` dalam Java Collections Framework.

`TreeMap` merupakan implementasi interface `NavigableMap` yang juga mengimplementasikan interface `Map`.

TreeMap menyimpan pasangan Key-Value dengan mengurutkan Key berdasarkan aturan pengurutan alami (*natural ordering*) atau `Comparator` yang diberikan.

Pada contoh ini, TreeMap digunakan untuk menyimpan data mahasiswa berdasarkan NIM bertipe Integer.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep TreeMap.
2. Memahami perbedaan HashMap, LinkedHashMap, dan TreeMap.
3. Membuat objek TreeMap.
4. Menambahkan data menggunakan `put()`.
5. Mengambil data menggunakan `get()`.
6. Melakukan iterasi menggunakan `entrySet()`.
7. Memahami pengurutan Key secara otomatis.
8. Mengakses Key terkecil dan terbesar.
9. Menggunakan method navigasi pada TreeMap.

## Struktur Folder

```text
_13_treemap/
├── DemoTreeMap.java
└── README.md
```

## Source Code

File utama:

- [DemoTreeMap.java](./DemoTreeMap.java)

Program menggunakan `TreeMap<Integer, String>` untuk menyimpan NIM dan nama mahasiswa.

## Konsep yang Digunakan

### 1. Membuat TreeMap

```java
Map<Integer, String> mahasiswa = new TreeMap<>();
```

Deklarasi tersebut membuat objek Map menggunakan TreeMap.

- `Integer` digunakan sebagai tipe data Key.
- `String` digunakan sebagai tipe data Value.

### 2. Menambahkan Data

```java
mahasiswa.put(2026004, "Angga");
mahasiswa.put(2026002, "Adelia");
mahasiswa.put(2026001, "Ilham");
```

Method `put()` digunakan untuk menambahkan pasangan Key-Value.

### 3. Mengurutkan Data Berdasarkan Key

TreeMap secara otomatis mengurutkan Key berdasarkan aturan pengurutan yang digunakan.

Pada tipe Integer, Key akan diurutkan dari nilai terkecil hingga terbesar.

Urutan penambahan data tidak memengaruhi urutan iterasi.

### 4. Mengakses Data

```java
mahasiswa.get(2026002);
```

Method `get()` digunakan untuk mengambil Value berdasarkan Key.

### 5. Menampilkan Seluruh Data

```java
for (Map.Entry<Integer, String> data : mahasiswa.entrySet()) {
    System.out.println(data.getKey());
    System.out.println(data.getValue());
}
```

Method `entrySet()` digunakan untuk melakukan iterasi terhadap seluruh pasangan Key-Value.

### 6. Mengakses Key Terkecil dan Terbesar

```java
TreeMap<Integer, String> data = new TreeMap<>();

data.firstKey();
data.lastKey();
```

- `firstKey()` mengambil Key terkecil.
- `lastKey()` mengambil Key terbesar.

### 7. Navigasi Key

TreeMap menyediakan beberapa method untuk mencari Key berdasarkan posisi relatif.

| Method | Kegunaan |
|---|---|
| `lowerKey()` | Mencari Key yang lebih kecil |
| `higherKey()` | Mencari Key yang lebih besar |
| `floorKey()` | Mencari Key yang lebih kecil atau sama |
| `ceilingKey()` | Mencari Key yang lebih besar atau sama |

## Karakteristik TreeMap

1. Key harus unik.
2. Value boleh memiliki nilai yang sama.
3. Key diurutkan berdasarkan natural ordering atau Comparator.
4. Mendukung pencarian berdasarkan Key.
5. Tidak menerima Key bernilai `null` pada pengurutan standar.
6. Value dapat bernilai `null`.

## Perbedaan HashMap, LinkedHashMap, dan TreeMap

| Aspek | HashMap | LinkedHashMap | TreeMap |
|---|---|---|---|
| Key unik | Ya | Ya | Ya |
| Urutan iterasi | Tidak dijamin | Urutan penyisipan | Terurut berdasarkan Key |
| Struktur internal | Hash table | Hash table dan linked list | Red-Black Tree |
| Pencarian berdasarkan Key | Didukung | Didukung | Didukung |

## Alur Program

1. Membuat objek TreeMap.
2. Menambahkan data mahasiswa dengan urutan Key tidak beraturan.
3. Menampilkan seluruh data.
4. Mengamati pengurutan Key secara otomatis.
5. Mengambil data berdasarkan Key.
6. Memeriksa keberadaan Key dan Value.
7. Menambahkan data mahasiswa baru.
8. Menghapus salah satu pasangan data.
9. Mengakses Key terkecil dan terbesar.
10. Menghapus seluruh data.

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_13_treemap/DemoTreeMap.java
```

Menjalankan:

```bash
java -cp out pertemuan_12.materi.contoh._13_treemap.DemoTreeMap
```

## Kesimpulan

`TreeMap` merupakan implementasi Map yang mengurutkan pasangan Key-Value berdasarkan Key.

Melalui contoh ini, mahasiswa mempelajari pengelolaan data terurut, penggunaan method navigasi, serta perbedaan TreeMap dengan HashMap dan LinkedHashMap.