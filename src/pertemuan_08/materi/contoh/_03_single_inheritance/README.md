# 03. Single Inheritance

Pada **Single Inheritance**, satu subclass mewarisi satu superclass. Ini adalah bentuk inheritance yang paling sederhana.

## Struktur Class

```text
One
 ▲
 │ extends
Two
```

## Struktur Folder

```text
_03_single_inheritance/
├── One.java
├── Two.java
├── DemoSingleInheritance.java
└── README.md
```

| File | Fungsi |
|---|---|
| [`One.java`](./One.java) | Superclass dengan method `print_pbo()` |
| [`Two.java`](./Two.java) | Subclass yang menambahkan method `print_for()` |
| [`DemoSingleInheritance.java`](./DemoSingleInheritance.java) | Program utama |

## Penjelasan Kode

```java
Two p = new Two();

p.print_pbo();   // milik One
p.print_for();   // milik Two
```

Objek dibuat dari `Two`, tetapi dapat memanggil `print_pbo()` karena method tersebut diwarisi dari `One`.

Sebaliknya tidak berlaku. Objek `One` tidak dapat memanggil `print_for()`, karena superclass tidak mengenal method milik subclass.

## Cara Menjalankan

Jalankan dari direktori utama repository:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_03_single_inheritance/DemoSingleInheritance.java
java -cp out pertemuan_08.materi.contoh._03_single_inheritance.DemoSingleInheritance
```

Output:

```text
Pemrograman Berorientasi Objek
dengan JAVA
```

## Coba Sendiri

Di `DemoSingleInheritance`, buat objek `One`, lalu panggil `print_for()`. Kode tersebut tidak dapat dikompilasi. Baca pesan kesalahannya.

## Lanjutan

- Contoh lain dengan constructor dan `super()`: [Pertemuan 09](../../../../pertemuan_09/materi/contoh/single_inheritance/README.md)
- Berikutnya: [04. Multilevel Inheritance](../_04_multilevel_inheritance/README.md)
- Kembali ke [daftar contoh](../../README.md)
