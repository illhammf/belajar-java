# Contoh 10 – Deque (Double Ended Queue)

## Deskripsi

Contoh ini membahas penggunaan `Deque` dalam Java Collections Framework.

`Deque` merupakan singkatan dari *Double Ended Queue*, yaitu struktur data antrean dua arah yang memungkinkan penambahan dan penghapusan elemen dari bagian depan maupun belakang.

Pada contoh ini, `ArrayDeque` digunakan sebagai implementasi dari interface `Deque`.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Deque.
2. Memahami perbedaan Queue dan Deque.
3. Membuat objek Deque menggunakan ArrayDeque.
4. Menambahkan elemen dari depan dan belakang.
5. Melihat elemen pada kedua ujung antrean.
6. Menghapus elemen dari depan dan belakang.
7. Memahami penggunaan `add`, `offer`, `peek`, `remove`, dan `poll`.
8. Mengimplementasikan Deque menggunakan perulangan.

## Struktur Folder

```text
_10_deque/
├── DemoDeque.java
└── README.md
```

## Source Code

File utama:

- [DemoDeque.java](./DemoDeque.java)

Program menggunakan `Deque<String>` untuk menyimulasikan antrean dua arah dengan nama mahasiswa.

## Konsep yang Digunakan

### 1. Membuat Deque

```java
Deque<String> antrean = new ArrayDeque<>();
```

Deklarasi tersebut membuat objek Deque dengan `ArrayDeque` sebagai implementasinya.

`Deque` merupakan interface yang mendukung operasi pada kedua ujung antrean.

### 2. Menambahkan Elemen

```java
antrean.addFirst("Ilham");
antrean.addLast("Adelia");
```

- `addFirst()` menambahkan elemen ke bagian depan.
- `addLast()` menambahkan elemen ke bagian belakang.

### 3. Melihat Elemen

```java
antrean.peekFirst();
antrean.peekLast();
```

- `peekFirst()` melihat elemen pertama.
- `peekLast()` melihat elemen terakhir.

Kedua method tersebut tidak menghapus elemen.

### 4. Menghapus Elemen

```java
antrean.removeFirst();
antrean.removeLast();
```

Kedua method digunakan untuk menghapus elemen dari masing-masing ujung Deque.

### 5. Menggunakan Offer

```java
antrean.offerFirst("Budi");
antrean.offerLast("Citra");
```

Method `offerFirst()` dan `offerLast()` digunakan untuk menambahkan elemen dari depan maupun belakang.

### 6. Mengambil Elemen

```java
antrean.pollFirst();
antrean.pollLast();
```

Method tersebut mengambil sekaligus menghapus elemen dari ujung Deque.

Jika Deque kosong, keduanya mengembalikan `null`.

### 7. Memproses Seluruh Elemen

```java
while (!antrean.isEmpty()) {
    System.out.println(antrean.pollFirst());
}
```

Perulangan berjalan selama Deque masih memiliki elemen. Setiap iterasi mengambil elemen dari bagian depan.

## Perbedaan Queue dan Deque

| Aspek | Queue | Deque |
|---|---|---|
| Penambahan | Umumnya dari belakang | Dari depan dan belakang |
| Penghapusan | Umumnya dari depan | Dari depan dan belakang |
| Struktur | Antrean satu arah | Antrean dua arah |
| Contoh | Antrean pelanggan | Antrean dua arah |

## Method Deque

| Method | Kegunaan |
|---|---|
| `addFirst()` | Menambahkan elemen di depan |
| `addLast()` | Menambahkan elemen di belakang |
| `offerFirst()` | Menambahkan elemen di depan |
| `offerLast()` | Menambahkan elemen di belakang |
| `peekFirst()` | Melihat elemen depan |
| `peekLast()` | Melihat elemen belakang |
| `removeFirst()` | Menghapus elemen depan |
| `removeLast()` | Menghapus elemen belakang |
| `pollFirst()` | Mengambil dan menghapus elemen depan |
| `pollLast()` | Mengambil dan menghapus elemen belakang |

## Catatan Penting

`ArrayDeque` merupakan salah satu implementasi Deque yang dapat digunakan untuk operasi antrean dua arah maupun stack.

`ArrayDeque` tidak mengizinkan penyimpanan elemen `null`.

Perbedaan perilaku method:
- Method `add` dan `remove` dapat menghasilkan exception ketika operasi gagal.
- Method `offer` dan `poll` menggunakan nilai kembalian untuk menunjukkan keberhasilan atau kondisi antrean kosong.

## Alur Program

1. Membuat objek Deque menggunakan ArrayDeque.
2. Menambahkan elemen dari depan dan belakang.
3. Menampilkan isi Deque.
4. Melihat elemen depan dan belakang.
5. Menghapus elemen dari kedua ujung.
6. Menambahkan elemen baru.
7. Mengambil seluruh elemen menggunakan `pollFirst()`.
8. Memeriksa kondisi Deque setelah seluruh elemen diambil.

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_10_deque/DemoDeque.java
```

Menjalankan:

```bash
java -cp out pertemuan_12.materi.contoh._10_deque.DemoDeque
```

## Kesimpulan

`Deque` merupakan struktur data antrean dua arah yang memungkinkan penambahan dan penghapusan elemen dari bagian depan maupun belakang.

Melalui contoh ini, mahasiswa mempelajari fleksibilitas Deque serta penggunaan `ArrayDeque` sebagai implementasi interface Deque dalam Java Collections Framework.