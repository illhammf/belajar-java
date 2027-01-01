# Kuis 2 — Inheritance Fruits

## Deskripsi

Kuis ini mengimplementasikan konsep Inheritance menggunakan `Fruits` sebagai superclass.

Berdasarkan instruksi pada PPT Pertemuan 09, mahasiswa diminta membuat inheritance dengan class `Fruits` sebagai superclass.

Pada implementasi ini, class `Fruits` menjadi class induk, sedangkan `Apple` dan `Banana` menjadi class turunan.

Masing-masing subclass mewarisi atribut dan method dari superclass serta memiliki atribut tambahan sesuai karakteristik buah.

## Tujuan

- Memahami konsep superclass dan subclass.
- Mengimplementasikan inheritance menggunakan `extends`.
- Menggunakan `super()` untuk memanggil constructor superclass.
- Memahami penggunaan access modifier `protected`.
- Mengimplementasikan Hierarchical Inheritance.

## Studi Kasus

Sistem informasi buah sederhana yang terdiri dari:

| Class | Peran | Atribut |
|---|---|---|
| `Fruits` | Superclass | `name`, `color` |
| `Apple` | Subclass | `taste` |
| `Banana` | Subclass | `length` |

## Struktur Folder

```text
soal2/
├── Fruits.java
├── Apple.java
├── Banana.java
├── DemoFruits.java
└── README.md
```

## Penjelasan Class

### 1. Fruits.java

Merupakan superclass yang menyimpan atribut umum buah, yaitu `name` dan `color`.

Class ini juga mempunyai method `tampilkanInformasi()` untuk menampilkan informasi umum serta method `tumbuh()` untuk menggambarkan proses pertumbuhan buah.

### 2. Apple.java

Merupakan subclass dari `Fruits`.

Class ini memiliki atribut tambahan `taste` untuk menyimpan informasi rasa buah apel.

Constructor menggunakan `super(name, color)` untuk memanggil constructor superclass.

### 3. Banana.java

Merupakan subclass kedua dari `Fruits`.

Class ini memiliki atribut tambahan `length` untuk menyimpan informasi panjang buah pisang.

Sama seperti `Apple`, constructor menggunakan `super(name, color)` untuk menginisialisasi atribut yang diwarisi.

### 4. DemoFruits.java

Merupakan class utama yang berisi method `main()`.

Program membuat objek `Apple` dan `Banana`, kemudian memanggil method untuk menampilkan informasi dan karakteristik masing-masing buah.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Inheritance | Pewarisan atribut dan method |
| Superclass | Class induk `Fruits` |
| Subclass | Class turunan `Apple` dan `Banana` |
| Hierarchical Inheritance | Beberapa subclass mewarisi satu superclass |
| `extends` | Menghubungkan subclass dengan superclass |
| `super()` | Memanggil constructor superclass |
| `protected` | Mengizinkan akses atribut dari subclass |
| Constructor | Menginisialisasi objek |

## Cara Menjalankan

Jalankan perintah berikut dari root repository:

```powershell
javac -d out src/pertemuan_09/kuis/soal2/*.java
```

Kemudian jalankan:

```powershell
java -cp out pertemuan_09.kuis.soal2.DemoFruits
```

## Kesimpulan

Melalui kuis ini, konsep Inheritance diterapkan dengan membuat `Fruits` sebagai superclass dan `Apple` serta `Banana` sebagai subclass.

Kedua subclass dapat menggunakan atribut dan method yang diwarisi dari superclass, sekaligus memiliki atribut tambahan sesuai karakteristik masing-masing.

Struktur ini merupakan contoh Hierarchical Inheritance karena beberapa subclass mewarisi satu superclass yang sama.