# ♻️ EcoCycle — Sistem Pengelolaan Sampah Rumah Tangga dan Bank Sampah Digital

EcoCycle adalah project pembelajaran Java yang dikembangkan secara bertahap untuk menerapkan materi mata kuliah Pemrograman Berorientasi Objek (PBO). Studi kasusnya adalah bank sampah: nasabah menyetor sampah, petugas menimbang dan mencatatnya, lalu nilainya masuk ke saldo nasabah.

Project ini dimulai dari program terminal sederhana pada Pertemuan 3 dan menjadi aplikasi desktop pada Pertemuan 13. Pada Pertemuan 14, datanya disimpan di dalam database.

## 🎯 Tujuan Project

* Menerapkan materi PBO ke dalam satu project yang berkembang secara bertahap.
* Melatih pemrograman Java melalui studi kasus nyata.
* Memperlihatkan perubahan kode dari satu pertemuan ke pertemuan berikutnya.
* Mengintegrasikan Java dengan PostgreSQL, sejalan dengan mata kuliah Basis Data.
* Mendokumentasikan proses pengembangan project menggunakan GitHub.

## 📚 Perkembangan Project

Setiap folder berisi versi EcoCycle yang dapat dijalankan sendiri. Materi dari pertemuan sebelumnya tetap dipakai pada versi berikutnya.

| Pertemuan | Materi yang Ditambahkan | Perkembangan EcoCycle | Status |
|---|---|---|---|
| [03](./pertemuan_03/) | Control Statement | Menu utama dan pemilihan data sampah | ✅ |
| [04](./pertemuan_04/) | Function and Parameter | Proses program dipisah ke dalam method | ✅ |
| [05](./pertemuan_05/) | Encapsulation | Data setoran dipindahkan ke class `SetoranSampah` | ✅ |
| [06](./pertemuan_06/) | Encapsulation in Case Study | Setoran kertas dan plastik memiliki class sendiri | ✅ |
| [07](./pertemuan_07/) | Memory Management | Pengelolaan objek setoran di memori | ✅ |
| [08](./pertemuan_08/) | Inheritance | Botol PET ditambahkan sebagai turunan plastik | ✅ |
| [09](./pertemuan_09/) | Inheritance (Detail) | Penguatan multilevel inheritance dan interface | ✅ |
| [10](./pertemuan_10/) | Polymorphism | Berbagai jenis setoran diolah melalui satu tipe | ✅ |
| [11](./pertemuan_11/) | Exception Handling | Kesalahan input ditangani tanpa menghentikan program | ✅ |
| [12](./pertemuan_12/) | Java Collections Framework | Data nasabah, katalog, antrean, dan riwayat setoran | ✅ |
| [13](./pertemuan_13/) | Java GUI (Swing) | Aplikasi desktop dengan form, tabel, dan grafik | ✅ |
| [14](./pertemuan_14/) | JavaFX dan PostgreSQL | Tampilan JavaFX dan penyimpanan permanen | ✅ |

**Keterangan:** ✅ selesai.

## 🌱 Fitur pada Versi Terbaru

Versi [Pertemuan 14](./pertemuan_14/) mencakup:

* Pendataan nasabah.
* Pengelolaan jenis dan harga sampah.
* Pencatatan setoran dengan perhitungan nilai otomatis.
* Antrean daur ulang sesuai urutan masuk.
* Saldo, penarikan, dan riwayat transaksi nasabah.
* Jadwal penjemputan sampah.
* Laporan per periode, grafik, dan ekspor CSV.

## 🛠️ Teknologi

| Komponen | Digunakan pada |
|---|---|
| Java JDK 25 | Semua pertemuan |
| Visual Studio Code | Semua pertemuan |
| Git dan GitHub | Semua pertemuan |
| Java Swing | Pertemuan 13 |
| Apache Maven dan JavaFX 25 | Pertemuan 14 |
| PostgreSQL | Pertemuan 14 |

## ▶️ Cara Menjalankan

Semua perintah dijalankan dari direktori utama repository.

**Pertemuan 03–12** merupakan program terminal. Ganti `12` dengan pertemuan yang ingin dijalankan:

```powershell
javac -d out src/project_ecocycle/pertemuan_12/*.java
java -cp out project_ecocycle.pertemuan_12.EcoCycle
```

**Pertemuan 13** merupakan aplikasi desktop yang terdiri dari beberapa package:

```powershell
javac -d out -sourcepath src src/project_ecocycle/pertemuan_13/EcoCycle.java
java -cp out project_ecocycle.pertemuan_13.EcoCycle
```

**Pertemuan 14** merupakan project Maven dan memerlukan PostgreSQL:

```powershell
cd src/project_ecocycle/pertemuan_14
mvn javafx:run
```

Persiapan database dijelaskan di [README Pertemuan 14](./pertemuan_14/README.md). Bagian kode yang menghubungkannya dijelaskan di [README koneksi PostgreSQL](./pertemuan_14/src/main/java/database/README.md).

## 📂 Struktur Folder

```text
project_ecocycle/
├── pertemuan_03/
│   ├── EcoCycle.java
│   └── README.md
│
├── pertemuan_04/
│   ├── EcoCycle.java
│   └── README.md
│
├── pertemuan_05/
│   ├── EcoCycle.java
│   ├── SetoranSampah.java
│   └── README.md
│
├── pertemuan_06/
│   ├── SetoranSampah.java
│   ├── SetoranPlastik.java
│   ├── SetoranKertas.java
│   ├── EcoCycle.java
│   └── README.md
│
├── pertemuan_07/
│   ├── EcoCycle.java
│   ├── SetoranSampah.java
│   ├── SetoranPlastik.java
│   ├── SetoranKertas.java
│   └── README.md
│
├── pertemuan_08/
│   ├── EcoCycle.java
│   ├── SetoranSampah.java
│   ├── SetoranKertas.java
│   ├── SetoranPlastik.java
│   ├── SetoranBotolPET.java
│   ├── DapatDidaurUlang.java
│   └── README.md
│
├── pertemuan_09/
│   ├── EcoCycle.java
│   ├── SetoranSampah.java
│   ├── SetoranKertas.java
│   ├── SetoranPlastik.java
│   ├── SetoranBotolPET.java
│   ├── DapatDidaurUlang.java
│   └── README.md
│
├── pertemuan_10/
│   ├── EcoCycle.java
│   ├── SetoranSampah.java
│   ├── SetoranKertas.java
│   ├── SetoranPlastik.java
│   ├── SetoranBotolPET.java
│   ├── DapatDidaurUlang.java
│   └── README.md
│
├── pertemuan_11/
│   ├── EcoCycle.java
│   ├── SetoranSampah.java
│   ├── SetoranKertas.java
│   ├── SetoranPlastik.java
│   ├── SetoranBotolPET.java
│   ├── DapatDidaurUlang.java
│   └── README.md
│
├── pertemuan_12/
│   ├── EcoCycle.java
│   ├── Nasabah.java
│   ├── JenisSampah.java
│   ├── KatalogSampah.java
│   ├── SetoranSampah.java
│   ├── SetoranKertas.java
│   ├── SetoranPlastik.java
│   ├── SetoranBotolPET.java
│   ├── DapatDidaurUlang.java
│   └── README.md
│
├── pertemuan_13/
│   ├── model/
│   ├── data/
│   ├── tampilan/
│   ├── gaya/
│   ├── screenshot/
│   ├── EcoCycle.java
│   └── README.md
│
├── pertemuan_14/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   ├── app/
│   │       │   ├── controller/
│   │       │   ├── service/
│   │       │   ├── repository/
│   │       │   ├── database/
│   │       │   ├── model/
│   │       │   ├── exception/
│   │       │   └── util/
│   │       │
│   │       └── resources/
│   │           ├── css/
│   │           ├── database/
│   │           └── fxml/
│   │
│   ├── screenshot/
│   ├── pom.xml
│   └── README.md
│
└── README.md
```

## 👨‍💻 Pengembang

**Ilham Firmansyah**

Project pembelajaran Java untuk mata kuliah Pemrograman Berorientasi Objek (PBO).
