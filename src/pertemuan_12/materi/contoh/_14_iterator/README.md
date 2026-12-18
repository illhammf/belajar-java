# Contoh 14 – Iterator dan ListIterator

## Deskripsi

Contoh ini membahas penggunaan `Iterator` dan `ListIterator` dalam Java Collections Framework.

Iterator digunakan untuk menelusuri elemen dalam sebuah Collection secara berurutan.

`Iterator` mendukung penelusuran satu arah, sedangkan `ListIterator` menyediakan kemampuan penelusuran dua arah khusus untuk Collection bertipe List.

Pada contoh ini terdapat dua program:

1. `DemoIterator.java` – mempelajari iterasi satu arah dan penghapusan elemen.
2. `DemoListIterator.java` – mempelajari iterasi dua arah, penambahan, dan pembaruan elemen.

## Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep Iterator.
2. Memahami konsep ListIterator.
3. Membuat Iterator menggunakan `iterator()`.
4. Membuat ListIterator menggunakan `listIterator()`.
5. Menelusuri elemen menggunakan `hasNext()` dan `next()`.
6. Menghapus elemen menggunakan `remove()`.
7. Melakukan iterasi mundur menggunakan `previous()`.
8. Memperbarui elemen menggunakan `set()`.
9. Menambahkan elemen menggunakan `add()`.
10. Memahami perbedaan Iterator dan ListIterator.

## Struktur Folder

```text
_14_iterator/
├── DemoIterator.java
├── DemoListIterator.java
└── README.md
```

## Source Code

- [DemoIterator.java](./DemoIterator.java)
- [DemoListIterator.java](./DemoListIterator.java)

## 1. DemoIterator

### Konsep

`Iterator` merupakan mekanisme untuk menelusuri elemen Collection secara berurutan.

### Membuat Iterator

```java
Iterator<String> iterator = mahasiswa.iterator();
```

Method `iterator()` digunakan untuk mendapatkan objek Iterator dari Collection.

### Melakukan Iterasi

```java
while (iterator.hasNext()) {
    String nama = iterator.next();
    System.out.println(nama);
}
```

- `hasNext()` memeriksa apakah masih terdapat elemen berikutnya.
- `next()` mengambil elemen berikutnya.

### Menghapus Elemen

```java
if (nama.equals("Dafa")) {
    iterator.remove();
}
```

Method `remove()` digunakan untuk menghapus elemen terakhir yang dikembalikan oleh Iterator.

Penghapusan melalui Iterator memungkinkan elemen dihapus selama proses iterasi tanpa memodifikasi List secara langsung.

## 2. DemoListIterator

### Konsep

`ListIterator` merupakan iterator khusus untuk List yang mendukung penelusuran elemen dalam dua arah.

### Membuat ListIterator

```java
ListIterator<String> iterator = mahasiswa.listIterator();
```

Method `listIterator()` digunakan untuk memperoleh objek ListIterator.

### Iterasi Maju

```java
while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

Penelusuran dimulai dari awal hingga akhir List.

### Iterasi Mundur

```java
while (iterator.hasPrevious()) {
    System.out.println(iterator.previous());
}
```

Penelusuran dilakukan dari posisi iterator saat ini menuju elemen sebelumnya.

### Memperbarui Elemen

```java
iterator.set("Dafa Firmansyah");
```

Method `set()` digunakan untuk mengganti elemen terakhir yang dikembalikan oleh `next()` atau `previous()`.

### Menambahkan Elemen

```java
iterator.add("Citra");
```

Method `add()` digunakan untuk menyisipkan elemen pada posisi iterator saat ini.

## Perbandingan Iterator dan ListIterator

| Aspek | Iterator | ListIterator |
|---|---|---|
| Arah iterasi | Satu arah | Dua arah |
| `hasNext()` | Ya | Ya |
| `next()` | Ya | Ya |
| `hasPrevious()` | Tidak | Ya |
| `previous()` | Tidak | Ya |
| `add()` | Tidak | Ya |
| `set()` | Tidak | Ya |
| `remove()` | Ya | Ya |
| Dukungan | Collection secara umum | List |

## Catatan Penting

1. Iterator digunakan untuk menelusuri elemen Collection.
2. ListIterator hanya digunakan pada implementasi List.
3. `next()` dan `previous()` mengubah posisi iterator.
4. `remove()` hanya dapat digunakan setelah pemanggilan `next()` atau `previous()` yang valid dan hanya sekali untuk setiap elemen yang dikembalikan.
5. `set()` juga harus didahului pemanggilan `next()` atau `previous()` yang valid.
6. `add()` menyisipkan elemen pada posisi iterator saat ini.

## Alur Program

### DemoIterator

1. Membuat ArrayList.
2. Menambahkan beberapa nama mahasiswa.
3. Membuat objek Iterator.
4. Menampilkan seluruh elemen.
5. Menghapus mahasiswa bernama Dafa menggunakan Iterator.
6. Menampilkan hasil penghapusan.

### DemoListIterator

1. Membuat ArrayList.
2. Menambahkan beberapa nama mahasiswa.
3. Membuat objek ListIterator.
4. Melakukan iterasi maju.
5. Melakukan iterasi mundur.
6. Memperbarui nama Dafa.
7. Menambahkan nama Citra.
8. Menampilkan hasil perubahan.

## Menjalankan Program

Pastikan terminal berada di root repository.

Kompilasi kedua file:

```bash
javac -d out src/pertemuan_12/materi/contoh/_14_iterator/*.java
```

Menjalankan DemoIterator:

```bash
java -cp out pertemuan_12.materi.contoh._14_iterator.DemoIterator
```

Menjalankan DemoListIterator:

```bash
java -cp out pertemuan_12.materi.contoh._14_iterator.DemoListIterator
```

## Kesimpulan

Iterator dan ListIterator merupakan mekanisme penting untuk menelusuri elemen dalam Java Collections Framework.

Iterator mendukung iterasi satu arah, sedangkan ListIterator menyediakan kemampuan iterasi dua arah serta operasi penambahan dan pembaruan elemen.

Melalui kedua contoh ini, mahasiswa mempelajari cara mengelola elemen Collection dengan iterator secara lebih fleksibel.