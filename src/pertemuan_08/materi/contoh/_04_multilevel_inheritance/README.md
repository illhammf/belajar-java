# 04. Multilevel Inheritance

Pada **Multilevel Inheritance**, pewarisan dilakukan secara bertingkat. Class yang menjadi subclass dapat menjadi superclass bagi class lain.

## Struktur Class

```text
Satu
 ▲
 │ extends
Dua
 ▲
 │ extends
Tiga
```

## Struktur Folder

```text
_04_multilevel_inheritance/
├── Satu.java
├── Dua.java
├── Tiga.java
├── DemoMultilevelInheritance.java
└── README.md
```

| File | Fungsi |
|---|---|
| [`Satu.java`](./Satu.java) | Superclass paling atas, memiliki `print_pbo()` |
| [`Dua.java`](./Dua.java) | Subclass dari `Satu`, memiliki `print_for()` |
| [`Tiga.java`](./Tiga.java) | Subclass dari `Dua`, memiliki `print_again()` |
| [`DemoMultilevelInheritance.java`](./DemoMultilevelInheritance.java) | Program utama |

## Penjelasan Kode

```java
Tiga t = new Tiga();

t.print_pbo();     // dari Satu, melalui Dua
t.print_for();     // dari Dua
t.print_again();   // milik Tiga
```

`Tiga` hanya menulis `extends Dua`. Namun, `Dua` sudah mewarisi `Satu`, sehingga `Tiga` mendapatkan method dari keduanya.

## Cara Menjalankan

Jalankan dari direktori utama repository:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_04_multilevel_inheritance/DemoMultilevelInheritance.java
java -cp out pertemuan_08.materi.contoh._04_multilevel_inheritance.DemoMultilevelInheritance
```

Output:

```text
Pemrograman Berorientasi Objek
dengan JAVA
Belajar Inheritance
```

## Coba Sendiri

Tambahkan class `Empat` yang mewarisi `Tiga`, lalu panggil keempat method dari satu objek.

## Lanjutan

- Contoh lain dengan constructor dan `super()`: [Pertemuan 09](../../../../pertemuan_09/materi/contoh/multilevel_inheritance/README.md)
- Berikutnya: [05. Hierarchical Inheritance](../_05_hierarchical_inheritance/README.md)
- Kembali ke [daftar contoh](../../README.md)
