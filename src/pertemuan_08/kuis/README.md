# Kuis Pertemuan 08 — Inheritance

Kuis ini berasal dari bagian akhir slide. Kerjakan sendiri lebih dulu, lalu bandingkan dengan jawaban di setiap folder.

| Soal | Superclass | Subclass | Jawaban |
|---:|---|---|---|
| 1 | `Employee` | `Manager` dan `Developer` | [`soal1/`](./soal1/) |
| 2 | `Fruits` | `Apple` dan `Banana` | [`soal2/`](./soal2/) |
| 3 | `Person` | `Student` dan `Teacher` | [`soal3/`](./soal3/) |

Ketiga soal memakai pola yang sama:

1. Atribut yang dimiliki semua objek disimpan di superclass.
2. Atribut khusus disimpan di subclass.
3. Constructor subclass mengirim data umum ke superclass menggunakan `super(...)`.

## Struktur Folder

```text
kuis/
├── soal1/
│   ├── Employee.java
│   ├── Manager.java
│   ├── Developer.java
│   └── EmployeeDemo.java
│
├── soal2/
│   ├── Fruits.java
│   ├── Apple.java
│   ├── Banana.java
│   └── FruitsDemo.java
│
├── soal3/
│   ├── Person.java
│   ├── Student.java
│   ├── Teacher.java
│   └── PersonDemo.java
│
└── README.md
```

---

## Soal 1 — Employee

**Soal:** buatlah program inheritance mengenai `Employee`, lalu tambahkan class turunan selain yang ada pada contoh materi.

| Class | Atribut | Method |
|---|---|---|
| [`Employee`](./soal1/Employee.java) | `nama`, `jabatan`, `gaji` | `tampilkanInfo()` |
| [`Manager`](./soal1/Manager.java) | `jumlahTim` | `tampilkanTim()` |
| [`Developer`](./soal1/Developer.java) | `bahasaPemrograman` | `tampilkanKeahlian()` |

Bagian yang perlu diperhatikan:

```java
public Manager(String nama, double gaji, int jumlahTim) {
    super(nama, "Manager", gaji);
    this.jumlahTim = jumlahTim;
}
```

`super(...)` memanggil constructor milik `Employee`. Jabatannya langsung diisi `"Manager"`, sehingga tidak perlu dimasukkan setiap kali membuat objek.

Cara menjalankan:

```powershell
javac -d out -sourcepath src src/pertemuan_08/kuis/soal1/EmployeeDemo.java
java -cp out pertemuan_08.kuis.soal1.EmployeeDemo
```

Output:

```text
=== DATA MANAGER ===
Nama     : Andi
Jabatan  : Manager
Gaji     : Rp10000000
Jumlah Tim: 5 orang

=== DATA DEVELOPER ===
Nama     : Budi
Jabatan  : Developer
Gaji     : Rp8000000
Bahasa Pemrograman: Java
```

---

## Soal 2 — Fruits

**Soal:** buatlah program inheritance dengan `Fruits` sebagai superclass.

| Class | Atribut | Method |
|---|---|---|
| [`Fruits`](./soal2/Fruits.java) | `nama`, `warna`, `rasa` | `tampilkanInfo()` |
| [`Apple`](./soal2/Apple.java) | `jenis` | `tampilkanJenis()` |
| [`Banana`](./soal2/Banana.java) | `ukuran` | `tampilkanUkuran()` |

`Apple` dan `Banana` mewarisi superclass yang sama, sehingga program ini termasuk **Hierarchical Inheritance**.

Cara menjalankan:

```powershell
javac -d out -sourcepath src src/pertemuan_08/kuis/soal2/FruitsDemo.java
java -cp out pertemuan_08.kuis.soal2.FruitsDemo
```

Output:

```text
=== INFORMASI APEL ===
Nama  : Apel
Warna : Merah
Rasa  : Manis
Jenis : Fuji

=== INFORMASI PISANG ===
Nama  : Pisang
Warna : Kuning
Rasa  : Manis
Ukuran: Sedang
```

---

## Soal 3 — Person

**Soal:** buatlah program inheritance dengan `Person` sebagai superclass.

| Class | Atribut | Method |
|---|---|---|
| [`Person`](./soal3/Person.java) | `nama`, `umur`, `alamat` | `tampilkanInfo()` |
| [`Student`](./soal3/Student.java) | `nim`, `jurusan` | `tampilkanAkademik()` |
| [`Teacher`](./soal3/Teacher.java) | `nip`, `mataPelajaran` | `tampilkanPekerjaan()` |

NIM dan NIP disimpan sebagai `String`, bukan `int`, karena keduanya tidak dihitung dan dapat diawali angka 0.

Cara menjalankan:

```powershell
javac -d out -sourcepath src src/pertemuan_08/kuis/soal3/PersonDemo.java
java -cp out pertemuan_08.kuis.soal3.PersonDemo
```

Output:

```text
=== DATA STUDENT ===
Nama   : Ilham
Umur   : 21 tahun
Alamat : Tangerang
NIM     : 2026001
Jurusan : Informatika

=== DATA TEACHER ===
Nama   : Bu Dewi
Umur   : 35 tahun
Alamat : Jakarta
NIP             : 1987001
Mata Pelajaran  : Pemrograman Java
```

---

## Latihan Tambahan

- Tambahkan subclass `Designer` pada soal 1 dengan atribut `aplikasiDesain`.
- Ganti nama method khusus setiap subclass menjadi `tampilkanInfo()` dengan `@Override`, lalu panggil `super.tampilkanInfo()` di dalamnya. Setiap objek jadi cukup dipanggil dengan satu method.

Jawaban versi lain untuk ketiga soal ini tersedia di [Pertemuan 09](../../pertemuan_09/README.md#kuis-pertemuan-09).
