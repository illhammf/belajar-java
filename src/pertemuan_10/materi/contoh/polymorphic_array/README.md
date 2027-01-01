# Polymorphic Array

## Deskripsi

Contoh ini membahas penerapan Polymorphism menggunakan Array dalam Object-Oriented Programming dengan bahasa pemrograman Java.

Polymorphic Array merupakan penggunaan array bertipe superclass untuk menyimpan objek dari berbagai subclass yang memiliki hubungan inheritance dengan superclass tersebut.

Pada implementasi ini, `Hewan` menjadi superclass, sedangkan `Kucing`, `Anjing`, `Burung`, dan `Sapi` menjadi subclass.

Seluruh objek disimpan dalam satu array bertipe `Hewan[]`. Setiap objek kemudian diproses menggunakan perulangan untuk menampilkan informasi dan perilakunya.

## Tujuan Pembelajaran

- Memahami konsep Polymorphism menggunakan Array.
- Memahami penggunaan array bertipe superclass.
- Menyimpan beberapa objek subclass dalam satu array.
- Memahami hubungan Inheritance dan Method Overriding.
- Menggunakan perulangan untuk mengakses objek.
- Memahami Runtime Polymorphism.

## Studi Kasus

Program daftar hewan yang menampilkan suara dari beberapa jenis hewan.

| Class | Peran | Implementasi `bersuara()` |
|---|---|---|
| `Hewan` | Superclass | Suara umum |
| `Kucing` | Subclass | Meong |
| `Anjing` | Subclass | Guk |
| `Burung` | Subclass | Cuit |
| `Sapi` | Subclass | Moo |

## Struktur Folder

```text
polymorphic_array/
├── Hewan.java
├── Kucing.java
├── Anjing.java
├── Burung.java
├── Sapi.java
├── DemoPolymorphicArray.java
└── README.md
```

## Penjelasan Class

### 1. Hewan.java

Merupakan superclass yang menyimpan atribut `nama` serta menyediakan method `tampilkanInformasi()` dan `bersuara()`.

### 2. Kucing.java

Subclass yang memberikan implementasi khusus pada method `bersuara()` untuk objek kucing.

### 3. Anjing.java

Subclass yang mengimplementasikan method `bersuara()` dengan perilaku suara anjing.

### 4. Burung.java

Subclass yang memberikan implementasi suara khusus burung.

### 5. Sapi.java

Subclass yang memberikan implementasi suara khusus sapi.

### 6. DemoPolymorphicArray.java

Merupakan class utama untuk menjalankan program.

Class ini membuat array bertipe `Hewan[]` yang berisi objek dari berbagai subclass.

Selanjutnya, perulangan `for` digunakan untuk mengakses setiap elemen array dan memanggil method yang tersedia.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Inheritance | Pewarisan dari superclass ke subclass |
| Polymorphism | Satu referensi dapat menunjuk berbagai jenis objek |
| Polymorphic Array | Array superclass yang menyimpan objek subclass |
| Method Overriding | Subclass memberikan implementasi method sendiri |
| `extends` | Menghubungkan subclass dengan superclass |
| `super()` | Memanggil constructor superclass |
| `@Override` | Menandai method yang di-override |
| Array | Menyimpan sekumpulan referensi objek |
| `for` | Mengakses setiap elemen array |

## Implementasi Polymorphic Array

Implementasi utama terdapat pada kode:

```java
Hewan[] daftarHewan = {
    new Kucing("Kitty"),
    new Anjing("Buddy"),
    new Burung("Tweety"),
    new Sapi("Molly")
};
```

Array `daftarHewan` menggunakan tipe superclass `Hewan`, tetapi dapat menampung objek dari beberapa subclass.

Setiap objek dapat menjalankan implementasi method `bersuara()` sesuai dengan jenis objek sebenarnya.

Untuk mengakses seluruh objek, digunakan perulangan:

```java
for (int i = 0; i < daftarHewan.length; i++) {
    daftarHewan[i].bersuara();
}
```

## Cara Menjalankan

Jalankan dari root repository:

```powershell
javac -d out src/pertemuan_10/materi/contoh/polymorphic_array/*.java
```

Kemudian:

```powershell
java -cp out pertemuan_10.materi.contoh.polymorphic_array.DemoPolymorphicArray
```

## Kesimpulan

Polymorphic Array memungkinkan beberapa objek dari subclass berbeda disimpan dalam satu array bertipe superclass.

Dengan memanfaatkan Inheritance, Method Overriding, dan perulangan, program dapat mengelola berbagai objek secara lebih sederhana dan fleksibel.

Konsep ini sangat berguna ketika program memiliki banyak objek dengan struktur dasar yang sama tetapi perilaku yang berbeda.