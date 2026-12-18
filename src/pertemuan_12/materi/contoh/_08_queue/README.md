# Contoh 08 – Queue

## Deskripsi

Contoh ini membahas penggunaan `Queue` dalam Java Collections Framework.

`Queue` merupakan interface yang digunakan untuk mengelola sekumpulan data dengan prinsip FIFO (*First In, First Out*).

FIFO berarti elemen yang pertama kali dimasukkan ke dalam antrean akan menjadi elemen pertama yang dikeluarkan.

Pada contoh ini, `LinkedList` digunakan sebagai implementasi dari interface `Queue`.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep struktur data Queue.
2. Memahami prinsip FIFO.
3. Membuat objek Queue menggunakan LinkedList.
4. Menambahkan elemen menggunakan `offer()`.
5. Melihat elemen terdepan menggunakan `peek()`.
6. Mengambil dan menghapus elemen menggunakan `poll()`.
7. Memeriksa jumlah dan kondisi antrean.
8. Mengimplementasikan proses pelayanan antrean menggunakan perulangan.

## Struktur Folder

```text
_08_queue/
├── DemoQueue.java
└── README.md
```

## Source Code

File utama:

- [DemoQueue.java](./DemoQueue.java)

Program menggunakan antrean nama mahasiswa sebagai simulasi antrean pelanggan.

## Konsep yang Digunakan

### 1. Membuat Queue

```java
Queue<String> antrean = new LinkedList<>();
```

Deklarasi tersebut membuat objek antrean bertipe `String` dengan menggunakan `LinkedList` sebagai implementasinya.

`Queue` merupakan interface, sehingga objeknya dibuat menggunakan kelas implementasi seperti `LinkedList` atau `ArrayDeque`.

### 2. Menambahkan Elemen

```java
antrean.offer("Ilham");
antrean.offer("Adelia");
antrean.offer("Dafa");
```

Method `offer()` digunakan untuk menambahkan elemen ke bagian belakang antrean.

### 3. Melihat Elemen Terdepan

```java
antrean.peek();
```

Method `peek()` digunakan untuk melihat elemen yang berada di posisi terdepan tanpa menghapusnya.

### 4. Mengambil Elemen

```java
antrean.poll();
```

Method `poll()` mengambil sekaligus menghapus elemen paling depan.

Jika antrean kosong, method ini mengembalikan `null`.

### 5. Memeriksa Jumlah Antrean

```java
antrean.size();
```

Method `size()` digunakan untuk mengetahui jumlah elemen yang tersimpan.

### 6. Memproses Seluruh Antrean

```java
while (!antrean.isEmpty()) {
    String pelanggan = antrean.poll();

    System.out.println("Melayani: " + pelanggan);
}
```

Perulangan akan terus berjalan selama antrean masih memiliki elemen.

Setiap iterasi mengambil dan menghapus elemen paling depan menggunakan `poll()`.

## Alur Program

1. Membuat objek Queue menggunakan LinkedList.
2. Menambahkan beberapa nama menggunakan `offer()`.
3. Menampilkan seluruh isi antrean.
4. Memeriksa jumlah antrean menggunakan `size()`.
5. Melihat elemen terdepan menggunakan `peek()`.
6. Mengambil pelanggan pertama menggunakan `poll()`.
7. Menambahkan pelanggan baru.
8. Melayani seluruh pelanggan menggunakan perulangan `while`.
9. Memeriksa kondisi antrean setelah seluruh pelanggan dilayani.

## Prinsip FIFO

FIFO merupakan singkatan dari *First In, First Out*.

Contoh:

```text
Antrean awal:
[Ilham, Adelia, Dafa, Angga]

Pelanggan pertama dilayani:
Ilham

Sisa antrean:
[Adelia, Dafa, Angga]
```

Elemen yang pertama kali masuk akan menjadi elemen pertama yang keluar.

## Method Queue

| Method | Kegunaan |
|---|---|
| `offer()` | Menambahkan elemen ke antrean |
| `poll()` | Mengambil dan menghapus elemen terdepan |
| `peek()` | Melihat elemen terdepan |
| `size()` | Menghitung jumlah elemen |
| `contains()` | Memeriksa keberadaan elemen |
| `isEmpty()` | Memeriksa apakah antrean kosong |

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_08_queue/DemoQueue.java
```

Menjalankan:

```bash
java -cp out pertemuan_12.materi.contoh._08_queue.DemoQueue
```

## Kesimpulan

`Queue` merupakan struktur data yang digunakan untuk mengelola antrean berdasarkan prinsip FIFO (*First In, First Out*).

Melalui contoh ini, mahasiswa mempelajari cara menambahkan, melihat, mengambil, dan memproses elemen dalam antrean menggunakan Java Collections Framework.