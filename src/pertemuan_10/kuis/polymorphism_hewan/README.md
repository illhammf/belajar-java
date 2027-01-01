# Kuis — Implementasi Polymorphism pada Hewan

## Deskripsi

Program ini merupakan implementasi konsep Polymorphism dalam bahasa pemrograman Java menggunakan studi kasus berbagai jenis hewan.

Program menggunakan `Hewan` sebagai superclass dan tiga subclass, yaitu `Herbivora`, `Karnivora`, dan `Omnivora`.

Setiap subclass memiliki implementasi perilaku yang berbeda, seperti jenis makanan, cara bergerak, cara berkembang biak, dan suara hewan.

Pengguna dapat memilih jenis hewan melalui menu interaktif menggunakan `Scanner`.

## Tujuan

- Memahami konsep Polymorphism dalam OOP.
- Memahami hubungan Inheritance dan Polymorphism.
- Mengimplementasikan Abstract Class dan Abstract Method.
- Memahami Method Overriding menggunakan `@Override`.
- Memahami Runtime Polymorphism.
- Menggunakan superclass reference untuk menunjuk objek subclass.
- Mengimplementasikan input pengguna menggunakan `Scanner`.

## Studi Kasus

Sistem informasi hewan sederhana dengan tiga kategori:

| Class | Contoh | Jenis Makanan | Reproduksi |
|---|---|---|---|
| `Herbivora` | Sapi | Tumbuhan | Vivipar |
| `Karnivora` | Singa | Daging | Vivipar |
| `Omnivora` | Ayam | Tumbuhan dan hewan kecil | Ovipar |

Setiap jenis hewan mempunyai perilaku berbeda meskipun menggunakan method yang sama dari superclass.

## Struktur Folder

```text
polymorphism_hewan/
├── Hewan.java
├── Herbivora.java
├── Karnivora.java
├── Omnivora.java
├── DemoPolymorphismHewan.java
└── README.md
```

## Penjelasan Class

### 1. Hewan.java

Merupakan abstract superclass yang menyimpan atribut umum `nama`.

Class ini menyediakan method `tampilkanNama()` serta beberapa abstract method yang wajib diimplementasikan subclass:

- `makan()`
- `bergerak()`
- `berkembangBiak()`
- `bersuara()`

### 2. Herbivora.java

Subclass yang merepresentasikan hewan pemakan tumbuhan.

Contoh objek yang digunakan adalah Sapi.

Class ini mengimplementasikan perilaku makan tumbuhan, bergerak, berkembang biak, dan mengeluarkan suara.

### 3. Karnivora.java

Subclass yang merepresentasikan hewan pemakan daging.

Contoh objek yang digunakan adalah Singa.

Class ini memberikan implementasi perilaku khusus untuk hewan karnivora.

### 4. Omnivora.java

Subclass yang merepresentasikan hewan pemakan tumbuhan dan hewan.

Contoh objek yang digunakan adalah Ayam.

Class ini memberikan implementasi perilaku khusus untuk hewan omnivora.

### 5. DemoPolymorphismHewan.java

Merupakan class utama yang menjalankan program.

Class ini menggunakan `Scanner` untuk menerima pilihan pengguna dan `switch` untuk menentukan objek hewan yang dibuat.

Variabel bertipe `Hewan` digunakan untuk menampung objek dari subclass yang berbeda.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Polymorphism | Satu tipe referensi dapat menunjuk objek dari subclass berbeda |
| Inheritance | Pewarisan dari superclass ke subclass |
| Abstract Class | Class abstrak yang menjadi dasar subclass |
| Abstract Method | Method yang wajib diimplementasikan subclass |
| Method Overriding | Subclass memberikan implementasi method sendiri |
| `extends` | Menghubungkan subclass dengan superclass |
| `super()` | Memanggil constructor superclass |
| `@Override` | Menandai implementasi ulang method |
| `Scanner` | Menerima input dari pengguna |
| `switch` | Menentukan objek berdasarkan pilihan pengguna |

## Implementasi Polymorphism

Bagian utama implementasi terdapat pada penggunaan referensi superclass:

```java
Hewan hewan = null;

hewan = new Herbivora("Sapi");
```

Variabel `hewan` memiliki tipe `Hewan`, tetapi dapat menunjuk objek `Herbivora`, `Karnivora`, maupun `Omnivora`.

Ketika method dipanggil melalui referensi tersebut, Java menjalankan implementasi yang sesuai dengan objek sebenarnya.

Inilah yang disebut Runtime Polymorphism atau Dynamic Method Dispatch.

## Cara Menjalankan

Jalankan perintah berikut dari root repository:

```powershell
javac -d out src/pertemuan_10/kuis/polymorphism_hewan/*.java
```

Kemudian:

```powershell
java -cp out pertemuan_10.kuis.polymorphism_hewan.DemoPolymorphismHewan
```

## Kesimpulan

Melalui program ini, konsep Polymorphism diterapkan dengan menggunakan satu superclass `Hewan` dan beberapa subclass yang memiliki implementasi perilaku berbeda.

Penggunaan referensi superclass memungkinkan objek dari berbagai subclass diperlakukan melalui tipe yang sama, sementara implementasi method tetap mengikuti objek sebenarnya.

Program ini menunjukkan bagaimana Polymorphism membuat pengembangan program lebih fleksibel, terstruktur, dan mudah dikembangkan.