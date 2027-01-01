# Method Overriding

## Deskripsi

Contoh ini membahas konsep Method Overriding dalam Object-Oriented Programming menggunakan bahasa pemrograman Java.

Method Overriding merupakan mekanisme ketika subclass menyediakan implementasi baru untuk method yang telah didefinisikan oleh superclass.

Pada implementasi ini, `Transportasi` menjadi superclass, sedangkan `Mobil`, `Kapal`, dan `Pesawat` menjadi subclass.

Setiap subclass mengimplementasikan ulang method `bergerak()` sesuai karakteristik transportasinya.

## Tujuan Pembelajaran

- Memahami konsep Method Overriding.
- Memahami penggunaan annotation `@Override`.
- Mengimplementasikan inheritance menggunakan `extends`.
- Memahami hubungan Method Overriding dan Polymorphism.
- Memahami Dynamic Method Dispatch.

## Studi Kasus

Sistem transportasi sederhana yang menggambarkan perbedaan cara bergerak beberapa jenis transportasi.

| Class | Peran | Implementasi `bergerak()` |
|---|---|---|
| `Transportasi` | Superclass | Bergerak secara umum |
| `Mobil` | Subclass | Bergerak di jalan raya |
| `Kapal` | Subclass | Bergerak di perairan |
| `Pesawat` | Subclass | Terbang di udara |

## Struktur Folder

```text
method_overriding/
├── Transportasi.java
├── Mobil.java
├── Kapal.java
├── Pesawat.java
├── DemoMethodOverriding.java
└── README.md
```

## Penjelasan Class

### 1. Transportasi.java

Merupakan superclass yang menyimpan atribut `nama` serta menyediakan method `tampilkanNama()` dan `bergerak()`.

Method `bergerak()` menjadi method dasar yang dapat di-override oleh subclass.

### 2. Mobil.java

Merupakan subclass dari `Transportasi` yang memberikan implementasi khusus pada method `bergerak()` untuk transportasi darat.

### 3. Kapal.java

Merupakan subclass dari `Transportasi` yang mengimplementasikan method `bergerak()` untuk menggambarkan pergerakan transportasi air.

### 4. Pesawat.java

Merupakan subclass dari `Transportasi` yang memberikan implementasi method `bergerak()` untuk transportasi udara.

### 5. DemoMethodOverriding.java

Merupakan class utama untuk menjalankan program.

Program membuat objek `Mobil`, `Kapal`, dan `Pesawat` melalui referensi bertipe `Transportasi`, kemudian memanggil method `bergerak()`.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Inheritance | Pewarisan atribut dan method |
| Method Overriding | Subclass memberikan implementasi method sendiri |
| Polymorphism | Referensi superclass dapat menunjuk objek subclass |
| `extends` | Menghubungkan subclass dengan superclass |
| `super()` | Memanggil constructor superclass |
| `@Override` | Menandai method yang di-override |

## Memahami Annotation @Override

Annotation `@Override` digunakan untuk menunjukkan bahwa sebuah method dimaksudkan untuk meng-override method superclass atau mengimplementasikan method interface.

Contoh:

```java
@Override
public void bergerak() {
    System.out.println(nama + " terbang di udara.");
}
```

Penggunaan annotation ini membantu compiler mendeteksi kesalahan apabila method yang ditulis tidak sesuai dengan method yang hendak di-override.

## Implementasi Polymorphism

Implementasi Polymorphism terlihat pada penggunaan referensi superclass:

```java
Transportasi mobil = new Mobil("Toyota Avanza");
Transportasi kapal = new Kapal("Kapal Ferry");
Transportasi pesawat = new Pesawat("Garuda Indonesia");
```

Ketiga variabel memiliki tipe referensi `Transportasi`, tetapi masing-masing menunjuk objek subclass yang berbeda.

Ketika method `bergerak()` dipanggil, Java menjalankan implementasi berdasarkan jenis objek sebenarnya.

## Cara Menjalankan

Jalankan dari root repository:

```powershell
javac -d out src/pertemuan_10/materi/contoh/method_overriding/*.java
```

Kemudian:

```powershell
java -cp out pertemuan_10.materi.contoh.method_overriding.DemoMethodOverriding
```

## Kesimpulan

Method Overriding memungkinkan subclass mengubah atau menyediakan implementasi khusus terhadap method yang diwarisi dari superclass.

Konsep ini menjadi bagian penting dari Runtime Polymorphism karena memungkinkan method yang sama menghasilkan perilaku berbeda berdasarkan jenis objek yang digunakan.