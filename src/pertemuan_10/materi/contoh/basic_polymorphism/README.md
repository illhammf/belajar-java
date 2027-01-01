# Basic Polymorphism

## Deskripsi

Contoh ini membahas konsep dasar Polymorphism dalam Object-Oriented Programming menggunakan bahasa pemrograman Java.

Polymorphism merupakan kemampuan suatu objek untuk memiliki berbagai bentuk perilaku. Dalam implementasi ini, satu variabel bertipe superclass `Hewan` dapat digunakan untuk menunjuk objek dari beberapa subclass, yaitu `Kucing`, `Anjing`, dan `Burung`.

Masing-masing subclass memberikan implementasi berbeda terhadap method `bersuara()` melalui Method Overriding.

## Tujuan Pembelajaran

- Memahami pengertian Polymorphism.
- Memahami hubungan Inheritance dengan Polymorphism.
- Memahami penggunaan referensi superclass.
- Mengimplementasikan Method Overriding.
- Memahami Runtime Polymorphism.

## Studi Kasus

Program sederhana yang menggambarkan perbedaan suara dari beberapa jenis hewan.

| Class | Peran | Implementasi `bersuara()` |
|---|---|---|
| `Hewan` | Superclass | Suara umum |
| `Kucing` | Subclass | Meong |
| `Anjing` | Subclass | Guk |
| `Burung` | Subclass | Cuit |

## Struktur Folder

```text
basic_polymorphism/
├── Hewan.java
├── Kucing.java
├── Anjing.java
├── Burung.java
├── DemoBasicPolymorphism.java
└── README.md
```

## Penjelasan Class

### 1. Hewan.java

Merupakan superclass yang menyimpan atribut `nama` dan menyediakan method `bersuara()` serta `tampilkanNama()`.

Method `bersuara()` dapat di-override oleh subclass.

### 2. Kucing.java

Merupakan subclass dari `Hewan` yang memberikan implementasi khusus pada method `bersuara()`.

### 3. Anjing.java

Merupakan subclass dari `Hewan` yang mengimplementasikan method `bersuara()` dengan perilaku suara anjing.

### 4. Burung.java

Merupakan subclass dari `Hewan` yang memberikan implementasi suara khusus burung.

### 5. DemoBasicPolymorphism.java

Merupakan class utama untuk menjalankan program.

Variabel `hewan` bertipe superclass `Hewan` digunakan untuk menunjuk objek dari `Kucing`, `Anjing`, dan `Burung`.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Inheritance | Pewarisan dari superclass ke subclass |
| Polymorphism | Satu referensi dapat menunjuk objek subclass berbeda |
| Method Overriding | Subclass menyediakan implementasi method sendiri |
| `extends` | Menghubungkan subclass dengan superclass |
| `super()` | Memanggil constructor superclass |
| `@Override` | Menandai method yang di-override |

## Implementasi Polymorphism

Implementasi utama terdapat pada kode:

```java
Hewan hewan;

hewan = new Kucing("Kitty");
hewan.bersuara();

hewan = new Anjing("Buddy");
hewan.bersuara();

hewan = new Burung("Tweety");
hewan.bersuara();
```

Variabel `hewan` memiliki tipe superclass, tetapi dapat menunjuk objek dari beberapa subclass.

Method `bersuara()` akan menjalankan implementasi sesuai dengan objek yang sedang direferensikan.

Konsep ini disebut Runtime Polymorphism atau Dynamic Method Dispatch.

## Cara Menjalankan

Jalankan dari root repository:

```powershell
javac -d out src/pertemuan_10/materi/contoh/basic_polymorphism/*.java
```

Kemudian:

```powershell
java -cp out pertemuan_10.materi.contoh.basic_polymorphism.DemoBasicPolymorphism
```

## Kesimpulan

Melalui contoh ini, Polymorphism dapat dipahami dengan menggunakan satu referensi superclass untuk menunjuk berbagai objek subclass.

Walaupun method yang dipanggil memiliki nama yang sama, implementasinya dapat menghasilkan perilaku berbeda sesuai dengan jenis objek sebenarnya.

Konsep ini membuat program lebih fleksibel dan menjadi salah satu dasar penting dalam pengembangan aplikasi berbasis Object-Oriented Programming.