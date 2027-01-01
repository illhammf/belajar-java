# Kuis 3 — Inheritance Person

## Deskripsi

Kuis ini mengimplementasikan konsep Inheritance menggunakan `Person` sebagai superclass.

Berdasarkan instruksi pada PPT Pertemuan 09, mahasiswa diminta membuat inheritance dengan class `Person` sebagai superclass.

Pada implementasi ini, class `Person` menjadi class induk, sedangkan `Student` dan `Teacher` menjadi class turunan.

Masing-masing subclass mewarisi atribut dan method dari superclass serta memiliki atribut dan perilaku tambahan sesuai perannya.

## Tujuan

- Memahami konsep superclass dan subclass.
- Mengimplementasikan inheritance menggunakan `extends`.
- Menggunakan `super()` untuk memanggil constructor superclass.
- Memahami penggunaan access modifier `protected`.
- Mengimplementasikan Hierarchical Inheritance.

## Studi Kasus

Sistem informasi sederhana yang menggambarkan dua jenis peran seseorang:

| Class | Peran | Atribut |
|---|---|---|
| `Person` | Superclass | `name`, `age` |
| `Student` | Subclass | `studentId`, `major` |
| `Teacher` | Subclass | `subject`, `salary` |

## Struktur Folder

```text
soal3/
├── Person.java
├── Student.java
├── Teacher.java
├── DemoPerson.java
└── README.md
```

## Penjelasan Class

### 1. Person.java

Merupakan superclass yang menyimpan atribut umum seseorang, yaitu `name` dan `age`.

Class ini memiliki method `tampilkanInformasi()` untuk menampilkan data umum serta method `perkenalan()` untuk menampilkan informasi perkenalan.

### 2. Student.java

Merupakan subclass dari `Person`.

Class ini mempunyai atribut tambahan `studentId` dan `major` untuk menyimpan informasi mahasiswa.

Constructor menggunakan `super(name, age)` untuk memanggil constructor superclass.

Method `belajar()` menjadi perilaku tambahan khusus mahasiswa.

### 3. Teacher.java

Merupakan subclass kedua dari `Person`.

Class ini mempunyai atribut tambahan `subject` dan `salary` untuk menyimpan informasi pengajar.

Constructor menggunakan `super(name, age)` untuk menginisialisasi atribut yang diwarisi.

Method `mengajar()` menjadi perilaku tambahan khusus pengajar.

### 4. DemoPerson.java

Merupakan class utama yang berisi method `main()`.

Program membuat objek `Student` dan `Teacher`, kemudian memanggil method untuk menampilkan informasi dan perilaku masing-masing objek.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Inheritance | Pewarisan atribut dan method |
| Superclass | Class induk `Person` |
| Subclass | Class turunan `Student` dan `Teacher` |
| Hierarchical Inheritance | Beberapa subclass mewarisi satu superclass |
| `extends` | Menghubungkan subclass dengan superclass |
| `super()` | Memanggil constructor superclass |
| `protected` | Mengizinkan akses atribut dari subclass |
| Constructor | Menginisialisasi objek |

## Cara Menjalankan

Jalankan perintah berikut dari root repository:

```powershell
javac -d out src/pertemuan_09/kuis/soal3/*.java
```

Kemudian jalankan:

```powershell
java -cp out pertemuan_09.kuis.soal3.DemoPerson
```

## Kesimpulan

Melalui kuis ini, konsep Inheritance diterapkan dengan membuat `Person` sebagai superclass dan `Student` serta `Teacher` sebagai subclass.

Kedua subclass dapat menggunakan atribut dan method yang diwarisi dari superclass sekaligus memiliki atribut dan perilaku tambahan sesuai perannya.

Struktur ini merupakan contoh Hierarchical Inheritance karena beberapa subclass mewarisi satu superclass yang sama.