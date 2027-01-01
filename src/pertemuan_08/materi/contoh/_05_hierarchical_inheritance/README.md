# 05. Hierarchical Inheritance

Pada **Hierarchical Inheritance**, beberapa subclass mewarisi satu superclass yang sama.

## Struktur Class

```text
                 PBO
                  ▲
                  │ extends
    ┌─────────────┼─────────────┐
ControlStatement  Encapsulation  Inheritance
```

## Struktur Folder

```text
_05_hierarchical_inheritance/
├── PBO.java
├── ControlStatement.java
├── Encapsulation.java
├── Inheritance.java
├── DemoHierarchicalInheritance.java
└── README.md
```

| File | Fungsi |
|---|---|
| [`PBO.java`](./PBO.java) | Superclass yang dipakai bersama |
| [`ControlStatement.java`](./ControlStatement.java) | Subclass pertama |
| [`Encapsulation.java`](./Encapsulation.java) | Subclass kedua |
| [`Inheritance.java`](./Inheritance.java) | Subclass ketiga |
| [`DemoHierarchicalInheritance.java`](./DemoHierarchicalInheritance.java) | Program utama |

## Penjelasan Kode

```java
ControlStatement controlStatement = new ControlStatement();
controlStatement.print_PBO();
controlStatement.print_ControlStatement();
```

- `print_PBO()` cukup ditulis satu kali di `PBO`, lalu dapat dipakai oleh ketiga subclass.
- Antar-subclass tidak saling mewarisi. Objek `ControlStatement` tidak dapat memanggil `print_Encapsulation()`.

## Cara Menjalankan

Jalankan dari direktori utama repository:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_05_hierarchical_inheritance/DemoHierarchicalInheritance.java
java -cp out pertemuan_08.materi.contoh._05_hierarchical_inheritance.DemoHierarchicalInheritance
```

Output:

```text
Class PBO
Class ControlStatement

Class PBO
Class Encapsulation

Class PBO
Class Inheritance
```

## Coba Sendiri

Tambahkan subclass `Polymorphism`, lalu panggil `print_PBO()` dari objeknya.

## Lanjutan

- Contoh lain dengan constructor dan `super()`: [Pertemuan 09](../../../../pertemuan_09/materi/contoh/hierarchical_inheritance/README.md)
- Berikutnya: [06. Multiple Inheritance dengan Interface](../_06_multiple_inheritance/README.md)
- Kembali ke [daftar contoh](../../README.md)
