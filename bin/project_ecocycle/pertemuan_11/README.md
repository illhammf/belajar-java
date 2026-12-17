# EcoCycle — Pertemuan 11 (Exception Handling)

EcoCycle merupakan project simulasi sistem bank sampah yang dikembangkan menggunakan bahasa pemrograman Java dengan pendekatan Object-Oriented Programming (OOP).

Pada pertemuan sebelumnya, project EcoCycle telah dikembangkan dengan menerapkan konsep **Inheritance, Interface, dan Polymorphism**. Struktur superclass dan subclass memungkinkan setiap jenis sampah memiliki karakteristik serta perilaku yang berbeda.

Pada Pertemuan 11, project ini dikembangkan lebih lanjut dengan menerapkan konsep **Exception Handling**. Tujuannya adalah agar aplikasi dapat menangani kesalahan ketika pengguna memasukkan data yang tidak sesuai dengan tipe data yang diharapkan.

Implementasi dilakukan pada proses input menu, berat sampah, dan harga per kilogram menggunakan mekanisme `try-catch`, sehingga program dapat meminta pengguna memasukkan kembali data yang benar tanpa harus langsung mengalami penghentian akibat kesalahan input.

Selain itu, struktur OOP yang telah dibuat pada pertemuan sebelumnya tetap dipertahankan agar pengembangan project berlangsung secara bertahap.

## 📚 Daftar Isi

- [Tujuan Pengembangan](#-tujuan-pengembangan)
- [Struktur Folder](#-struktur-folder)
- [Gambaran Arsitektur](#-gambaran-arsitektur)
- [1. DapatDidaurUlang.java](#1-dapatdidaurulangjava)
- [2. SetoranSampah.java](#2-setoransampahjava)
- [3. SetoranKertas.java](#3-setorankertasjava)
- [4. SetoranPlastik.java](#4-setoranplastikjava)
- [5. SetoranBotolPET.java](#5-setoranbotolpetjava)
- [6. EcoCycle.java](#6-ecocyclejava)
- [Konsep Exception Handling](#-konsep-exception-handling)
- [Konsep OOP yang Dipertahankan](#-konsep-oop-yang-dipertahankan)
- [Alur Program](#-alur-program)
- [Output Program](#-output-program)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Kesimpulan](#-kesimpulan)

## 🎯 Tujuan Pengembangan

Pengembangan EcoCycle pada Pertemuan 11 bertujuan untuk:

1. Memahami konsep Exception Handling pada Java.
2. Menggunakan blok `try` untuk menjalankan kode yang berpotensi menghasilkan exception.
3. Menggunakan blok `catch` untuk menangani exception.
4. Mengenali dan menangani `NumberFormatException`.
5. Mengimplementasikan perulangan `while` untuk meminta input kembali ketika terjadi kesalahan.
6. Menerapkan validasi input menggunakan `Integer.parseInt()` dan `Double.parseDouble()`.
7. Menjaga agar aplikasi tetap berjalan ketika pengguna memasukkan data dengan format yang tidak sesuai.
8. Mempertahankan konsep Encapsulation, Inheritance, Interface, dan Polymorphism dari pertemuan sebelumnya.
9. Mengintegrasikan Exception Handling ke dalam aplikasi simulasi bank sampah EcoCycle.

## 📂 Struktur Folder

Berikut struktur project EcoCycle pada Pertemuan 11:

```text
project_ecocycle/
│
├── pertemuan_03/
├── pertemuan_04/
├── pertemuan_05/
├── pertemuan_06/
├── pertemuan_07/
├── pertemuan_08/
├── pertemuan_09/
├── pertemuan_10/
│
└── pertemuan_11/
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
| `EcoCycle.java` | Class utama untuk menjalankan aplikasi, menampilkan menu, menerima input, dan mengelola transaksi. |
| `SetoranSampah.java` | Superclass yang menyimpan atribut dan method umum setiap transaksi setoran sampah. |
| `SetoranKertas.java` | Subclass untuk merepresentasikan setoran sampah kertas. |
| `SetoranPlastik.java` | Subclass untuk merepresentasikan setoran sampah plastik. |
| `SetoranBotolPET.java` | Subclass dari `SetoranPlastik` yang merepresentasikan setoran botol PET. |
| `DapatDidaurUlang.java` | Interface yang mendefinisikan perilaku proses daur ulang. |

## 🏗️ Gambaran Arsitektur

Project EcoCycle tetap menggunakan struktur pewarisan yang telah dikembangkan pada pertemuan sebelumnya.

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

Dengan struktur tersebut, `SetoranBotolPET` dapat menggunakan fitur yang berasal dari dua tingkat superclass.

### 3. Interface

EcoCycle juga menggunakan interface `DapatDidaurUlang` untuk mendefinisikan perilaku daur ulang.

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

Interface tersebut mendefinisikan method `prosesDaurUlang()` yang diimplementasikan oleh class terkait.

### 4. Hubungan Exception Handling dengan Arsitektur

Pada Pertemuan 11, Exception Handling diterapkan terutama pada class `EcoCycle.java`.

Class tersebut bertanggung jawab menerima input pengguna. Oleh karena itu, bagian pembacaan input menjadi salah satu bagian yang perlu dilindungi dari kesalahan format data.

```text
             EcoCycle
                 |
                 v
           Membaca Input
                 |
                 v
             try-catch
                 |
          +------+------+
          |             |
          v             v
       Berhasil       Exception
          |             |
          v             v
     Proses Data    Tampilkan Pesan
                        |
                        v
                   Input Ulang
```

Dengan pendekatan ini, kesalahan input tidak langsung menghentikan keseluruhan proses aplikasi.

## 1. DapatDidaurUlang.java

`DapatDidaurUlang` merupakan interface yang digunakan untuk mendefinisikan perilaku daur ulang pada setiap jenis sampah.

### Source Code

```java
package project_ecocycle.pertemuan_11;

public interface DapatDidaurUlang {

    void prosesDaurUlang();
}
```

### Penjelasan

Keyword `interface` digunakan untuk membuat kontrak yang harus dipenuhi oleh class yang mengimplementasikannya.

Method:

```java
void prosesDaurUlang();
```

merupakan deklarasi method tanpa implementasi.

Class yang menggunakan interface ini harus menyediakan implementasi method tersebut.

Pada EcoCycle, interface ini digunakan oleh:

- `SetoranKertas`
- `SetoranPlastik`

Sementara itu, `SetoranBotolPET` mendapatkan perilaku tersebut melalui inheritance dari `SetoranPlastik`.

## 2. SetoranSampah.java

`SetoranSampah` merupakan superclass utama yang menjadi dasar bagi seluruh jenis setoran sampah.

Class ini menyimpan data umum yang dimiliki setiap transaksi setoran.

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

Semua atribut menggunakan access modifier `private` untuk menerapkan Encapsulation.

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

Constructor digunakan untuk menginisialisasi objek ketika dibuat.

Pada implementasi ini, constructor memanggil setter agar nilai yang diberikan melewati proses validasi.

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

### Method formatRupiah()

```java
protected String formatRupiah(double nilai) {
    return String.format("%,.0f", nilai).replace(',', '.');
}
```

Method ini digunakan untuk memformat angka agar lebih mudah dibaca dalam bentuk nilai rupiah.

Access modifier `protected` memungkinkan method digunakan oleh subclass.

## 3. SetoranKertas.java

`SetoranKertas` merupakan subclass yang mewarisi class `SetoranSampah` sekaligus mengimplementasikan interface `DapatDidaurUlang`.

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

Annotation `@Override` digunakan untuk menandai bahwa subclass menyediakan implementasi baru dari method yang diwariskan.

Pemanggilan:

```java
super.tampilkanInformasi();
```

digunakan untuk menjalankan implementasi method milik superclass sebelum menampilkan informasi khusus jenis kertas.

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

## 4. SetoranPlastik.java

`SetoranPlastik` merupakan subclass dari `SetoranSampah` yang juga mengimplementasikan interface `DapatDidaurUlang`.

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

Class ini menerapkan konsep Multilevel Inheritance.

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

Pada contoh program, botol PET menggunakan kode resin seperti `PET-1`.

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

Karena `SetoranPlastik` merupakan subclass dari `SetoranSampah`, constructor tersebut juga memanggil constructor superclass berikutnya.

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

Method ini menggantikan implementasi `tampilkanInformasi()` yang diwariskan dari `SetoranPlastik`.

### Method prosesDaurUlang()

```java
@Override
public void prosesDaurUlang() {
    System.out.println(
        "Botol PET dipilah, dibersihkan, dan diproses menjadi serpihan plastik untuk didaur ulang."
    );
}
```

Meskipun `SetoranBotolPET` tidak mengimplementasikan interface secara langsung, class ini mewarisi interface `DapatDidaurUlang` melalui `SetoranPlastik`.

Method tersebut kemudian di-override untuk memberikan perilaku daur ulang yang lebih spesifik.

## 6. EcoCycle.java

`EcoCycle` merupakan class utama yang bertanggung jawab menjalankan aplikasi.

Pada Pertemuan 11, class ini menjadi bagian utama penerapan Exception Handling.

Beberapa pengembangan yang dilakukan meliputi:

- Penggunaan `Scanner` untuk menerima input pengguna.
- Penggunaan `ArrayList` untuk menyimpan transaksi.
- Penggunaan `try-catch` untuk menangani kesalahan input.
- Penggunaan perulangan untuk meminta input kembali.
- Pemanfaatan polymorphism ketika menampilkan dan memproses berbagai jenis setoran.

### A. Scanner

```java
private static final Scanner input = new Scanner(System.in);
```

`Scanner` digunakan untuk membaca input yang diberikan pengguna melalui terminal.

Keyword `static` memungkinkan objek Scanner digunakan oleh method static di dalam class.

Keyword `final` mencegah variabel `input` diarahkan kembali ke objek Scanner yang berbeda.

### B. ArrayList dengan Superclass

```java
private static final ArrayList<SetoranSampah> daftarSetoran =
        new ArrayList<>();
```

`ArrayList` digunakan untuk menyimpan kumpulan objek setoran.

Menariknya, tipe data yang digunakan adalah `SetoranSampah`, yaitu superclass dari beberapa jenis setoran.

Dengan demikian, satu daftar dapat menyimpan objek:

- `SetoranKertas`
- `SetoranPlastik`
- `SetoranBotolPET`

Hal ini merupakan penerapan Polymorphism.

### C. Method main()

```java
public static void main(String[] args) {
    jalankanAplikasi();
}
```

Method `main()` merupakan titik awal eksekusi program Java.

Ketika program dijalankan, method ini akan memanggil `jalankanAplikasi()`.

### D. Method jalankanAplikasi()

```java
static void jalankanAplikasi() {

    int pilihan;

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
                System.out.println(
                    "\nTerima kasih telah menggunakan EcoCycle!"
                );
                break;

            default:
                System.out.println("\nPilihan tidak valid!");
        }

        if (pilihan != 5) {
            System.out.println("\nTekan Enter untuk melanjutkan...");
            input.nextLine();
        }

    } while (pilihan != 5);

    input.close();
}
```

Method ini mengatur alur utama aplikasi menggunakan perulangan `do-while`.

Pengguna akan terus melihat menu hingga memilih angka 5.

### E. Method tambahSetoran()

Method `tambahSetoran()` digunakan untuk menambahkan transaksi baru.

Prosesnya dimulai dengan meminta pengguna memilih jenis sampah, kemudian memasukkan nama nasabah, berat, dan harga per kilogram.

Contoh validasi nama:

```java
if (nama.isBlank()) {
    System.out.println("Nama nasabah tidak boleh kosong!");
    return;
}
```

Method `isBlank()` digunakan untuk memeriksa apakah string kosong atau hanya berisi whitespace.

Keyword `return` digunakan untuk menghentikan proses penambahan setoran apabila data tidak memenuhi ketentuan.

Validasi berat dan harga juga dilakukan:

```java
if (berat <= 0) {
    System.out.println("Berat harus lebih dari 0!");
    return;
}

if (harga < 0) {
    System.out.println("Harga tidak boleh negatif!");
    return;
}
```

Setelah seluruh data valid, program membuat objek sesuai jenis setoran yang dipilih.

Contoh:

```java
setoran = new SetoranKertas(
    nama, berat, harga, jenisKertas
);
```

Objek tersebut kemudian disimpan ke dalam `ArrayList`:

```java
daftarSetoran.add(setoran);
```

### F. Method tampilkanSemuaSetoran()

Method ini digunakan untuk menampilkan seluruh transaksi yang telah disimpan.

```java
for (int i = 0; i < daftarSetoran.size(); i++) {

    System.out.println("\nSetoran ke-" + (i + 1));

    tampilkanSetoran(daftarSetoran.get(i));
}
```

Perulangan `for` digunakan untuk membaca setiap elemen dalam `ArrayList`.

Selanjutnya, method `tampilkanSetoran()` dipanggil:

```java
static void tampilkanSetoran(SetoranSampah setoran) {
    setoran.tampilkanInformasi();
}
```

Walaupun parameter menggunakan tipe superclass `SetoranSampah`, Java akan menjalankan method sesuai objek subclass sebenarnya.

Hal ini merupakan Runtime Polymorphism.

### G. Method prosesSemuaDaurUlang()

```java
for (SetoranSampah setoran : daftarSetoran) {

    if (setoran instanceof DapatDidaurUlang material) {

        System.out.println("\nNasabah: " +
                setoran.getNamaNasabah());

        material.prosesDaurUlang();
    }
}
```

Method ini digunakan untuk menjalankan proses daur ulang seluruh transaksi.

Keyword `instanceof` digunakan untuk memeriksa apakah objek merupakan implementasi dari interface `DapatDidaurUlang`.

Pada kode tersebut digunakan pattern matching:

```java
setoran instanceof DapatDidaurUlang material
```

Jika kondisi terpenuhi, variabel `material` dapat langsung digunakan sebagai referensi bertipe `DapatDidaurUlang`.

### H. Method tampilkanRingkasan()

Method ini digunakan untuk menghitung jumlah transaksi dan total nilai seluruh setoran.

```java
double totalSetoran = 0;

for (SetoranSampah setoran : daftarSetoran) {
    totalSetoran += setoran.hitungNilaiSetoran();
}
```

Perulangan `for-each` digunakan untuk membaca setiap objek dalam daftar setoran.

Method `hitungNilaiSetoran()` dipanggil untuk memperoleh nilai setiap transaksi, kemudian seluruh nilai dijumlahkan.

### I. Method bacaInteger()

Bagian ini merupakan salah satu implementasi utama Exception Handling pada Pertemuan 11.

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

Method ini digunakan untuk membaca input berupa bilangan bulat.

**Penjelasan sintaks:**

1. `while (true)`

   Membuat perulangan tanpa batas yang akan terus berjalan sampai terdapat kondisi untuk keluar.

2. `try`

   Menampung kode yang berpotensi menghasilkan exception.

3. `Integer.parseInt()`

   Mengubah input berbentuk String menjadi tipe data `int`.

4. `return nilai`

   Mengembalikan nilai apabila konversi berhasil sekaligus menghentikan method.

5. `catch (NumberFormatException e)`

   Menangkap kesalahan ketika input tidak dapat dikonversi menjadi bilangan bulat.

6. Pesan kesalahan

   Jika terjadi kesalahan, program menampilkan pesan dan mengulangi proses input.

**Contoh ketika pengguna memasukkan huruf:**

```text
Pilih menu: abc
Masukkan angka yang valid:
```

Program tidak langsung berhenti, tetapi meminta input kembali.

### J. Method bacaDouble()

```java
static double bacaDouble() {
    while (true) {
        try {
            double nilai = Double.parseDouble(
                input.nextLine().replace(',', '.')
            );

            if (Double.isFinite(nilai)) {
                return nilai;
            }

            System.out.print("Masukkan angka yang valid: ");

        } catch (NumberFormatException e) {
            System.out.print("Masukkan angka yang valid: ");
        }
    }
}
```

Method ini digunakan untuk membaca input berupa bilangan desimal.

**Penjelasan sintaks:**

- `Double.parseDouble()` digunakan untuk mengubah String menjadi tipe data `double`.
- `replace(',', '.')` memungkinkan pengguna memasukkan angka desimal menggunakan koma.
- `Double.isFinite()` digunakan untuk memastikan angka bukan `NaN` maupun nilai tak terhingga.
- `return nilai` mengembalikan angka apabila input valid.
- `catch (NumberFormatException e)` menangani kesalahan konversi input.

Contoh input yang dapat diterima:

```text
5
2.5
2,5
```

Contoh input yang tidak dapat diterima:

```text
abc
lima
```

Jika terjadi kesalahan, program akan meminta input kembali.

### K. Method formatRupiah()

```java
static String formatRupiah(double nilai) {
    return String.format("%,.0f", nilai).replace(',', '.');
}
```

Method ini digunakan untuk mengubah angka menjadi format yang lebih mudah dibaca.

Contoh:

```text
15000  -> 15.000
38000  -> 38.000
```

## 🛡️ Konsep Exception Handling

Exception Handling merupakan mekanisme dalam Java yang digunakan untuk menangani kesalahan ketika program sedang dijalankan.

Kesalahan tersebut dapat terjadi karena berbagai kondisi, misalnya pengguna memasukkan huruf ketika program mengharapkan angka.

Tanpa penanganan yang tepat, kesalahan dapat menyebabkan program berhenti secara tidak normal.

Pada EcoCycle, Exception Handling diterapkan menggunakan beberapa komponen berikut.

### 1. try

Blok `try` digunakan untuk menampung kode yang berpotensi menghasilkan exception.

Contoh:

```java
try {
    int nilai = Integer.parseInt(input.nextLine());
    return nilai;
}
```

Program mencoba mengubah input pengguna menjadi bilangan bulat.

Apabila proses tersebut berhasil, nilai akan dikembalikan.

Namun, apabila input tidak sesuai, Java akan menghasilkan exception.

### 2. catch

Blok `catch` digunakan untuk menangkap dan menangani exception yang terjadi di dalam blok `try`.

Contoh:

```java
catch (NumberFormatException e) {
    System.out.print("Masukkan angka yang valid: ");
}
```

Pada contoh tersebut, program menangani kesalahan konversi angka dengan menampilkan pesan kepada pengguna.

Variabel `e` merupakan objek exception yang dapat digunakan untuk memperoleh informasi mengenai kesalahan.

### 3. NumberFormatException

`NumberFormatException` merupakan jenis exception yang muncul ketika program mencoba mengonversi String menjadi angka, tetapi isi String tidak memiliki format angka yang sesuai.

Contoh:

```java
Integer.parseInt("abc");
```

Kode tersebut akan menghasilkan `NumberFormatException` karena teks `"abc"` tidak dapat diubah menjadi bilangan bulat.

Dalam EcoCycle, exception ini ditangani pada:

- `bacaInteger()`
- `bacaDouble()`

### 4. while (true)

Perulangan `while (true)` digunakan agar program dapat meminta input kembali ketika terjadi kesalahan.

Contoh:

```java
while (true) {
    try {
        int nilai = Integer.parseInt(input.nextLine());
        return nilai;

    } catch (NumberFormatException e) {
        System.out.print("Masukkan angka yang valid: ");
    }
}
```

Perulangan akan terus berjalan selama input belum berhasil dikonversi.

Ketika input valid, `return` akan menghentikan method.

### 5. finally

Pada materi Exception Handling, Java juga menyediakan blok `finally`.

Blok ini umumnya digunakan untuk menjalankan kode pembersihan yang perlu dilakukan setelah proses `try-catch`, baik ketika terjadi exception maupun tidak.

Contoh:

```java
try {
    System.out.println("Proses dijalankan.");

} catch (Exception e) {
    System.out.println("Terjadi kesalahan.");

} finally {
    System.out.println("Proses selesai.");
}
```

**Catatan:** Pada implementasi EcoCycle Pertemuan 11 saat ini, blok `finally` belum digunakan. Materi tersebut tetap dipelajari melalui contoh terpisah pada folder materi Pertemuan 11.

### 6. Perbedaan Exception Handling dan Validasi Biasa

Tidak semua kesalahan input harus ditangani menggunakan exception.

Pada EcoCycle, terdapat dua pendekatan:

| Pendekatan | Implementasi | Fungsi |
|---|---|---|
| Exception Handling | `try-catch` | Menangani input yang gagal dikonversi menjadi angka. |
| Validasi biasa | `if` | Memeriksa nama kosong, berat tidak valid, dan harga negatif. |

Contohnya, ketika pengguna memasukkan `"abc"` untuk berat sampah, `Double.parseDouble()` akan menghasilkan `NumberFormatException`.

Namun, ketika pengguna memasukkan `-5`, input tersebut tetap dapat dikonversi menjadi angka. Oleh karena itu, program menggunakan kondisi `if` untuk menolak nilai negatif.

Kedua pendekatan tersebut saling melengkapi dalam menjaga validitas data.

## 🧠 Konsep OOP yang Dipertahankan

Berikut rangkuman konsep OOP yang tetap digunakan dalam pengembangan EcoCycle Pertemuan 11.

| Konsep | Implementasi |
|---|---|
| Class & Object | Seluruh class dan objek transaksi setoran. |
| Encapsulation | Atribut `private`, getter, dan setter. |
| Constructor | Inisialisasi objek setoran. |
| Inheritance | Keyword `extends`. |
| Superclass | `SetoranSampah`. |
| Subclass | `SetoranKertas`, `SetoranPlastik`, `SetoranBotolPET`. |
| `super()` | Memanggil constructor superclass. |
| Method Overriding | Annotation `@Override`. |
| Interface | `DapatDidaurUlang`. |
| Hierarchical Inheritance | Kertas dan plastik mewarisi `SetoranSampah`. |
| Multilevel Inheritance | Botol PET mewarisi `SetoranPlastik`. |
| Polymorphism | ArrayList menggunakan tipe referensi `SetoranSampah`. |
| Exception Handling | `try-catch` dan `NumberFormatException`. |
| Input Validation | `Integer.parseInt()`, `Double.parseDouble()`, dan percabangan `if`. |
| Collection | `ArrayList` untuk menyimpan transaksi. |

## 🔄 Alur Program

Berikut urutan proses yang dilakukan ketika aplikasi dijalankan:

1. Program dimulai melalui method `main()`.
2. Method `jalankanAplikasi()` dipanggil.
3. Program menampilkan judul dan menu utama.
4. Pengguna memasukkan pilihan menu.
5. Method `bacaInteger()` membaca dan memvalidasi format input.
6. Jika input bukan angka, `NumberFormatException` ditangani melalui `catch`.
7. Jika input valid, program menjalankan menu sesuai pilihan.
8. Ketika pengguna memilih tambah setoran, program meminta data transaksi.
9. Program memvalidasi nama nasabah, berat, dan harga.
10. Program membuat objek sesuai jenis sampah yang dipilih.
11. Objek disimpan ke dalam `ArrayList<SetoranSampah>`.
12. Pengguna dapat melihat seluruh setoran, menjalankan proses daur ulang, atau melihat ringkasan transaksi.
13. Program terus berjalan hingga pengguna memilih menu keluar.

## 🖥️ Output Program

Berikut gambaran interaksi program EcoCycle Pertemuan 11.

### 1. Tampilan Menu Utama

```text
====================================
       EcoCycle - Bank Sampah
          Pertemuan 11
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

### 2. Pengujian Input Menu Tidak Valid

```text
Pilih menu: abc
Masukkan angka yang valid: 1
```

Program menangkap `NumberFormatException` dan meminta input kembali.

### 3. Menambahkan Setoran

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

### 4. Menampilkan Semua Setoran

```text
====== DAFTAR SETORAN ======

Setoran ke-1
=== SETORAN SAMPAH KERTAS ===
Nama Nasabah : Ilham
Berat Sampah : 5.0 kg
Harga per Kg : Rp3.000
Nilai Setoran: Rp15.000
Jenis Kertas: Kardus
```

### 5. Proses Daur Ulang

```text
====== PROSES DAUR ULANG ======

Nasabah: Ilham
Kertas dipilah, dihancurkan, dan diproses menjadi bahan kertas baru.
```

### 6. Ringkasan Setoran

```text
====== RINGKASAN SETORAN ======
Jumlah Transaksi : 1
Total Nilai      : Rp15.000
```

### 7. Keluar dari Program

```text
Terima kasih telah menggunakan EcoCycle!
```

**Catatan:** Output di atas merupakan ilustrasi salah satu skenario pengujian. Hasil sebenarnya bergantung pada data yang dimasukkan pengguna selama program berjalan.

## ▶️ Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Periksa instalasi Java melalui terminal:

```bash
java -version
javac -version
```

Pastikan terminal berada di root repository `Belajar Java`.

### 1. Kompilasi Program

```bash
javac -d out src/project_ecocycle/pertemuan_11/*.java
```

Perintah tersebut digunakan untuk mengompilasi seluruh file Java yang berada di folder Pertemuan 11.

Opsi `-d out` digunakan untuk menempatkan hasil kompilasi ke dalam folder `out`.

### 2. Menjalankan Program

```bash
java -cp out project_ecocycle.pertemuan_11.EcoCycle
```

Keterangan:

- `java`: Menjalankan aplikasi Java.
- `-cp out`: Menentukan folder tempat file hasil kompilasi berada.
- `project_ecocycle.pertemuan_11.EcoCycle`: Menentukan class utama yang akan dijalankan.

Jika proses kompilasi berhasil, program akan menampilkan menu utama EcoCycle.

## 📝 Kesimpulan

Pengembangan EcoCycle pada Pertemuan 11 menunjukkan penerapan konsep Exception Handling dalam sebuah aplikasi berbasis Java.

Melalui method `bacaInteger()` dan `bacaDouble()`, program dapat menangani kesalahan input yang terjadi ketika pengguna memasukkan data dengan format yang tidak sesuai.

Penggunaan `try-catch` bersama perulangan `while` memungkinkan program meminta input kembali tanpa harus menghentikan seluruh aplikasi.

Selain itu, project tetap mempertahankan berbagai konsep OOP yang telah dipelajari sebelumnya, seperti Encapsulation, Inheritance, Interface, dan Polymorphism.

Dengan pengembangan ini, EcoCycle menjadi aplikasi simulasi bank sampah yang memiliki mekanisme penanganan kesalahan input sekaligus mempertahankan struktur pemrograman berorientasi objek yang telah dibangun secara bertahap sejak pertemuan sebelumnya.

---

**Author:** Ilham Firmansyah

**Course:** Object-Oriented Programming (CSF308)

**Project:** EcoCycle — Bank Sampah

**Meeting:** Pertemuan 11

**Topic:** Exception Handling

**Language:** Java