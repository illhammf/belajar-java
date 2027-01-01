# Kuis 1 — Inheritance Employee

## Deskripsi

Kuis ini mengimplementasikan konsep Inheritance menggunakan studi kasus Employee (Pegawai).

Berdasarkan instruksi pada PPT Pertemuan 09, mahasiswa diminta membuat inheritance mengenai Employee dengan menambahkan class turunan lain selain class yang telah diberikan pada contoh materi.

Pada implementasi ini, `Employee` menjadi superclass, sedangkan `Lecturer` dan `Manager` menjadi subclass.

Class `Manager` merupakan class turunan tambahan yang dikembangkan untuk memenuhi instruksi kuis.

## Tujuan

- Memahami konsep superclass dan subclass.
- Mengimplementasikan inheritance menggunakan `extends`.
- Menggunakan `super()` untuk memanggil constructor superclass.
- Memahami penggunaan access modifier `protected`.
- Membuat beberapa subclass dari satu superclass.

## Struktur Folder

```text
soal1/
├── Employee.java
├── Lecturer.java
├── Manager.java
├── DemoEmployee.java
└── README.md
```

## Penjelasan Class

### 1. Employee.java

Merupakan superclass yang menyimpan atribut dasar pegawai, yaitu `salary`.

Atribut menggunakan access modifier `protected` agar dapat diakses langsung oleh subclass.

### 2. Lecturer.java

Merupakan subclass dari `Employee`.

Class ini mempunyai atribut tambahan `benefit` untuk menyimpan informasi tunjangan dosen.

Constructor menggunakan `super(salary)` untuk memanggil constructor superclass.

### 3. Manager.java

Merupakan subclass tambahan dari `Employee`.

Class ini mempunyai atribut `allowance` untuk menyimpan informasi tunjangan manager.

Class ini dibuat sebagai pengembangan dari contoh Employee pada PPT.

### 4. DemoEmployee.java

Merupakan class utama yang berisi method `main()`.

Program membuat objek `Lecturer` dan `Manager`, kemudian menampilkan informasi masing-masing pegawai.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Inheritance | Pewarisan atribut dan method |
| Superclass | Class induk `Employee` |
| Subclass | Class turunan `Lecturer` dan `Manager` |
| `extends` | Menghubungkan subclass dengan superclass |
| `super()` | Memanggil constructor superclass |
| `protected` | Mengizinkan akses dari subclass |

## Cara Menjalankan

Jalankan perintah berikut dari root repository:

```powershell
javac -d out src/pertemuan_09/kuis/soal1/*.java
```

Kemudian jalankan:

```powershell
java -cp out pertemuan_09.kuis.soal1.DemoEmployee
```

## Kesimpulan

Melalui kuis ini, konsep Inheritance diterapkan dengan membuat satu superclass dan beberapa subclass.

Class `Lecturer` dan `Manager` dapat mewarisi atribut `salary` dari `Employee`, sekaligus mempunyai atribut tambahan sesuai kebutuhan masing-masing.

Implementasi ini menunjukkan bahwa satu superclass dapat menjadi induk bagi beberapa subclass dengan karakteristik yang berbeda.