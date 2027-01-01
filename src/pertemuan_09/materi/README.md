# Contoh Program Inheritance (Detail)

Folder ini berisi enam contoh **Inheritance (Pewarisan)** dengan studi kasus yang lebih lengkap dibandingkan [Pertemuan 08](../../pertemuan_08/materi/README.md).

Jenis inheritance-nya sama, tetapi hampir semua contoh di sini memakai **constructor** dan `super(...)`. Dengan begitu, data dapat langsung diisi ketika objek dibuat.

## Urutan Belajar

| No. | Contoh | Studi Kasus | Yang Dipelajari |
|---:|---|---|---|
| 1 | [Single Inheritance](./contoh/single_inheritance/README.md) | `Kendaraan` → `Mobil` | `super(...)` untuk mengisi atribut superclass |
| 2 | [Multilevel Inheritance](./contoh/multilevel_inheritance/README.md) | `Organisme` → `Hewan` → `Kucing` | Constructor yang saling memanggil secara bertingkat |
| 3 | [Hierarchical Inheritance](./contoh/hierarchical_inheritance/README.md) | `Pegawai` → `Manager`, `Developer`, `Designer` | Satu superclass untuk beberapa subclass |
| 4 | [Multiple Inheritance](./contoh/multiple_inheritance/README.md) | `Kamera` dan `PemutarMusik` → `Smartphone` | Satu class dengan dua interface |
| 5 | [Hybrid Inheritance](./contoh/hybrid_inheritance/README.md) | `Perangkat` → `Komputer` → `Laptop`, ditambah dua interface | Gabungan `extends` dan `implements` |
| 6 | [Method Overriding](./contoh/method_overriding/README.md) | `Pembayaran` → `PembayaranTunai`, `PembayaranTransfer` | Method yang sama dengan isi berbeda |

Tanda `→` dibaca "diwarisi oleh" atau "diimplementasikan oleh".

## Struktur Folder

```text
materi/
├── contoh/
│   ├── single_inheritance/
│   │   ├── Kendaraan.java
│   │   ├── Mobil.java
│   │   ├── DemoSingleInheritance.java
│   │   └── README.md
│   │
│   ├── multilevel_inheritance/
│   │   ├── Organisme.java
│   │   ├── Hewan.java
│   │   ├── Kucing.java
│   │   ├── DemoMultilevelInheritance.java
│   │   └── README.md
│   │
│   ├── hierarchical_inheritance/
│   │   ├── Pegawai.java
│   │   ├── Manager.java
│   │   ├── Developer.java
│   │   ├── Designer.java
│   │   ├── DemoHierarchicalInheritance.java
│   │   └── README.md
│   │
│   ├── multiple_inheritance/
│   │   ├── Kamera.java
│   │   ├── PemutarMusik.java
│   │   ├── Smartphone.java
│   │   ├── DemoMultipleInheritance.java
│   │   └── README.md
│   │
│   ├── hybrid_inheritance/
│   │   ├── Perangkat.java
│   │   ├── Komputer.java
│   │   ├── BisaDibawa.java
│   │   ├── BisaDiisiDaya.java
│   │   ├── Laptop.java
│   │   ├── DemoHybridInheritance.java
│   │   └── README.md
│   │
│   └── method_overriding/
│       ├── Pembayaran.java
│       ├── PembayaranTunai.java
│       ├── PembayaranTransfer.java
│       ├── DemoMethodOverriding.java
│       └── README.md
│
└── README.md
```

---

## Constructor dan `super(...)`

Pada Pertemuan 08, atribut diisi satu per satu setelah objek dibuat:

```java
Kucing kucing = new Kucing();
kucing.nama = "Milo";
kucing.umur = 2;
```

Dengan constructor, datanya dikirim langsung ketika objek dibuat:

```java
Mobil mobil = new Mobil("Toyota Avanza", 2024, 4);
```

Atribut `merk` dan `tahunProduksi` dimiliki oleh `Kendaraan`, sedangkan `jumlahPintu` dimiliki oleh `Mobil`. Karena itu, constructor `Mobil` meneruskan dua data pertama ke constructor `Kendaraan`:

```java
public Mobil(String merk, int tahunProduksi, int jumlahPintu) {

    // Memanggil constructor superclass
    super(merk, tahunProduksi);

    this.jumlahPintu = jumlahPintu;
}
```

| Keyword | Menunjuk ke | Contoh |
|---|---|---|
| `super(...)` | Constructor superclass | `super(merk, tahunProduksi)` |
| `this` | Objek dari class itu sendiri | `this.jumlahPintu = jumlahPintu` |

Biasakan menulis `super(...)` di baris pertama constructor.

### Mengapa Contoh Pertemuan 08 Tidak Memakai `super(...)`?

Jika constructor tidak ditulis, Java menyediakan constructor kosong dan memanggilnya secara otomatis. Semua superclass pada contoh Pertemuan 08 termasuk kasus ini.

Begitu superclass hanya memiliki constructor dengan parameter, seperti `Kendaraan(String merk, int tahunProduksi)`, Java tidak dapat menebak nilainya. Subclass harus memanggil `super(...)` sendiri.

### Urutan Constructor pada Pewarisan Bertingkat

Pada contoh Multilevel Inheritance, setiap constructor meneruskan data ke tingkat di atasnya:

```text
new Kucing("Milo", "Daging", "Persia")
   │
   │ super(nama, jenisMakanan)
   ▼
Hewan("Milo", "Daging")
   │
   │ super(nama)
   ▼
Organisme("Milo")
```

Atributnya diisi mulai dari superclass paling atas, yaitu `nama`, lalu `jenisMakanan`, lalu `ras`.

---

## Mengenali Jenis Inheritance dari Kode

| Yang Terlihat di Kode | Jenis |
|---|---|
| `Mobil extends Kendaraan`, dan tidak ada class lain yang terlibat | Single |
| `Kucing extends Hewan`, lalu `Hewan extends Organisme` | Multilevel |
| `Manager`, `Developer`, dan `Designer` sama-sama `extends Pegawai` | Hierarchical |
| `Smartphone implements Kamera, PemutarMusik` | Multiple, melalui interface |
| `Laptop extends Komputer implements BisaDibawa, BisaDiisiDaya`, sedangkan `Komputer extends Perangkat` | Hybrid |

**Method Overriding** bukan jenis inheritance, melainkan cara subclass mengganti isi method yang diwarisinya.

---

## Cara Menjalankan

Jalankan dari direktori utama repository.

**1. Single Inheritance**

```powershell
javac -d out -sourcepath src src/pertemuan_09/materi/contoh/single_inheritance/DemoSingleInheritance.java
java -cp out pertemuan_09.materi.contoh.single_inheritance.DemoSingleInheritance
```

**2. Multilevel Inheritance**

```powershell
javac -d out -sourcepath src src/pertemuan_09/materi/contoh/multilevel_inheritance/DemoMultilevelInheritance.java
java -cp out pertemuan_09.materi.contoh.multilevel_inheritance.DemoMultilevelInheritance
```

**3. Hierarchical Inheritance**

```powershell
javac -d out -sourcepath src src/pertemuan_09/materi/contoh/hierarchical_inheritance/DemoHierarchicalInheritance.java
java -cp out pertemuan_09.materi.contoh.hierarchical_inheritance.DemoHierarchicalInheritance
```

**4. Multiple Inheritance**

```powershell
javac -d out -sourcepath src src/pertemuan_09/materi/contoh/multiple_inheritance/DemoMultipleInheritance.java
java -cp out pertemuan_09.materi.contoh.multiple_inheritance.DemoMultipleInheritance
```

**5. Hybrid Inheritance**

```powershell
javac -d out -sourcepath src src/pertemuan_09/materi/contoh/hybrid_inheritance/DemoHybridInheritance.java
java -cp out pertemuan_09.materi.contoh.hybrid_inheritance.DemoHybridInheritance
```

**6. Method Overriding**

```powershell
javac -d out -sourcepath src src/pertemuan_09/materi/contoh/method_overriding/DemoMethodOverriding.java
java -cp out pertemuan_09.materi.contoh.method_overriding.DemoMethodOverriding
```

---

## Kesalahan yang Sering Terjadi

| Kesalahan | Pesan dari Compiler | Perbaikan |
|---|---|---|
| Lupa memanggil `super(...)` | `constructor Kendaraan in class Kendaraan cannot be applied to given types` | Kirim data yang dibutuhkan constructor superclass |
| Subclass membaca atribut `private` milik superclass | `merk has private access in Kendaraan` | Gunakan `protected` atau method getter |
| Menulis `extends` untuk dua class | `'{' expected` | Gunakan satu `extends`, lalu `implements` untuk interface |
| Ada method interface yang belum dibuat | `Smartphone is not abstract and does not override abstract method putarMusik() in PemutarMusik` | Buat semua method yang ditentukan interface |
| Salah mengetik nama method di bawah `@Override` | `method does not override or implement a method from a supertype` | Samakan nama dan parameternya dengan method di superclass |

---

## Setelah Ini

- Kerjakan [Kuis Pertemuan 09](../README.md#kuis-pertemuan-09).
- Lanjutkan ke [Pertemuan 10](../../pertemuan_10/README.md) untuk mempelajari **Polymorphism**, yang memakai inheritance dan method overriding.
