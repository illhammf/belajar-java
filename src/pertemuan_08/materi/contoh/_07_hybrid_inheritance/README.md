# 07. Hybrid Inheritance

**Hybrid Inheritance** adalah gabungan dari dua jenis inheritance atau lebih. Contoh ini menggabungkan Hierarchical dan Multilevel Inheritance.

## Struktur Class

```text
       Tata_surya
           ▲
      ┌────┴────┐
    Bumi       Mars
      ▲
      │
    Bulan
```

## Struktur Folder

```text
_07_hybrid_inheritance/
├── Tata_surya.java
├── Bumi.java
├── Mars.java
├── Bulan.java
├── DemoHybridInheritance.java
└── README.md
```

| File | Fungsi |
|---|---|
| [`Tata_surya.java`](./Tata_surya.java) | Superclass paling atas |
| [`Bumi.java`](./Bumi.java) | Subclass dari `Tata_surya`, sekaligus superclass bagi `Bulan` |
| [`Mars.java`](./Mars.java) | Subclass dari `Tata_surya` |
| [`Bulan.java`](./Bulan.java) | Subclass dari `Bumi` |
| [`DemoHybridInheritance.java`](./DemoHybridInheritance.java) | Program utama |

## Penjelasan Kode

| Hubungan | Jenis |
|---|---|
| `Bumi` dan `Mars` mewarisi `Tata_surya` | Hierarchical |
| `Bulan` mewarisi `Bumi`, lalu `Bumi` mewarisi `Tata_surya` | Multilevel |

Keempat class sengaja dibuat kosong, karena yang diperiksa hanya hubungannya. Pemeriksaan dilakukan dengan `instanceof`:

```java
bulan instanceof Tata_surya   // true
mars instanceof Bumi          // false
```

`instanceof` menghasilkan `true` jika objek berasal dari class tersebut atau turunannya.

> Contoh tata surya mengikuti slide untuk menunjukkan bentuk hubungannya. Dalam program sungguhan, gunakan inheritance jika subclass memang **sejenis** dengan superclass, misalnya "mobil adalah kendaraan".

## Cara Menjalankan

Jalankan dari direktori utama repository:

```powershell
javac -d out -sourcepath src src/pertemuan_08/materi/contoh/_07_hybrid_inheritance/DemoHybridInheritance.java
java -cp out pertemuan_08.materi.contoh._07_hybrid_inheritance.DemoHybridInheritance
```

Output:

```text
Bumi termasuk Tata_surya  : true
Mars termasuk Tata_surya  : true
Bulan termasuk Bumi       : true
Bulan termasuk Tata_surya : true
Mars termasuk Bumi        : false
```

## Coba Sendiri

Tambahkan class `Phobos` yang mewarisi `Mars`. Tebak hasil `phobos instanceof Mars` dan `phobos instanceof Tata_surya`, lalu jalankan programnya.

## Lanjutan

- Contoh lain dengan constructor dan `super()`: [Pertemuan 09](../../../../pertemuan_09/materi/contoh/hybrid_inheritance/README.md)
- Berikutnya: [08. Method Overriding](../_08_method_overriding/README.md)
- Kembali ke [daftar contoh](../../README.md)
