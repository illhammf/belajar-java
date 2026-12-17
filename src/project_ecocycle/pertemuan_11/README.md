# EcoCycle — Pertemuan 10 (Polymorphism)

EcoCycle merupakan project simulasi sistem bank sampah yang dikembangkan menggunakan bahasa pemrograman Java dengan pendekatan **Object-Oriented Programming (OOP)**.

Pada Pertemuan 10, project ini dikembangkan dengan menerapkan konsep **Polymorphism (Polimorfisme)**. Pengembangan dilakukan dengan mempertahankan struktur Inheritance, Encapsulation, dan Interface dari pertemuan sebelumnya, kemudian memperluas penggunaan referensi superclass untuk mengelola berbagai objek setoran.

Jika pada Pertemuan 09 objek setoran dibuat secara langsung di dalam program, pada Pertemuan 10 pengguna dapat menambahkan transaksi melalui input menggunakan `Scanner`. Setiap objek setoran kemudian disimpan dalam sebuah `ArrayList` bertipe `SetoranSampah`.

Melalui implementasi ini, berbagai jenis setoran dapat diproses menggunakan referensi superclass yang sama, tetapi tetap menjalankan perilaku sesuai dengan class objek sebenarnya.

Project ini juga mempertahankan penggunaan interface `DapatDidaurUlang` untuk menjalankan proses daur ulang dari masing-masing jenis sampah.

## 📚 Daftar Isi

- [Tujuan Pengembangan](#-tujuan-pengembangan)
- [Perkembangan dari Pertemuan 09](#-perkembangan-dari-pertemuan-09)
- [Struktur Folder](#-struktur-folder)
- [Gambaran Arsitektur](#-gambaran-arsitektur)
- [1. SetoranSampah.java](#1-setoransampahjava)
- [2. DapatDidaurUlang.java](#2-dapatdidaurulangjava)
- [3. SetoranKertas.java](#3-setorankertasjava)
- [4. SetoranPlastik.java](#4-setoranplastikjava)
- [5. SetoranBotolPET.java](#5-setoranbotolpetjava)
- [6. EcoCycle.java](#6-ecocyclejava)
- [Konsep OOP yang Diterapkan](#-konsep-oop-yang-diterapkan)
- [Alur Program](#-alur-program)
- [Output Program](#-output-program)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Kesimpulan](#-kesimpulan)

## 🎯 Tujuan Pengembangan

Pengembangan EcoCycle pada Pertemuan 10 bertujuan untuk:

1. Memahami konsep Polymorphism dalam pemrograman Java.
2. Memahami hubungan antara Inheritance dan Polymorphism.
3. Mengimplementasikan Runtime Polymorphism menggunakan referensi superclass.
4. Memanfaatkan Method Overriding untuk menghasilkan perilaku berbeda pada setiap subclass.
5. Menggunakan `ArrayList` untuk menyimpan berbagai objek dengan tipe superclass yang sama.
6. Mengimplementasikan input pengguna menggunakan `Scanner`.
7. Menggunakan struktur percabangan `switch` untuk menentukan jenis setoran.
8. Menggunakan perulangan `do-while` untuk menjalankan menu aplikasi secara berulang.
9. Mengimplementasikan interface `DapatDidaurUlang` untuk menjalankan proses daur ulang.
10. Menghitung total nilai transaksi secara dinamis berdasarkan seluruh data setoran.

## 🔄 Perkembangan dari Pertemuan 09

Pada Pertemuan 09, EcoCycle telah menerapkan beberapa konsep Inheritance dan Interface.

Class `SetoranSampah` menjadi superclass, sedangkan `SetoranKertas` dan `SetoranPlastik` menjadi subclass. Selanjutnya, `SetoranBotolPET` dikembangkan sebagai subclass dari `SetoranPlastik`.

Project sebelumnya juga telah menerapkan Method Overriding dan Polymorphism melalui parameter bertipe superclass serta interface.

Pada Pertemuan 10, implementasi tersebut dikembangkan lebih lanjut.

| Aspek | Pertemuan 09 | Pertemuan 10 |
|---|---|---|
| Pembuatan objek | Objek dibuat langsung dalam source code | Objek dibuat berdasarkan input pengguna |
| Pengelolaan transaksi | Variabel objek terpisah | `ArrayList<SetoranSampah>` |
| Polymorphism | Menggunakan parameter superclass | Digunakan untuk mengelola seluruh transaksi |
| Method Overriding | Sudah diterapkan | Dimanfaatkan dalam pemrosesan objek |
| Interface | `DapatDidaurUlang` | Tetap digunakan untuk proses daur ulang |
| Input pengguna | Data transaksi sudah ditentukan | Menggunakan `Scanner` |
| Perhitungan transaksi | Menjumlahkan tiga nilai setoran | Menjumlahkan seluruh transaksi dalam koleksi |

Dengan pengembangan ini, EcoCycle menjadi lebih dinamis karena pengguna dapat menambahkan berbagai jenis transaksi tanpa harus mengubah data secara langsung di dalam source code.

## 📂 Struktur Folder

Berikut struktur project EcoCycle pada Pertemuan 10:

```text
pertemuan_10/
│
├── EcoCycle.java
├── SetoranSampah.java
├── SetoranKertas.java
├── SetoranPlastik.java
├── SetoranBotolPET.java
├── DapatDidaurUlang.java
│
└── README.md
```

### Keterangan File

| File | Fungsi |
|---|---|
| `EcoCycle.java` | Class utama untuk menjalankan aplikasi, menerima input, mengelola transaksi, dan menampilkan ringkasan |
| `SetoranSampah.java` | Superclass yang menyimpan atribut dan method umum setoran sampah |
| `SetoranKertas.java` | Subclass untuk merepresentasikan setoran sampah kertas |
| `SetoranPlastik.java` | Subclass untuk merepresentasikan setoran sampah plastik |
| `SetoranBotolPET.java` | Subclass dari `SetoranPlastik` untuk merepresentasikan setoran botol PET |
| `DapatDidaurUlang.java` | Interface yang mendefinisikan perilaku proses daur ulang |

## 🏗️ Gambaran Arsitektur

Project EcoCycle menggunakan struktur Inheritance dan Interface yang telah dikembangkan pada pertemuan sebelumnya, kemudian memanfaatkannya untuk menerapkan Polymorphism secara lebih luas.

### 1. Hierarchical Inheritance

Hierarchical Inheritance merupakan pola pewarisan ketika beberapa subclass memiliki satu superclass yang sama.

Pada EcoCycle, class `SetoranKertas` dan `SetoranPlastik` sama-sama mewarisi class `SetoranSampah`.

```text
             SetoranSampah
              (Superclass)
                    |
          +---------+---------+
          |                   |
          v                   v
    SetoranKertas       SetoranPlastik
      (Subclass)          (Subclass)
```

### 2. Multilevel Inheritance

Multilevel Inheritance merupakan pola pewarisan bertingkat, ketika sebuah subclass menjadi superclass bagi class lainnya.

Pada EcoCycle, `SetoranBotolPET` mewarisi `SetoranPlastik`, sedangkan `SetoranPlastik` mewarisi `SetoranSampah`.

```text
       SetoranSampah
              |
              v
       SetoranPlastik
              |
              v
       SetoranBotolPET
```

Dengan struktur ini, `SetoranBotolPET` dapat menggunakan fitur yang berasal dari dua tingkat superclass.

### 3. Interface

EcoCycle menggunakan interface `DapatDidaurUlang` untuk mendefinisikan perilaku daur ulang.

```text
       DapatDidaurUlang
               |
        +------+------+
        |             |
        v             v
  SetoranKertas  SetoranPlastik
                       |
                       v
                SetoranBotolPET
```

`SetoranKertas` dan `SetoranPlastik` mengimplementasikan interface secara langsung.

Sementara itu, `SetoranBotolPET` memperoleh kemampuan tersebut melalui pewarisan dari `SetoranPlastik`, kemudian melakukan overriding terhadap method `prosesDaurUlang()`.

### 4. Polymorphism

Polymorphism merupakan kemampuan suatu referensi untuk digunakan dengan berbagai jenis objek yang memiliki perilaku berbeda.

Pada EcoCycle, penerapannya menggunakan referensi superclass `SetoranSampah`.

```text
              SetoranSampah
             (Superclass Reference)
                     |
                     v
          ArrayList<SetoranSampah>
                     |
          +----------+----------+
          |          |          |
          v          v          v
     SetoranKertas  SetoranPlastik  SetoranBotolPET
```

Ketiga jenis objek tersebut dapat disimpan dalam satu koleksi bertipe `ArrayList<SetoranSampah>`.

Ketika method `tampilkanInformasi()` dipanggil, Java akan menjalankan implementasi sesuai dengan objek sebenarnya.

Inilah penerapan Runtime Polymorphism dalam project EcoCycle.

## 1. SetoranSampah.java

`SetoranSampah` merupakan superclass utama yang menjadi dasar bagi seluruh jenis setoran sampah.

Class ini mempertahankan implementasi Encapsulation dari pertemuan sebelumnya serta menyediakan atribut dan method umum yang dapat digunakan oleh subclass.

### Atribut

```java
private String namaNasabah;
private double berat;
private double hargaPerKg;
```

Penjelasan:

- `namaNasabah`: Menyimpan nama nasabah yang melakukan setoran.
- `berat`: Menyimpan berat sampah dalam kilogram.
- `hargaPerKg`: Menyimpan harga sampah per kilogram.

Seluruh atribut menggunakan access modifier `private` untuk menerapkan Encapsulation.

### Constructor

```java
public SetoranSampah(
        String namaNasabah,
        double berat,
        double hargaPerKg) {

    setNamaNasabah(namaNasabah);
    setBerat(berat);
    setHargaPerKg(hargaPerKg);
}
```

Constructor digunakan untuk menginisialisasi objek setoran ketika dibuat.

Setter dipanggil melalui constructor agar nilai yang diberikan melewati proses validasi.

### Getter dan Setter

Getter digunakan untuk mengambil nilai atribut, sedangkan setter digunakan untuk mengubah nilai atribut dengan aturan tertentu.

Contoh:

```java
public double getBerat() {
    return berat;
}

public void setBerat(double berat) {
    if (berat > 0) {
        this.berat = berat;
    }
}
```

Pada setter `setBerat()`, nilai hanya akan disimpan apabila berat lebih besar dari nol.

Validasi serupa diterapkan pada nama nasabah dan harga per kilogram.

### Method hitungNilaiSetoran()

```java
public double hitungNilaiSetoran() {
    double beratSampah = this.berat;
    double hargaSampahPerKg = this.hargaPerKg;

    return beratSampah * hargaSampahPerKg;
}
```

Method ini digunakan untuk menghitung nilai setoran berdasarkan berat sampah dan harga per kilogram.

Rumus:

**Nilai Setoran = Berat Sampah × Harga per Kg**

Method ini dapat digunakan oleh seluruh subclass karena diwariskan dari superclass.

### Method tampilkanInformasi()

```java
public void tampilkanInformasi() {
    System.out.println("Nama Nasabah : " + namaNasabah);
    System.out.println("Berat Sampah : " + berat + " kg");
    System.out.println("Harga per Kg : Rp" + formatRupiah(hargaPerKg));
    System.out.println("Nilai Setoran: Rp" + formatRupiah(hitungNilaiSetoran()));
}
```

Method ini menampilkan informasi umum mengenai transaksi setoran.

Pada subclass, method ini dapat di-override untuk menambahkan informasi khusus sesuai jenis sampah.

### Method formatRupiah()

```java
protected String formatRupiah(double nilai) {
    return String.format("%,.0f", nilai).replace(',', '.');
}
```

Method ini digunakan untuk memformat angka menjadi bentuk nilai rupiah agar lebih mudah dibaca.

Access modifier `protected` memungkinkan method digunakan oleh subclass.

## 2. DapatDidaurUlang.java

`DapatDidaurUlang` merupakan interface yang digunakan untuk mendefinisikan perilaku daur ulang pada jenis sampah.

### Source Code

```java
public interface DapatDidaurUlang {

    void prosesDaurUlang();
}
```

### Penjelasan

Keyword `interface` digunakan untuk membuat sebuah kontrak yang harus dipenuhi oleh class yang mengimplementasikannya.

Method:

```java
void prosesDaurUlang();
```

merupakan deklarasi method tanpa implementasi.

Class yang mengimplementasikan interface ini wajib menyediakan implementasi method tersebut.

Dalam EcoCycle, kemampuan daur ulang diterapkan pada:

- `SetoranKertas`
- `SetoranPlastik`

Class `SetoranBotolPET` juga memiliki kemampuan tersebut melalui pewarisan dari `SetoranPlastik`.

Dengan menggunakan interface, perilaku daur ulang dapat dipanggil melalui satu tipe referensi yang sama.

## 3. SetoranKertas.java

`SetoranKertas` merupakan subclass yang mewarisi `SetoranSampah` dan mengimplementasikan interface `DapatDidaurUlang`.

### Deklarasi Class

```java
public class SetoranKertas extends SetoranSampah
        implements DapatDidaurUlang {
```

Penjelasan:

- `extends SetoranSampah`: Menunjukkan bahwa class mewarisi superclass `SetoranSampah`.
- `implements DapatDidaurUlang`: Menunjukkan bahwa class mengimplementasikan interface `DapatDidaurUlang`.

### Atribut Khusus

```java
private String jenisKertas;
```

Atribut ini digunakan untuk menyimpan jenis kertas yang disetorkan, misalnya kardus.

### Constructor dan super()

```java
public SetoranKertas(
        String namaNasabah,
        double berat,
        double hargaPerKg,
        String jenisKertas) {

    super(namaNasabah, berat, hargaPerKg);
    setJenisKertas(jenisKertas);
}
```

Keyword `super()` digunakan untuk memanggil constructor superclass.

Dengan demikian, atribut umum seperti nama nasabah, berat, dan harga per kilogram dapat diinisialisasi melalui constructor `SetoranSampah`.

### Method Overriding

```java
@Override
public void tampilkanInformasi() {
    System.out.println("=== SETORAN SAMPAH KERTAS ===");
    super.tampilkanInformasi();
    System.out.println("Jenis Kertas: " + jenisKertas);
}
```

Annotation `@Override` menandakan bahwa subclass memberikan implementasi baru terhadap method yang diwariskan.

Pemanggilan:

```java
super.tampilkanInformasi();
```

digunakan untuk menjalankan implementasi method milik superclass.

Setelah informasi umum ditampilkan, subclass menambahkan informasi khusus berupa jenis kertas.

### Implementasi Interface

```java
@Override
public void prosesDaurUlang() {
    System.out.println(
        "Kertas dipilah, dihancurkan, dan diproses menjadi bahan kertas baru."
    );
}
```

Method ini merupakan implementasi dari interface `DapatDidaurUlang`.

Fungsinya adalah menampilkan proses daur ulang sampah kertas.

## 4. SetoranPlastik.java

`SetoranPlastik` merupakan subclass dari `SetoranSampah` yang mengimplementasikan interface `DapatDidaurUlang`.

### Deklarasi Class

```java
public class SetoranPlastik extends SetoranSampah
        implements DapatDidaurUlang {
```

Class ini memiliki hubungan inheritance yang sama dengan `SetoranKertas`.

Perbedaannya terletak pada atribut dan perilaku khusus yang dimiliki.

### Atribut Khusus

```java
private String jenisPlastik;
```

Atribut ini digunakan untuk menyimpan jenis plastik yang disetorkan.

### Constructor

```java
public SetoranPlastik(
        String namaNasabah,
        double berat,
        double hargaPerKg,
        String jenisPlastik) {

    super(namaNasabah, berat, hargaPerKg);
    setJenisPlastik(jenisPlastik);
}
```

Constructor menggunakan `super()` untuk memanggil constructor superclass dan menginisialisasi data umum setoran.

Sementara itu, `setJenisPlastik()` digunakan untuk mengisi atribut khusus milik subclass.

### Method Overriding

```java
@Override
public void tampilkanInformasi() {
    System.out.println("=== SETORAN SAMPAH PLASTIK ===");
    super.tampilkanInformasi();
    System.out.println("Jenis Plastik: " + jenisPlastik);
}
```

Method ini menggantikan implementasi `tampilkanInformasi()` dari superclass.

Informasi umum setoran tetap ditampilkan, kemudian ditambahkan jenis plastik.

### Implementasi Interface

```java
@Override
public void prosesDaurUlang() {
    System.out.println(
        "Plastik dipilah, dibersihkan, dan diolah menjadi bahan baku plastik."
    );
}
```

Method ini merupakan implementasi perilaku daur ulang khusus untuk sampah plastik.

## 5. SetoranBotolPET.java

`SetoranBotolPET` merupakan subclass dari `SetoranPlastik`.

Class ini mempertahankan konsep Multilevel Inheritance yang telah dikembangkan pada Pertemuan 09.

### Deklarasi Class

```java
public class SetoranBotolPET extends SetoranPlastik {
```

Dengan menggunakan `extends SetoranPlastik`, class ini mewarisi atribut dan method dari `SetoranPlastik`.

Secara tidak langsung, class ini juga mendapatkan fitur yang berasal dari `SetoranSampah`.

### Atribut Khusus

```java
private String kodeResin;
```

Atribut ini digunakan untuk menyimpan kode resin plastik.

Pada contoh program, botol PET menggunakan kode resin `PET-1`.

### Constructor dan super()

```java
public SetoranBotolPET(
        String namaNasabah,
        double berat,
        double hargaPerKg,
        String kodeResin) {

    super(namaNasabah, berat, hargaPerKg, "Botol PET");
    setKodeResin(kodeResin);
}
```

Pemanggilan `super()` mengarah ke constructor `SetoranPlastik`.

Constructor tersebut kemudian memanggil constructor `SetoranSampah`.

Dengan demikian, proses inisialisasi berlangsung secara bertingkat.

### Method Overriding

```java
@Override
public void tampilkanInformasi() {
    System.out.println("=== SETORAN BOTOL PET ===");
    super.tampilkanInformasi();
    System.out.println("Kode Resin: " + kodeResin);
}
```

Method ini memberikan implementasi khusus untuk menampilkan informasi botol PET.

Pemanggilan `super.tampilkanInformasi()` menjalankan implementasi milik `SetoranPlastik`, yang selanjutnya memanggil implementasi `SetoranSampah`.

### Method prosesDaurUlang()

```java
@Override
public void prosesDaurUlang() {
    System.out.println(
        "Botol PET dipilah, dibersihkan, dan diproses menjadi serpihan plastik untuk didaur ulang."
    );
}
```

Meskipun `SetoranBotolPET` tidak mengimplementasikan interface secara langsung, class ini mewarisi kemampuan `DapatDidaurUlang` melalui `SetoranPlastik`.

Method tersebut di-override untuk memberikan perilaku daur ulang yang lebih spesifik.

## 6. EcoCycle.java

`EcoCycle` merupakan class utama yang bertanggung jawab menjalankan aplikasi.

Pada Pertemuan 10, class ini mengalami pengembangan utama dengan menambahkan input pengguna, pengelolaan transaksi menggunakan `ArrayList`, serta pemrosesan objek melalui referensi superclass.

### Import Library

```java
import java.util.ArrayList;
import java.util.Scanner;
```

Penjelasan:

- `ArrayList`: Digunakan untuk menyimpan kumpulan objek setoran secara dinamis.
- `Scanner`: Digunakan untuk menerima input dari pengguna melalui terminal.

### ArrayList dengan Referensi Superclass

```java
private static final ArrayList<SetoranSampah> daftarSetoran =
        new ArrayList<>();
```

Bagian ini merupakan salah satu implementasi utama Polymorphism pada Pertemuan 10.

`ArrayList` menggunakan tipe `SetoranSampah`, sehingga dapat menyimpan berbagai objek subclass yang mewarisi class tersebut.

Objek yang dapat disimpan meliputi:

- `SetoranKertas`
- `SetoranPlastik`
- `SetoranBotolPET`

Dengan demikian, seluruh transaksi dapat dikelola melalui satu koleksi yang sama.

### Method main()

```java
public static void main(String[] args) {
    jalankanAplikasi();
}
```

Method `main()` merupakan titik awal eksekusi program Java.

Ketika program dijalankan, method ini akan memanggil `jalankanAplikasi()`.

### Method jalankanAplikasi()

Method ini mengatur alur utama aplikasi melalui menu yang ditampilkan secara berulang.

```java
do {
    tampilkanJudul();
    tampilkanMenu();

    System.out.print("Pilih menu: ");
    pilihan = bacaInteger();

    switch (pilihan) {
        case 1:
            tambahSetoran();
            break;

        case 2:
            tampilkanSemuaSetoran();
            break;

        case 3:
            prosesSemuaDaurUlang();
            break;

        case 4:
            tampilkanRingkasan();
            break;

        case 5:
            System.out.println("Program selesai.");
            break;

        default:
            System.out.println("Pilihan tidak valid!");
    }

} while (pilihan != 5);
```

Penjelasan:

- `do-while`: Menjalankan menu secara berulang sampai pengguna memilih keluar.
- `switch`: Menentukan proses berdasarkan pilihan menu.
- `bacaInteger()`: Membaca input angka dari pengguna.

### Method tambahSetoran()

Method ini digunakan untuk menambahkan transaksi baru berdasarkan pilihan pengguna.

Jenis setoran yang tersedia:

1. Sampah Kertas.
2. Sampah Plastik.
3. Botol PET.

Pengguna diminta mengisi:

- Nama nasabah.
- Berat sampah.
- Harga per kilogram.
- Jenis kertas, jenis plastik, atau kode resin sesuai pilihan.

Setelah data dimasukkan, program membuat objek berdasarkan jenis setoran yang dipilih.

Contoh:

```java
SetoranSampah setoran;

setoran = new SetoranKertas(
    nama, berat, harga, jenisKertas
);
```

Objek `SetoranKertas` disimpan melalui variabel bertipe `SetoranSampah`.

Untuk pilihan lainnya, program dapat membuat objek `SetoranPlastik` atau `SetoranBotolPET` menggunakan variabel yang sama.

Selanjutnya:

```java
daftarSetoran.add(setoran);
```

digunakan untuk menyimpan objek ke dalam `ArrayList`.

### Method tampilkanSemuaSetoran()

Method ini digunakan untuk menampilkan seluruh transaksi yang telah dimasukkan.

```java
for (int i = 0; i < daftarSetoran.size(); i++) {

    System.out.println("\nSetoran ke-" + (i + 1));

    tampilkanSetoran(daftarSetoran.get(i));
}
```

Perulangan digunakan untuk mengakses seluruh objek dalam `ArrayList`.

Setiap objek kemudian dikirim ke method `tampilkanSetoran()`.

### Implementasi Runtime Polymorphism

```java
static void tampilkanSetoran(SetoranSampah setoran) {
    setoran.tampilkanInformasi();
}
```

Method ini menerima parameter bertipe superclass `SetoranSampah`.

Walaupun demikian, objek yang diterima dapat berasal dari subclass yang berbeda.

Ketika `tampilkanInformasi()` dipanggil, Java menjalankan implementasi berdasarkan class objek sebenarnya.

Contohnya:

- Objek `SetoranKertas` menjalankan method milik `SetoranKertas`.
- Objek `SetoranPlastik` menjalankan method milik `SetoranPlastik`.
- Objek `SetoranBotolPET` menjalankan method milik `SetoranBotolPET`.

Inilah penerapan Runtime Polymorphism melalui Dynamic Method Dispatch.

### Method prosesSemuaDaurUlang()

Method ini digunakan untuk menjalankan proses daur ulang seluruh transaksi.

```java
for (SetoranSampah setoran : daftarSetoran) {

    if (setoran instanceof DapatDidaurUlang material) {

        System.out.println(
            "Nasabah: " + setoran.getNamaNasabah()
        );

        material.prosesDaurUlang();
    }
}
```

Penjelasan:

- Perulangan `for-each` digunakan untuk mengakses setiap objek setoran.
- `instanceof` digunakan untuk memeriksa apakah objek mendukung interface `DapatDidaurUlang`.
- `material` merupakan pattern variable yang dapat digunakan sebagai referensi bertipe interface setelah pemeriksaan berhasil.
- `prosesDaurUlang()` menjalankan implementasi sesuai jenis objek sebenarnya.

Penggunaan interface memungkinkan proses daur ulang dijalankan tanpa harus mengetahui class konkret objek terlebih dahulu.

### Method tampilkanRingkasan()

Method ini digunakan untuk menghitung jumlah transaksi dan total nilai seluruh setoran.

```java
double totalSetoran = 0;

for (SetoranSampah setoran : daftarSetoran) {
    totalSetoran += setoran.hitungNilaiSetoran();
}
```

Perulangan mengakses seluruh objek yang tersimpan dalam `ArrayList`.

Method `hitungNilaiSetoran()` berasal dari superclass `SetoranSampah`, sehingga dapat dipanggil melalui referensi superclass.

Hasil perhitungan kemudian ditampilkan sebagai ringkasan transaksi.

### Method bacaInteger() dan bacaDouble()

Kedua method ini digunakan untuk menerima input angka dari pengguna.

```java
static int bacaInteger() {
    while (true) {
        try {
            int nilai = Integer.parseInt(input.nextLine());
            return nilai;
        } catch (NumberFormatException e) {
            System.out.print("Masukkan angka yang valid: ");
        }
    }
}
```

Method `bacaInteger()` membaca input bilangan bulat dan menangani kesalahan apabila pengguna memasukkan format yang tidak sesuai.

Sementara itu, `bacaDouble()` digunakan untuk membaca angka desimal, termasuk input yang menggunakan koma sebagai pemisah desimal.

Kedua method tersebut membantu menjaga proses input agar lebih terkontrol.

### Method formatRupiah()

```java
static String formatRupiah(double nilai) {
    return String.format("%,.0f", nilai).replace(',', '.');
}
```

Method ini digunakan untuk mengubah nilai numerik menjadi format rupiah yang lebih mudah dibaca.

Contoh:

```text
15000 → 15.000
3000  → 3.000
```

## 🧠 Konsep OOP yang Diterapkan

Berikut rangkuman konsep OOP yang digunakan dalam pengembangan EcoCycle Pertemuan 10.

| Konsep | Implementasi |
|---|---|
| Class & Object | Seluruh class dan objek transaksi setoran |
| Encapsulation | Atribut `private`, getter, dan setter |
| Inheritance | `extends` |
| Superclass | `SetoranSampah` |
| Subclass | `SetoranKertas`, `SetoranPlastik`, `SetoranBotolPET` |
| Constructor | Inisialisasi objek setoran |
| `super()` | Memanggil constructor superclass |
| Method Overriding | `@Override` |
| `super.method()` | Memanggil implementasi method superclass |
| Hierarchical Inheritance | Kertas dan plastik mewarisi SetoranSampah |
| Multilevel Inheritance | Botol PET mewarisi SetoranPlastik |
| Interface | `DapatDidaurUlang` |
| Multiple Inheritance melalui Interface | Class mewarisi superclass dan mengimplementasikan interface |
| Runtime Polymorphism | Referensi superclass menjalankan method sesuai objek sebenarnya |
| Collection | `ArrayList<SetoranSampah>` |
| Input | `Scanner` |
| Percabangan | `switch` |
| Perulangan | `do-while` dan `for-each` |
| Validasi Input | `try-catch` dan pemeriksaan nilai |

## 🔄 Alur Program

Berikut urutan proses yang dilakukan ketika aplikasi EcoCycle dijalankan:

1. Program dimulai melalui method `main()`.
2. Method `jalankanAplikasi()` dipanggil.
3. Program menampilkan judul dan menu utama EcoCycle.
4. Pengguna memilih menu yang tersedia.
5. Jika memilih tambah setoran, program meminta jenis sampah.
6. Pengguna memasukkan nama nasabah, berat sampah, harga per kilogram, serta informasi tambahan sesuai jenis sampah.
7. Program membuat objek dari subclass yang dipilih.
8. Objek disimpan ke dalam `ArrayList<SetoranSampah>`.
9. Jika memilih lihat semua setoran, program mengakses seluruh objek dan menampilkan informasi melalui Runtime Polymorphism.
10. Jika memilih proses daur ulang, program menjalankan method `prosesDaurUlang()` melalui interface.
11. Jika memilih ringkasan, program menghitung jumlah transaksi dan total nilai seluruh setoran.
12. Program kembali menampilkan menu hingga pengguna memilih keluar.

## 🖥️ Output Program

Berikut gambaran simulasi penggunaan aplikasi EcoCycle Pertemuan 10.

### 1. Menu Utama

```text
====================================
       EcoCycle - Bank Sampah
          Pertemuan 10
====================================

========== MENU UTAMA ==========
1. Tambah Setoran
2. Lihat Semua Setoran
3. Proses Daur Ulang
4. Ringkasan Setoran
5. Keluar
================================
Pilih menu:
```

### 2. Menambahkan Setoran

Contoh pengguna menambahkan setoran kertas:

```text
====== TAMBAH SETORAN ======
1. Sampah Kertas
2. Sampah Plastik
3. Botol PET
Pilih jenis setoran: 1

Nama Nasabah: Ilham
Berat Sampah (kg): 5
Harga per Kg (Rp): 3000
Jenis Kertas: Kardus

Setoran berhasil ditambahkan!
Nilai Setoran: Rp15.000
```

### 3. Melihat Seluruh Setoran

Jika pengguna telah menambahkan beberapa transaksi, program menampilkan informasi setiap objek berdasarkan jenis setoran.

Contoh:

```text
====== DAFTAR SETORAN ======

Setoran ke-1
=== SETORAN SAMPAH KERTAS ===
Nama Nasabah : Ilham
Berat Sampah : 5.0 kg
Harga per Kg : Rp3.000
Nilai Setoran: Rp15.000
Jenis Kertas: Kardus

Setoran ke-2
=== SETORAN SAMPAH PLASTIK ===
Nama Nasabah : Budi
Berat Sampah : 4.0 kg
Harga per Kg : Rp2.000
Nilai Setoran: Rp8.000
Jenis Plastik: Botol Plastik
```

### 4. Proses Daur Ulang

```text
====== PROSES DAUR ULANG ======

Nasabah: Ilham
Kertas dipilah, dihancurkan, dan diproses menjadi bahan kertas baru.

Nasabah: Budi
Plastik dipilah, dibersihkan, dan diolah menjadi bahan baku plastik.
```

### 5. Ringkasan Setoran

```text
====== RINGKASAN SETORAN ======

Jumlah Transaksi : 2
Total Nilai      : Rp23.000
```

**Catatan:** Output di atas merupakan ilustrasi simulasi berdasarkan data contoh. Hasil aktual bergantung pada input transaksi yang dimasukkan pengguna.

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Periksa instalasi Java:

```bash
java -version
javac -version
```

Pastikan terminal berada di root repository **Belajar Java**.

### 1. Kompilasi Program

```bash
javac -d out src/project_ecocycle/pertemuan_10/*.java
```

Perintah tersebut digunakan untuk mengompilasi seluruh file Java pada folder Pertemuan 10.

Hasil kompilasi akan disimpan dalam folder `out`.

### 2. Menjalankan Program

```bash
java -cp out project_ecocycle.pertemuan_10.EcoCycle
```

Jika proses kompilasi berhasil, aplikasi EcoCycle akan menampilkan menu utama dan pengguna dapat mulai melakukan transaksi setoran sampah.

**Catatan:** Program menggunakan `ArrayList` sehingga data transaksi hanya tersimpan selama aplikasi berjalan. Data belum disimpan secara permanen ke database atau file.

## 📝 Kesimpulan

Pengembangan EcoCycle pada Pertemuan 10 menunjukkan penerapan konsep Polymorphism dalam sebuah aplikasi Java yang dikembangkan secara bertahap.

Melalui superclass `SetoranSampah`, berbagai jenis setoran dapat dikelola menggunakan satu tipe referensi yang sama. Setiap subclass tetap memiliki implementasi method yang berbeda sesuai karakteristiknya.

Penggunaan `ArrayList<SetoranSampah>` memungkinkan aplikasi menyimpan berbagai objek setoran secara dinamis. Selanjutnya, Method Overriding dan Runtime Polymorphism memungkinkan setiap objek menjalankan perilaku yang sesuai ketika method dipanggil.

Selain itu, penggunaan `Scanner` membuat aplikasi dapat menerima input transaksi secara langsung dari pengguna. Interface `DapatDidaurUlang` tetap digunakan untuk menyediakan perilaku daur ulang pada setiap jenis material.

Dengan pengembangan ini, EcoCycle menjadi aplikasi yang lebih interaktif, fleksibel, dan terstruktur, sekaligus menunjukkan bagaimana konsep Inheritance, Encapsulation, Interface, dan Polymorphism dapat dikombinasikan dalam sebuah project Java.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Project:** EcoCycle — Bank Sampah

**Meeting:** Pertemuan 10

**Topic:** Polymorphism

**Language:** Java