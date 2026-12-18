# Contoh 09 – PriorityQueue

## Deskripsi

Contoh ini membahas penggunaan `PriorityQueue` dalam Java Collections Framework.

`PriorityQueue` merupakan implementasi interface `Queue` yang mengatur elemen berdasarkan prioritas.

Berbeda dengan Queue biasa yang menggunakan prinsip FIFO (*First In, First Out*), PriorityQueue menentukan elemen yang diproses berdasarkan aturan pengurutan atau comparator.

Secara default, `PriorityQueue` menggunakan *natural ordering*. Untuk tipe angka seperti `Integer`, nilai terkecil akan berada pada prioritas tertinggi.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep PriorityQueue.
2. Memahami perbedaan Queue dan PriorityQueue.
3. Membuat objek PriorityQueue.
4. Menambahkan elemen menggunakan `offer()`.
5. Melihat elemen dengan prioritas tertinggi menggunakan `peek()`.
6. Mengambil elemen berdasarkan prioritas menggunakan `poll()`.
7. Memeriksa jumlah dan kondisi antrean.
8. Memahami pengurutan elemen dalam PriorityQueue.

## Struktur Folder

```text
_09_priorityqueue/
├── DemoPriorityQueue.java
└── README.md
```

## Source Code

File utama:

- [DemoPriorityQueue.java](./DemoPriorityQueue.java)

Program menggunakan `PriorityQueue<Integer>` untuk menyimulasikan antrean angka berdasarkan prioritas.

## Konsep yang Digunakan

### 1. Membuat PriorityQueue

```java
PriorityQueue<Integer> antreanPrioritas = new PriorityQueue<>();
```

Deklarasi tersebut membuat antrean yang menyimpan elemen bertipe `Integer`.

Secara default, PriorityQueue menggunakan urutan alami (*natural ordering*).

Pada tipe angka, nilai terkecil akan menjadi elemen dengan prioritas tertinggi.

### 2. Menambahkan Elemen

```java
antreanPrioritas.offer(4);
antreanPrioritas.offer(2);
antreanPrioritas.offer(5);
antreanPrioritas.offer(1);
antreanPrioritas.offer(3);
```

Method `offer()` digunakan untuk menambahkan elemen ke dalam antrean.

Elemen akan ditempatkan sesuai dengan struktur internal PriorityQueue.

### 3. Melihat Prioritas Tertinggi

```java
antreanPrioritas.peek();
```

Method `peek()` digunakan untuk melihat elemen dengan prioritas tertinggi tanpa menghapusnya.

Jika antrean kosong, method ini mengembalikan `null`.

### 4. Mengambil Elemen Berdasarkan Prioritas

```java
antreanPrioritas.poll();
```

Method `poll()` mengambil sekaligus menghapus elemen dengan prioritas tertinggi.

Pada contoh ini, angka akan diambil mulai dari nilai terkecil hingga terbesar.

### 5. Memproses Seluruh Antrean

```java
while (!antreanPrioritas.isEmpty()) {
    Integer prioritas = antreanPrioritas.poll();

    System.out.println("Memproses prioritas: " + prioritas);
}
```

Perulangan akan berjalan selama antrean masih memiliki elemen.

Setiap iterasi mengambil elemen dengan prioritas tertinggi.

## Alur Program

1. Membuat objek PriorityQueue.
2. Menambahkan beberapa angka secara tidak berurutan.
3. Menampilkan isi PriorityQueue.
4. Memeriksa jumlah elemen.
5. Melihat elemen dengan prioritas tertinggi.
6. Mengambil elemen menggunakan `poll()`.
7. Memproses seluruh elemen berdasarkan prioritas.
8. Memeriksa kondisi antrean setelah seluruh elemen diproses.

## Perbedaan Queue dan PriorityQueue

| Aspek | Queue | PriorityQueue |
|---|---|---|
| Prinsip | FIFO | Berdasarkan prioritas |
| Urutan pengambilan | Berdasarkan urutan masuk | Berdasarkan aturan pengurutan |
| Contoh | Antrean pelanggan | Antrean pekerjaan prioritas |

## Catatan Penting

PriorityQueue tidak menjamin seluruh elemen akan ditampilkan dalam keadaan terurut ketika objeknya dicetak secara langsung.

Prioritas elemen dijamin ketika elemen diakses melalui operasi seperti `peek()` dan `poll()`.

Untuk mengubah aturan prioritas, PriorityQueue dapat dibuat menggunakan `Comparator`.

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi:

```bash
javac -d out src/pertemuan_12/materi/contoh/_09_priorityqueue/DemoPriorityQueue.java
```

Menjalankan:

```bash
java -cp out pertemuan_12.materi.contoh._09_priorityqueue.DemoPriorityQueue
```

## Kesimpulan

`PriorityQueue` merupakan struktur data antrean yang memproses elemen berdasarkan prioritas.

Melalui contoh ini, mahasiswa mempelajari perbedaan antrean FIFO dengan antrean berbasis prioritas serta penggunaan `offer()`, `peek()`, dan `poll()` dalam Java Collections Framework.