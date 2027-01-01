# Pertemuan 09 — Inheritance (Basic & Detail)

## Deskripsi

Pertemuan 09 membahas salah satu konsep utama dalam Object-Oriented Programming (OOP), yaitu **Inheritance (Pewarisan)** menggunakan bahasa pemrograman Java.

Inheritance merupakan mekanisme yang memungkinkan sebuah class mewarisi atribut (field) dan method dari class lain. Class yang mewarisi disebut **Subclass (Child Class)**, sedangkan class yang diwarisi disebut **Superclass (Parent Class)**.

Melalui konsep ini, program dapat menggunakan kembali kode yang sudah tersedia, mengurangi duplikasi, serta mengembangkan class baru berdasarkan karakteristik class yang sudah ada.

Materi ini mencakup konsep dasar Inheritance, berbagai jenis pewarisan, implementasi menggunakan Java, serta latihan melalui studi kasus.

## Tujuan Pembelajaran

Setelah menyelesaikan materi ini, diharapkan mahasiswa mampu:

1. Memahami konsep dasar Inheritance dalam Object-Oriented Programming.
2. Memahami hubungan antara Superclass dan Subclass.
3. Mengimplementasikan pewarisan menggunakan keyword `extends`.
4. Memahami penggunaan constructor dan keyword `super()`.
5. Memahami berbagai jenis Inheritance dalam Java.
6. Mengimplementasikan Inheritance menggunakan class dan interface.
7. Memahami konsep Method Overriding.
8. Menerapkan Inheritance dalam sebuah studi kasus menggunakan Java.

---

## Daftar Materi

### 1. Pengertian Inheritance

Inheritance adalah salah satu fitur utama OOP yang memungkinkan sebuah class baru dibuat berdasarkan class yang sudah ada.

Class turunan dapat menggunakan kembali atribut dan method dari class induknya serta menambahkan atribut dan method baru sesuai kebutuhan.

**Istilah penting:**

| Istilah | Penjelasan |
|---|---|
| Class | Cetak biru atau template untuk membuat objek |
| Superclass | Class induk yang fitur-fiturnya diwariskan |
| Subclass | Class turunan yang mewarisi fitur dari superclass |
| Inheritance | Mekanisme pewarisan atribut dan method |
| `extends` | Keyword untuk melakukan pewarisan class |
| `super` | Keyword untuk mengakses anggota atau constructor superclass |

### 2. Mengapa Inheritance Dibutuhkan?

Inheritance memiliki beberapa kegunaan dalam pengembangan program:

- **Code Reusability:** Menggunakan kembali kode yang sudah dibuat dalam superclass.
- **Method Overriding:** Memungkinkan subclass memberikan implementasi method yang berbeda.
- **Abstraction:** Mendukung pengembangan struktur class yang lebih terorganisasi dan dapat dikombinasikan dengan konsep abstraksi.

### 3. Keyword `extends`

Keyword `extends` digunakan untuk menyatakan bahwa suatu class merupakan turunan dari class lain.

Contoh:

```java
public class Kucing extends Hewan {
    // Atribut dan method tambahan
}
```

Pada contoh tersebut, `Kucing` merupakan subclass dari `Hewan`.

### 4. Constructor dan Keyword `super()`

Keyword `super()` digunakan untuk memanggil constructor superclass.

Contoh:

```java
public class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }
}

public class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }
}
```

Pemanggilan `super(nama)` memastikan constructor superclass dijalankan untuk menginisialisasi atribut yang diwariskan.

### 5. Access Modifier dalam Inheritance

Access modifier menentukan tingkat akses terhadap atribut dan method.

| Modifier | Keterangan |
|---|---|
| `public` | Dapat diakses dari berbagai class |
| `protected` | Dapat diakses oleh subclass dan class dalam package yang sama |
| `private` | Hanya dapat diakses langsung dari dalam class yang mendeklarasikannya |
| Default | Dapat diakses oleh class dalam package yang sama |

### 6. Jenis-Jenis Inheritance

Dalam materi ini, terdapat beberapa jenis Inheritance yang perlu dipahami:

| Jenis | Penjelasan |
|---|---|
| Single Inheritance | Satu subclass mewarisi satu superclass |
| Multilevel Inheritance | Pewarisan dilakukan secara bertingkat |
| Hierarchical Inheritance | Beberapa subclass mewarisi satu superclass |
| Multiple Inheritance | Satu subclass memperoleh fitur dari beberapa sumber pewarisan |
| Hybrid Inheritance | Gabungan dari dua atau lebih jenis inheritance |

**Catatan Java:**

Java tidak mendukung pewarisan langsung dari beberapa class sekaligus. Namun, implementasi beberapa kemampuan dapat dilakukan melalui interface menggunakan keyword `implements`.

---

## Contoh Implementasi Materi

Seluruh contoh program disimpan dalam folder `materi/contoh/`. Urutan belajar, penjelasan `super(...)`, dan perintah untuk menjalankan semuanya tersedia di [README Materi](./materi/README.md).

| No. | Materi | Folder |
|---|---|---|
| 1 | Single Inheritance | `single_inheritance/` |
| 2 | Multilevel Inheritance | `multilevel_inheritance/` |
| 3 | Hierarchical Inheritance | `hierarchical_inheritance/` |
| 4 | Multiple Inheritance | `multiple_inheritance/` |
| 5 | Hybrid Inheritance | `hybrid_inheritance/` |
| 6 | Method Overriding | `method_overriding/` |

### 1. Single Inheritance

Mempelajari pewarisan sederhana dari satu superclass ke satu subclass.

Studi kasus menggunakan class `Kendaraan` sebagai superclass dan `Mobil` sebagai subclass.

Konsep yang dipelajari:
- `extends`
- Superclass dan Subclass
- Pewarisan atribut dan method
- Access modifier `protected`

### 2. Multilevel Inheritance

Mempelajari pewarisan secara bertingkat, ketika sebuah subclass dapat menjadi superclass bagi class lainnya.

Studi kasus menggunakan struktur:

`Organisme → Hewan → Kucing`

Konsep yang dipelajari:
- Pewarisan bertingkat
- Constructor chaining
- Pemanggilan `super()`
- Penggunaan kembali method dari beberapa tingkatan superclass

### 3. Hierarchical Inheritance

Mempelajari kondisi ketika beberapa subclass mewarisi satu superclass yang sama.

Studi kasus menggunakan class `Pegawai` sebagai superclass, dengan `Manager`, `Developer`, dan `Designer` sebagai subclass.

Konsep yang dipelajari:
- Satu superclass dengan beberapa subclass
- Pewarisan atribut dan method
- Penambahan atribut khusus pada subclass

### 4. Multiple Inheritance

Mempelajari konsep pewarisan berganda menggunakan interface.

Studi kasus menggunakan:
- `Kamera` sebagai interface.
- `PemutarMusik` sebagai interface.
- `Smartphone` sebagai class yang mengimplementasikan kedua interface.

Konsep yang dipelajari:
- Interface
- `implements`
- Implementasi beberapa interface
- `@Override`

**Catatan:** Java tidak mengizinkan sebuah class melakukan `extends` terhadap beberapa class sekaligus. Penggunaan beberapa interface menjadi salah satu cara untuk memperoleh kemampuan dari beberapa kontrak.

### 5. Hybrid Inheritance

Mempelajari kombinasi beberapa pola inheritance dalam satu struktur program.

Studi kasus menggunakan:
- `Perangkat` sebagai superclass.
- `Komputer` sebagai subclass dari `Perangkat`.
- `Laptop` sebagai subclass dari `Komputer`.
- `BisaDibawa` dan `BisaDiisiDaya` sebagai interface.

Konsep yang dipelajari:
- Kombinasi Multilevel Inheritance
- Implementasi beberapa interface
- `extends` dan `implements`
- Constructor chaining

### 6. Method Overriding

Mempelajari cara subclass memberikan implementasi sendiri terhadap method yang diwarisi dari superclass.

Studi kasus menggunakan sistem pembayaran:
- `Pembayaran` sebagai superclass.
- `PembayaranTunai` sebagai subclass.
- `PembayaranTransfer` sebagai subclass.

Konsep yang dipelajari:
- Method Overriding
- Annotation `@Override`
- Perbedaan Overriding dan Overloading
- Perilaku method pada subclass

---

## Kuis Pertemuan 09

Kuis pada pertemuan ini mengacu pada tiga soal latihan di bagian akhir PPT Inheritance.

Seluruh soal diimplementasikan menggunakan Java dengan konsep pewarisan.

| No. | Kuis | Konsep |
|---|---|---|
| 1 | Inheritance Employee | Superclass dan beberapa subclass |
| 2 | Inheritance Fruits | Hierarchical Inheritance |
| 3 | Inheritance Person | Hierarchical Inheritance |

### Kuis 1 — Employee

**Instruksi:** Buatlah inheritance mengenai Employee dengan menambahkan class turunan lain selain class yang sudah diberikan pada contoh materi.

Implementasi:
- `Employee` sebagai superclass.
- `Lecturer` sebagai subclass.
- `Manager` sebagai subclass tambahan.

Atribut:
- `Employee`: `salary`
- `Lecturer`: `benefit`
- `Manager`: `allowance`

Lokasi: `kuis/soal1/`

### Kuis 2 — Fruits

**Instruksi:** Buatlah inheritance mengenai Fruits sebagai superclass.

Implementasi:
- `Fruits` sebagai superclass.
- `Apple` sebagai subclass.
- `Banana` sebagai subclass.

Atribut:
- `Fruits`: `name`, `color`
- `Apple`: `taste`
- `Banana`: `length`

Lokasi: `kuis/soal2/`

### Kuis 3 — Person

**Instruksi:** Buatlah inheritance mengenai Person sebagai superclass.

Implementasi:
- `Person` sebagai superclass.
- `Student` sebagai subclass.
- `Teacher` sebagai subclass.

Atribut:
- `Person`: `name`, `age`
- `Student`: `studentId`, `major`
- `Teacher`: `subject`, `salary`

Lokasi: `kuis/soal3/`

---

## Struktur Folder

```text
pertemuan_09/
├── materi/
│   ├── contoh/
│   │   ├── single_inheritance/
│   │   │   ├── Kendaraan.java
│   │   │   ├── Mobil.java
│   │   │   ├── DemoSingleInheritance.java
│   │   │   └── README.md
│   │   │
│   │   ├── multilevel_inheritance/
│   │   │   ├── Organisme.java
│   │   │   ├── Hewan.java
│   │   │   ├── Kucing.java
│   │   │   ├── DemoMultilevelInheritance.java
│   │   │   └── README.md
│   │   │
│   │   ├── hierarchical_inheritance/
│   │   │   ├── Pegawai.java
│   │   │   ├── Manager.java
│   │   │   ├── Developer.java
│   │   │   ├── Designer.java
│   │   │   ├── DemoHierarchicalInheritance.java
│   │   │   └── README.md
│   │   │
│   │   ├── multiple_inheritance/
│   │   │   ├── Kamera.java
│   │   │   ├── PemutarMusik.java
│   │   │   ├── Smartphone.java
│   │   │   ├── DemoMultipleInheritance.java
│   │   │   └── README.md
│   │   │
│   │   ├── hybrid_inheritance/
│   │   │   ├── Perangkat.java
│   │   │   ├── Komputer.java
│   │   │   ├── BisaDibawa.java
│   │   │   ├── BisaDiisiDaya.java
│   │   │   ├── Laptop.java
│   │   │   ├── DemoHybridInheritance.java
│   │   │   └── README.md
│   │   │
│   │   └── method_overriding/
│   │       ├── Pembayaran.java
│   │       ├── PembayaranTunai.java
│   │       ├── PembayaranTransfer.java
│   │       ├── DemoMethodOverriding.java
│   │       └── README.md
│   │
│   └── README.md
│
├── kuis/
│   ├── soal1/
│   │   ├── Employee.java
│   │   ├── Lecturer.java
│   │   ├── Manager.java
│   │   ├── DemoEmployee.java
│   │   └── README.md
│   │
│   ├── soal2/
│   │   ├── Fruits.java
│   │   ├── Apple.java
│   │   ├── Banana.java
│   │   ├── DemoFruits.java
│   │   └── README.md
│   │
│   └── soal3/
│       ├── Person.java
│       ├── Student.java
│       ├── Teacher.java
│       ├── DemoPerson.java
│       └── README.md
│
├── README.md
└── Modul Praktikum 8-9 - Inheritance (Basic  Detail).pdf
```

Setiap folder contoh dan kuis memiliki README masing-masing yang menjelaskan deskripsi, struktur class, konsep Java, serta cara menjalankan program.

---

## Teknologi dan Tools

| Teknologi / Tools | Keterangan |
|---|---|
| Java JDK 25 | Bahasa dan lingkungan pengembangan |
| Visual Studio Code | Code editor |
| Extension Pack for Java | Dukungan pengembangan Java |
| PowerShell | Terminal untuk menjalankan program |

## Cara Menjalankan Program

Pastikan Java JDK telah terpasang dan dapat dijalankan melalui terminal.

Periksa versi Java:

```powershell
java -version
javac -version
```

### Contoh Menjalankan Program Materi

Dari root repository, jalankan:

```powershell
javac -d out src/pertemuan_09/materi/contoh/single_inheritance/*.java
```

Kemudian:

```powershell
java -cp out pertemuan_09.materi.contoh.single_inheritance.DemoSingleInheritance
```

### Contoh Menjalankan Program Kuis

Untuk menjalankan kuis Employee:

```powershell
javac -d out src/pertemuan_09/kuis/soal1/*.java
```

Kemudian:

```powershell
java -cp out pertemuan_09.kuis.soal1.DemoEmployee
```

**Catatan:** Setiap contoh program dapat dikompilasi secara terpisah karena memiliki package dan class utama masing-masing.

---

## Progress Pembelajaran

| No. | Materi | Status |
|---|---|---|
| 1 | Pengertian Inheritance | Selesai |
| 2 | Superclass dan Subclass | Selesai |
| 3 | Keyword `extends` dan `super` | Selesai |
| 4 | Single Inheritance | Selesai |
| 5 | Multilevel Inheritance | Selesai |
| 6 | Hierarchical Inheritance | Selesai |
| 7 | Multiple Inheritance | Selesai |
| 8 | Hybrid Inheritance | Selesai |
| 9 | Method Overriding | Selesai |
| 10 | Kuis Employee | Selesai |
| 11 | Kuis Fruits | Selesai |
| 12 | Kuis Person | Selesai |

## Referensi Materi

Materi pembelajaran mengacu pada:

**Week 8-9 — Inheritance (Basic & Detail)**  
Mata Kuliah: Object Oriented Programming  
Kode Mata Kuliah: CSF308  
Universitas Esa Unggul

---

## Kesimpulan

Inheritance merupakan salah satu konsep penting dalam Object-Oriented Programming yang memungkinkan sebuah class mewarisi atribut dan method dari class lain.

Melalui pertemuan ini, mahasiswa mempelajari berbagai pola pewarisan, penggunaan `extends`, `super()`, interface, serta Method Overriding.

Dengan memahami Inheritance, mahasiswa dapat membangun program Java yang lebih terstruktur, memanfaatkan kembali kode yang sudah tersedia, dan mengembangkan class sesuai kebutuhan.

**Pembelajaran selanjutnya:** Pertemuan 10 — Polymorphism.