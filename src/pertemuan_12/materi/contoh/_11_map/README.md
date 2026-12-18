# Contoh 11 – Map (Key-Value)

## Deskripsi

Contoh ini membahas penggunaan `Map` dalam Java Collections Framework.

`Map` merupakan struktur penyimpanan data yang menggunakan pasangan *Key-Value* (kunci dan nilai).

Setiap Key harus unik, sedangkan Value dapat memiliki nilai yang sama. Jika sebuah Key dimasukkan kembali menggunakan `put()`, Value yang sebelumnya tersimpan pada Key tersebut akan diperbarui.

Pada contoh ini, `HashMap` digunakan sebagai implementasi interface `Map` untuk menyimpan data mahasiswa berdasarkan NIM.

**Catatan:** `Map` merupakan bagian dari Java Collections Framework, tetapi bukan turunan dari interface `Collection`.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Key-Value.
2. Memahami interface `Map`.
3. Membuat objek `HashMap`.
4. Menambahkan data menggunakan `put()`.
5. Mengambil data menggunakan `get()`.
6. Memperbarui data berdasarkan Key.
7. Menghapus data menggunakan `remove()`.
8. Memeriksa Key dan Value.
9. Melakukan iterasi menggunakan `entrySet()`.
10. Mengakses seluruh Key dan Value.

## Struktur Folder

```text
_11_map/
├── DemoMap.java
└── README.md
```

## Source Code

File utama:

- [DemoMap.java](./DemoMap.java)

Program menggunakan `Map<String, String>` untuk menyimpan NIM dan nama mahasiswa.

Contoh data:

| Key (NIM) | Value (Nama) |
|---|---|
| 2026001 | Ilham |
| 2026002 | Adelia |
| 2026003 | Dafa |
| 2026004 | Angga |

## Konsep yang Digunakan

### 1. Membuat Map

```java
Map<String, String> mahasiswa = new HashMap<>();
```

Deklarasi tersebut membuat objek Map dengan implementasi HashMap.

- `String` pertama merupakan tipe data Key.
- `String` kedua merupakan tipe data Value.

### 2. Menambahkan Data

```java
mahasiswa.put("2026001", "Ilham");
mahasiswa.put("2026002", "Adelia");
```

Method `put()` digunakan untuk menambahkan pasangan Key-Value.

### 3. Mengambil Data

```java
mahasiswa.get("2026001");
```

Method `get()` digunakan untuk mengambil Value berdasarkan Key yang diberikan.

Jika Key tidak ditemukan, method ini mengembalikan `null`.

### 4. Memeriksa Data

```java
mahasiswa.containsKey("2026001");
mahasiswa.containsValue("Ilham");
```

- `containsKey()` memeriksa apakah Key tersedia.
- `containsValue()` memeriksa apakah Value tersedia.

### 5. Memperbarui Data

```java
mahasiswa.put("2026001", "Ilham Firmansyah");
```

Jika Key sudah tersedia, `put()` akan mengganti Value lama dengan Value baru.

### 6. Menghapus Data

```java
mahasiswa.remove("2026004");
```

Method `remove()` menghapus pasangan Key-Value berdasarkan Key.

### 7. Menampilkan Seluruh Data

```java
for (Map.Entry<String, String> data : mahasiswa.entrySet()) {
    System.out.println(data.getKey());
    System.out.println(data.getValue());
}
```

Method `entrySet()` menghasilkan kumpulan pasangan Key-Value yang dapat diiterasi.

`getKey()` digunakan untuk mengambil Key, sedangkan `getValue()` digunakan untuk mengambil Value.

### 8. Mengakses Key dan Value

```java
mahasiswa.keySet();
mahasiswa.values();
```

- `keySet()` menghasilkan kumpulan Key.
- `values()` menghasilkan kumpulan Value.

## Method Map

| Method | Kegunaan |
|---|---|
| `put()` | Menambahkan atau memperbarui pasangan data |
| `get()` | Mengambil Value berdasarkan Key |
| `remove()` | Menghapus pasangan data |
| `containsKey()` | Memeriksa keberadaan Key |
| `containsValue()` | Memeriksa keberadaan Value |
| `keySet()` | Mengambil seluruh Key |
| `values()` | Mengambil seluruh Value |
| `entrySet()` | Mengambil seluruh pasangan Key-Value |
| `size()` | Menghitung jumlah pasangan |
| `clear()` | Menghapus seluruh data |
| `isEmpty()` | Memeriksa kondisi Map |

## Karakteristik HashMap

1. Key harus unik.
2. Value boleh memiliki nilai yang sama.
3. Tidak menjamin urutan iterasi.
4. Mengizinkan satu Key bernilai `null`.
5. Mengizinkan beberapa Value bernilai `null`.

## Alur Program

1. Membuat objek Map menggunakan HashMap.
2. Menambahkan data mahasiswa berdasarkan NIM.
3. Mengambil nama mahasiswa berdasarkan NIM.
4. Memeriksa keberadaan Key dan Value.
5. Menampilkan seluruh pasangan Key-Value.
6. Memperbarui nama mahasiswa.
7. Menghapus salah satu data.
8. Menampilkan informasi Map.
9. Menghapus seluruh data.
10. Memeriksa apakah Map kosong.

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_11_map/DemoMap.java
```

Menjalankan:

```bash
java -cp out pertemuan_12.materi.contoh._11_map.DemoMap
```

## Kesimpulan

`Map` merupakan struktur penyimpanan data berdasarkan pasangan Key-Value.

Melalui contoh ini, mahasiswa mempelajari penggunaan `HashMap`, mulai dari menambahkan, mengambil, memperbarui, menghapus, hingga menampilkan pasangan data.

Konsep Map sangat berguna ketika program membutuhkan pencarian informasi berdasarkan kunci tertentu, seperti NIM mahasiswa, kode produk, atau ID pengguna.