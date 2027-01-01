# Contoh Program Inheritance

Folder ini berisi delapan contoh **Inheritance (Pewarisan)**. Pelajari sesuai urutan nomornya, karena setiap contoh memakai konsep dari contoh sebelumnya.

Contoh 01 menjelaskan kodenya baris demi baris. Contoh 02 sampai 08 mengikuti contoh pada slide.

| No. | Contoh | Yang Dipelajari |
|---:|---|---|
| 01 | [Inheritance Dasar](./contoh/_01_inheritance_dasar/README.md) | `extends`, `protected`, superclass, dan subclass |
| 02 | [Studi Kasus Employee](./contoh/_02_employee/README.md) | Atribut umum di superclass dan atribut khusus di subclass |
| 03 | [Single Inheritance](./contoh/_03_single_inheritance/README.md) | Satu subclass mewarisi satu superclass |
| 04 | [Multilevel Inheritance](./contoh/_04_multilevel_inheritance/README.md) | Pewarisan bertingkat |
| 05 | [Hierarchical Inheritance](./contoh/_05_hierarchical_inheritance/README.md) | Beberapa subclass mewarisi satu superclass |
| 06 | [Multiple Inheritance dengan Interface](./contoh/_06_multiple_inheritance/README.md) | `interface` dan `implements` |
| 07 | [Hybrid Inheritance](./contoh/_07_hybrid_inheritance/README.md) | Gabungan beberapa jenis inheritance dan `instanceof` |
| 08 | [Method Overriding](./contoh/_08_method_overriding/README.md) | `@Override` untuk mengganti isi method superclass |

## Struktur Folder

```text
materi/
├── contoh/
│   ├── _01_inheritance_dasar/
│   │   ├── Hewan.java
│   │   ├── Kucing.java
│   │   └── README.md
│   │
│   ├── _02_employee/
│   │   ├── Employee.java
│   │   ├── Lecturer.java
│   │   ├── DemoEmployee.java
│   │   └── README.md
│   │
│   ├── _03_single_inheritance/
│   │   ├── One.java
│   │   ├── Two.java
│   │   ├── DemoSingleInheritance.java
│   │   └── README.md
│   │
│   ├── _04_multilevel_inheritance/
│   │   ├── Satu.java
│   │   ├── Dua.java
│   │   ├── Tiga.java
│   │   ├── DemoMultilevelInheritance.java
│   │   └── README.md
│   │
│   ├── _05_hierarchical_inheritance/
│   │   ├── PBO.java
│   │   ├── ControlStatement.java
│   │   ├── Encapsulation.java
│   │   ├── Inheritance.java
│   │   ├── DemoHierarchicalInheritance.java
│   │   └── README.md
│   │
│   ├── _06_multiple_inheritance/
│   │   ├── Backend.java
│   │   ├── Frontend.java
│   │   ├── Language.java
│   │   ├── DemoMultipleInheritance.java
│   │   └── README.md
│   │
│   ├── _07_hybrid_inheritance/
│   │   ├── Tata_surya.java
│   │   ├── Bumi.java
│   │   ├── Mars.java
│   │   ├── Bulan.java
│   │   ├── DemoHybridInheritance.java
│   │   └── README.md
│   │
│   └── _08_method_overriding/
│       ├── Backend.java
│       ├── Language.java
│       ├── DemoMethodOverriding.java
│       └── README.md
│
└── README.md
```

## Cara Menjalankan

Jalankan dari direktori utama repository. Contohnya untuk Single Inheritance:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_03_single_inheritance/DemoSingleInheritance.java
java -cp out pertemuan_08.materi.contoh._03_single_inheritance.DemoSingleInheritance
```

Pada contoh 01, program utamanya adalah `Kucing`. Pada contoh lainnya, program utamanya adalah file yang namanya diawali `Demo`. Perintah lengkapnya tersedia di README setiap contoh.

## Setelah Ini

- Kerjakan [Kuis Pertemuan 08](../kuis/README.md).
- Lanjutkan ke [Pertemuan 09](../../pertemuan_09/README.md) untuk melihat jenis inheritance yang sama pada studi kasus yang lebih lengkap.
