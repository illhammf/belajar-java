# Method Overriding

## Deskripsi

Method Overriding merupakan konsep dalam Object-Oriented Programming (OOP) ketika subclass mendefinisikan ulang method yang telah dimiliki oleh superclass.

Method yang di-override memiliki nama dan parameter yang sesuai dengan method superclass, tetapi dapat mempunyai implementasi yang berbeda.

Konsep ini memungkinkan setiap subclass memiliki perilaku khusus meskipun berasal dari superclass yang sama.

## Studi Kasus

Contoh ini menggunakan sistem pembayaran dengan dua metode pembayaran:

- Pembayaran tunai.
- Pembayaran melalui transfer bank.

Class `Pembayaran` bertindak sebagai superclass, sedangkan `PembayaranTunai` dan `PembayaranTransfer` merupakan subclass yang mengimplementasikan ulang method `prosesPembayaran()`.

## Struktur Folder

```text
method_overriding/
├── Pembayaran.java
├── PembayaranTunai.java
├── PembayaranTransfer.java
├── DemoMethodOverriding.java
└── README.md
```

## Penjelasan Program

### 1. Class Pembayaran

Class `Pembayaran` merupakan superclass yang menyimpan atribut `jumlah` dan menyediakan method `prosesPembayaran()`.

Method tersebut menjadi dasar yang dapat di-override oleh subclass.

### 2. Class PembayaranTunai

Class `PembayaranTunai` mewarisi class `Pembayaran` menggunakan `extends`.

Class ini mengimplementasikan ulang method `prosesPembayaran()` untuk menampilkan informasi pembayaran secara tunai.

### 3. Class PembayaranTransfer

Class `PembayaranTransfer` juga mewarisi class `Pembayaran`.

Selain atribut `jumlah`, class ini mempunyai atribut tambahan `namaBank` untuk menyimpan informasi bank tujuan.

Method `prosesPembayaran()` di-override agar dapat menampilkan informasi pembayaran melalui transfer.

### 4. Class DemoMethodOverriding

Class ini merupakan class utama yang digunakan untuk menjalankan program.

Program membuat dua objek, yaitu `PembayaranTunai` dan `PembayaranTransfer`, kemudian memanggil method `prosesPembayaran()` dari masing-masing objek.

## Konsep Java yang Digunakan

| Konsep | Penjelasan |
|---|---|
| Inheritance | Pewarisan atribut dan method dari superclass |
| Method Overriding | Mendefinisikan ulang method dari superclass |
| `extends` | Menghubungkan subclass dengan superclass |
| `@Override` | Annotation untuk menandai method yang di-override |
| `super()` | Memanggil constructor superclass |
| `protected` | Memberikan akses atribut kepada subclass |

## Memahami Annotation @Override

Annotation `@Override` digunakan untuk menandai bahwa suatu method dimaksudkan untuk meng-override method superclass atau mengimplementasikan method interface.

Penggunaan annotation ini membantu compiler mendeteksi kesalahan apabila method yang ditulis tidak sesuai dengan method yang hendak di-override.

Contoh:

```java
@Override
public void prosesPembayaran() {
    System.out.println("Pembayaran dilakukan secara tunai.");
}
```

## Perbedaan Overriding dan Overloading

- **Overriding:** subclass mendefinisikan ulang method yang diwarisi dari superclass.
- **Overloading:** beberapa method memiliki nama yang sama, tetapi daftar parameternya berbeda.

## Cara Menjalankan

Jalankan perintah berikut dari root repository:

```powershell
javac -d out src/pertemuan_09/materi/contoh/method_overriding/*.java
```

Kemudian jalankan:

```powershell
java -cp out pertemuan_09.materi.contoh.method_overriding.DemoMethodOverriding
```

## Kesimpulan

Method Overriding memungkinkan subclass memiliki implementasi method yang berbeda dari superclass.

Konsep ini membuat program lebih fleksibel karena setiap subclass dapat menyesuaikan perilakunya sesuai kebutuhan tanpa harus membuat nama method yang berbeda.

Method Overriding juga menjadi salah satu konsep dasar untuk memahami Polymorphism dalam Java.