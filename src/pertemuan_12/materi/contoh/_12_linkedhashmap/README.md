# Contoh 12 – LinkedHashMap

## Deskripsi

Contoh ini membahas penggunaan `LinkedHashMap` dalam Java Collections Framework.

`LinkedHashMap` merupakan implementasi interface `Map` yang menyimpan data dalam bentuk pasangan Key-Value dan mempertahankan urutan penyisipan (*insertion order*).

Berbeda dengan `HashMap` yang tidak menjamin urutan iterasi, `LinkedHashMap` mempertahankan urutan berdasarkan pertama kali pasangan Key dimasukkan.

Pada contoh ini, `LinkedHashMap` digunakan untuk menyimpan data mahasiswa berdasarkan NIM.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep LinkedHashMap.
2. Memahami perbedaan HashMap dan LinkedHashMap.
3. Membuat objek LinkedHashMap.
4. Menambahkan pasangan Key-Value menggunakan `put()`.
5. Mengambil data menggunakan `get()`.
6. Memperbarui Value berdasarkan Key.
7. Menghapus pasangan data menggunakan `remove()`.
8. Melakukan iterasi menggunakan `entrySet()`.
9. Memahami urutan penyisipan dalam LinkedHashMap.

## Struktur Folder

```text
_12_linkedhashmap/
├── DemoLinkedHashMap.java
└── README.md
```

## Source Code

File utama:

- [DemoLinkedHashMap.java](./DemoLinkedHashMap.java)

Program menggunakan `Map<String, String>` dengan implementasi `LinkedHashMap` untuk menyimpan NIM dan nama mahasiswa.

Contoh data:

| Key (NIM) | Value (Nama) |
|---|---|
| 2026001 | Ilham |
| 2026002 | Adelia |
| 2026003 | Dafa |
| 2026004 | Angga |

## Konsep yang Digunakan

### 1. Membuat LinkedHashMap

```java
Map<String, String> mahasiswa = new LinkedHashMap<>();
```

Deklarasi tersebut membuat objek Map dengan LinkedHashMap sebagai implementasinya.

- Tipe data pertama (`String`) digunakan untuk Key.
- Tipe data kedua (`String`) digunakan untuk Value.

### 2. Menambahkan Data

```java
mahasiswa.put("2026001", "Ilham");
mahasiswa.put("2026002", "Adelia");
```

Method `put()` digunakan untuk menambahkan pasangan Key-Value.

### 3. Mempertahankan Urutan Penyisipan

```java
mahasiswa.put("2026001", "Ilham");
mahasiswa.put("2026002", "Adelia");
mahasiswa.put("2026003", "Dafa");
```

Ketika dilakukan iterasi menggunakan `entrySet()`, urutan pasangan data akan mengikuti urutan penyisipannya.

### 4. Mengambil Data

```java
mahasiswa.get("2026002");
```

Method `get()` digunakan untuk mengambil Value berdasarkan Key.

### 5. Memperbarui Data

```java
mahasiswa.put("2026002", "Adelia Rizky");
```

Jika Key sudah tersedia, Value akan diperbarui tanpa membuat pasangan Key baru.

Dalam konfigurasi standar, pembaruan Value tidak mengubah urutan penyisipan.

### 6. Menghapus Data

```java
mahasiswa.remove("2026003");
```

Method `remove()` digunakan untuk menghapus pasangan Key-Value berdasarkan Key.

### 7. Menampilkan Seluruh Data

```java
for (Map.Entry<String, String> data : mahasiswa.entrySet()) {
    System.out.println(data.getKey());
    System.out.println(data.getValue());
}
```

Method `entrySet()` digunakan untuk mengakses seluruh pasangan Key-Value.

- `getKey()` mengambil Key.
- `getValue()` mengambil Value.

## Karakteristik LinkedHashMap

1. Key harus unik.
2. Value boleh memiliki nilai yang sama.
3. Mempertahankan urutan penyisipan secara default.
4. Mendukung pencarian berdasarkan Key.
5. Mengizinkan satu Key bernilai `null`.
6. Mengizinkan beberapa Value bernilai `null`.

## Perbedaan HashMap dan LinkedHashMap

| Aspek | HashMap | LinkedHashMap |
|---|---|---|
| Duplikasi Key | Tidak diperbolehkan | Tidak diperbolehkan |
| Duplikasi Value | Diperbolehkan | Diperbolehkan |
| Urutan iterasi | Tidak dijamin | Urutan penyisipan |
| Implementasi | Hash table | Hash table dan linked list |

## Alur Program

1. Membuat objek LinkedHashMap.
2. Menambahkan data mahasiswa berdasarkan NIM.
3. Menampilkan seluruh pasangan Key-Value.
4. Mengambil nama mahasiswa berdasarkan NIM.
5. Memperbarui nama mahasiswa.
6. Menambahkan data mahasiswa baru.
7. Menghapus salah satu data mahasiswa.
8. Menampilkan informasi Map.
9. Memeriksa keberadaan Key dan Value.
10. Menghapus seluruh data.
11. Memeriksa kondisi Map.

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_12_linkedhashmap/DemoLinkedHashMap.java
```

Menjalankan:

```bash
java -cp out pertemuan_12.materi.contoh._12_linkedhashmap.DemoLinkedHashMap
```

## Kesimpulan

`LinkedHashMap` merupakan implementasi Map yang memungkinkan penyimpanan pasangan Key-Value dengan mempertahankan urutan penyisipan.

Melalui contoh ini, mahasiswa mempelajari penggunaan LinkedHashMap serta memahami perbedaannya dengan HashMap.

LinkedHashMap cocok digunakan ketika program membutuhkan pencarian berdasarkan Key sekaligus mempertahankan urutan data saat ditampilkan.