# EcoCycle — Pertemuan 14: Aplikasi Desktop JavaFX dan PostgreSQL

## 📌 Deskripsi

Pada Pertemuan 14, aplikasi desktop EcoCycle dibuat ulang dengan **JavaFX**. Datanya disimpan di database **PostgreSQL**, sehingga tidak hilang ketika aplikasi ditutup.

Aplikasi ini dibuat untuk petugas bank sampah. Petugas menimbang sampah, mencatat setoran, memproses antrean daur ulang, mengatur penjemputan, serta mencairkan saldo nasabah.

Perubahan dari versi [Pertemuan 13](../pertemuan_13/README.md):

| Bagian | Pertemuan 13 | Pertemuan 14 |
|---|---|---|
| Tampilan | Java Swing, disusun di dalam kode Java | JavaFX, disusun dengan FXML dan CSS |
| Penyimpanan | Collection di memori, hilang saat aplikasi ditutup | Tabel PostgreSQL, tersimpan permanen |
| Aturan bank sampah | Satu class `BankSampah` | Dipisah menjadi beberapa class di package `service` |
| Pengambilan data | Dicari dan dijumlahkan dengan perulangan | Dikerjakan PostgreSQL melalui perintah SQL |
| Berat dan uang | `double` dan `long` | `BigDecimal` |
| Kesalahan | `IllegalArgumentException` | `ValidasiException` dan `DatabaseException` |
| Cara menjalankan | `javac` dan `java` | Apache Maven |

Tampilan kedua versi sengaja dibuat mirip agar perbedaan kodenya mudah dibandingkan. [Penjelasannya ada di README EcoCycle 13](../pertemuan_13/README.md#-mengapa-tampilannya-mirip-dengan-versi-javafx).

## 🎯 Tujuan Pembelajaran

Setelah mempelajari project ini, diharapkan mahasiswa mampu:

1. Membangun aplikasi desktop dengan JavaFX, FXML, dan CSS.
2. Menghubungkan Java dengan PostgreSQL menggunakan JDBC.
3. Merancang tabel, relasi, dan view untuk sebuah studi kasus.
4. Memisahkan tampilan, aturan, dan perintah SQL ke dalam class yang berbeda.
5. Menggunakan transaksi agar data tidak tersimpan setengah jadi.
6. Menjalankan pekerjaan database tanpa membuat jendela macet.
7. Menerapkan materi OOP sebelumnya di dalam aplikasi yang lebih besar.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Java JDK 25 | Bahasa pemrograman |
| JavaFX 25 | Tampilan aplikasi: FXML, CSS, TableView, dan BarChart |
| PostgreSQL | Database, diuji dengan versi 17 |
| JDBC | Cara Java berkomunikasi dengan database |
| Apache Maven | Mengunduh library dan menjalankan aplikasi |
| pgAdmin 4 | Aplikasi untuk membuat database dan melihat isinya, ikut terpasang bersama PostgreSQL |

JavaFX dan driver PostgreSQL diunduh otomatis oleh Maven berdasarkan `pom.xml`. Panduan memasang Maven tersedia di [Instalasi Apache Maven dan JavaFX](../../pertemuan_14/00_instalasi/README.md).

## 🐘 Kapan Harus Membuka PostgreSQL?

> Bagian kode yang menghubungkan aplikasi ke database dibahas di [Menghubungkan EcoCycle ke PostgreSQL](src/main/java/database/README.md).

PostgreSQL terdiri dari dua bagian yang sering dianggap sama:

- **Server PostgreSQL** menyimpan data dan melayani aplikasi. Di Windows, server ini berjalan sebagai *service* yang biasanya menyala otomatis bersama komputer. Server tidak memiliki jendela.
- **pgAdmin** adalah aplikasi untuk mengelola dan melihat isi database. EcoCycle tetap berjalan walaupun pgAdmin tidak dibuka.

| Waktu | Perlu membuka pgAdmin? | Yang dilakukan |
|---|---|---|
| Pertama kali memakai EcoCycle | Ya, satu kali | Membuat database kosong bernama `ecocycle` |
| Menjalankan EcoCycle sehari-hari | Tidak | Langsung jalankan aplikasinya |
| Ingin melihat isi tabel | Ya | Membuka tabel atau menjalankan query |
| Ingin mengulang dari data kosong | Ya | Menghapus database, lalu membuatnya lagi |

Tabel tidak perlu dibuat sendiri. Ketika berhasil terhubung, aplikasi menjalankan [`schema.sql`](src/main/resources/database/schema.sql) yang membuat seluruh tabel, view, dan katalog harga.

### Membuat Database di pgAdmin

1. Buka **pgAdmin 4** dari menu Start.
2. Buka **Servers**, lalu **PostgreSQL 17**. Masukkan password yang dibuat ketika memasang PostgreSQL.
3. Klik kanan **Databases**, pilih **Create**, lalu **Database...**
4. Isi kolom **Database** dengan `ecocycle`, lalu klik **Save**.

![Membuat database ecocycle di pgAdmin](screenshot/00-BuatDB.png)

Langkah ini juga dapat dilakukan dari aplikasi. Jika database belum ada, tombol **Buat database** muncul di halaman koneksi.

## ▶️ Cara Menjalankan

Periksa dulu apakah Java dan Maven sudah terpasang:

```powershell
java -version
mvn -version
```

Masuk ke folder project dari direktori utama repository, lalu jalankan:

```powershell
cd src/project_ecocycle/pertemuan_14
mvn javafx:run
```

Saat pertama kali dibuka:

1. Isi **Password** di halaman koneksi. Isian lain sudah sesuai dengan pengaturan bawaan PostgreSQL.
2. Klik **Hubungkan**. Jika muncul pesan bahwa database belum ada, klik **Buat database**.

   ![Halaman koneksi ke PostgreSQL](screenshot/01-Koneksi.png)

3. Halaman Beranda terbuka dalam keadaan kosong. Mulailah dengan menambah nasabah sendiri, atau klik **Isi data contoh** untuk mencoba aplikasi dengan 6 nasabah dan 21 setoran. Tombol ini hanya muncul selama belum ada nasabah.

   ![Beranda sebelum ada nasabah](screenshot/02-Beranda.png)

Jika **Ingat password di komputer ini** dicentang, aplikasi langsung terhubung ketika dibuka kembali.

> **Penting:** password disimpan sebagai teks biasa di file `database.properties`. File tersebut sudah didaftarkan di `.gitignore` agar tidak terunggah ke GitHub. Jangan mencentang pilihan itu di komputer umum.

## 🖥️ Halaman Aplikasi

| Halaman | Kegunaan |
|---|---|
| Koneksi | Menghubungkan aplikasi dengan PostgreSQL dan membuat database jika belum ada |
| Beranda | Ringkasan bulan ini, grafik enam bulan, setoran terbaru, dan jadwal terdekat |
| Setoran | Mencatat, mencari, mengubah, dan menghapus setoran. Nilainya langsung dihitung ketika berat diketik |
| Antrean daur ulang | Memproses setoran menurut urutan masuk beserta langkah daur ulangnya |
| Penjemputan | Menjadwalkan, mengubah, menyelesaikan, dan membatalkan penjemputan |
| Data nasabah | Mengelola nama, nomor HP, dan alamat nasabah |
| Saldo | Menampilkan riwayat saldo dan mencatat penarikan |
| Harga sampah | Mengelola jenis sampah dan harga per kilogram |
| Laporan | Merangkum setoran menurut periode dan mengekspornya ke CSV |

Pilihan nasabah dan jenis sampah dapat dicari dengan mengetik huruf awalnya, misalnya `il` untuk Ilham Firmansyah.

## 📸 Contoh Pemakaian

Contoh berikut dimulai dari database kosong: satu nasabah didaftarkan, lalu menyetor 6 kg kertas HVS.

### 1. Menambah Nasabah

Nama wajib diisi, sedangkan nomor HP dan alamat boleh kosong.

![Mengisi form tambah nasabah](screenshot/03-TambahNasabah.png)

### 2. Mencatat Setoran

Setoran 6 kg dengan harga Rp2.500 per kilogram menghasilkan nilai Rp15.000. Statusnya **Menunggu** karena belum didaur ulang.

![Setoran pertama tercatat di tabel](screenshot/04-Setoran.png)

### 3. Memproses Antrean Daur Ulang

Setoran tersebut masuk antrean. Langkah daur ulangnya menyesuaikan kategori sampah, dalam contoh ini kertas.

![Antrean daur ulang beserta langkahnya](screenshot/05-Antrean.png)

### 4. Menjadwalkan Penjemputan

Alamat terisi otomatis dari data nasabah dan masih dapat diubah.

![Jadwal penjemputan nasabah](screenshot/06-Penjemputan.png)

### 5. Melihat Data Nasabah

Jumlah setoran dan saldo nasabah diperbarui dari setoran yang sudah dicatat.

![Data nasabah beserta saldonya](screenshot/07-Nasabah.png)

### 6. Melihat Saldo

Setiap uang masuk dan keluar memiliki baris riwayat. Penarikan dilakukan melalui form di sebelah kiri.

![Saldo dan riwayat transaksi nasabah](screenshot/08-Saldo.png)

### 7. Mengatur Harga Sampah

Katalog berisi 18 jenis sampah yang dibuat oleh `schema.sql`.

![Katalog harga sampah](screenshot/09-HargaSampah.png)

### 8. Membuka Laporan

Laporan merangkum setoran pada periode yang dipilih. Tombol **Ekspor CSV** menyimpannya sebagai file yang dapat dibuka di Excel.

![Laporan setoran enam bulan terakhir](screenshot/10-Laporan.png)

### 9. Mengaktifkan Mode Gelap

Mode gelap diaktifkan dari bagian bawah menu. Beranda kini menampilkan setoran dan penjemputan yang sudah dicatat.

![Beranda dalam mode gelap](screenshot/11-ModeGelap.png)

## 📂 Struktur Folder

```text
pertemuan_14/
├── src/
│   └── main/
│       ├── java/
│       │   ├── app/
│       │   │   └── EcoCycleApp.java
│       │   │
│       │   ├── controller/
│       │   │   ├── AntreanController.java
│       │   │   ├── BerandaController.java
│       │   │   ├── HalamanController.java
│       │   │   ├── JenisSampahController.java
│       │   │   ├── KoneksiController.java
│       │   │   ├── LaporanController.java
│       │   │   ├── NasabahController.java
│       │   │   ├── PenjemputanController.java
│       │   │   ├── SaldoController.java
│       │   │   ├── SetoranController.java
│       │   │   └── UtamaController.java
│       │   │
│       │   ├── service/
│       │   │   ├── JenisSampahService.java
│       │   │   ├── LaporanService.java
│       │   │   ├── Layanan.java
│       │   │   ├── NasabahService.java
│       │   │   ├── PenjemputanService.java
│       │   │   ├── SaldoService.java
│       │   │   └── SetoranService.java
│       │   │
│       │   ├── repository/
│       │   │   ├── JenisSampahRepository.java
│       │   │   ├── LaporanRepository.java
│       │   │   ├── NasabahRepository.java
│       │   │   ├── PenjemputanRepository.java
│       │   │   ├── Repository.java
│       │   │   ├── SaldoRepository.java
│       │   │   └── SetoranRepository.java
│       │   │
│       │   ├── database/
│       │   │   ├── BerkasPengaturan.java
│       │   │   ├── Database.java
│       │   │   ├── OperasiDatabase.java
│       │   │   ├── PengaturanDatabase.java
│       │   │   └── README.md
│       │   │
│       │   ├── model/
│       │   │   ├── DapatDidaurUlang.java
│       │   │   ├── DataBeranda.java
│       │   │   ├── DataLaporan.java
│       │   │   ├── JenisSampah.java
│       │   │   ├── KategoriSampah.java
│       │   │   ├── Nasabah.java
│       │   │   ├── Penjemputan.java
│       │   │   ├── RincianSaldo.java
│       │   │   ├── RingkasanBulanan.java
│       │   │   ├── RingkasanKategori.java
│       │   │   ├── RingkasanNasabah.java
│       │   │   ├── SetoranBotolPET.java
│       │   │   ├── SetoranKertas.java
│       │   │   ├── SetoranPlastik.java
│       │   │   ├── SetoranSampah.java
│       │   │   ├── StatistikBeranda.java
│       │   │   ├── StatusPenjemputan.java
│       │   │   ├── StatusSetoran.java
│       │   │   └── TransaksiSaldo.java
│       │   │
│       │   ├── exception/
│       │   │   ├── DatabaseException.java
│       │   │   └── ValidasiException.java
│       │   │
│       │   └── util/
│       │       ├── FormatData.java
│       │       ├── GrafikKategori.java
│       │       ├── KolomTabel.java
│       │       ├── KotakPesan.java
│       │       ├── PilihanCombo.java
│       │       ├── Tema.java
│       │       └── TugasLatar.java
│       │
│       └── resources/
│           ├── css/
│           │   └── ecocycle.css
│           │
│           ├── database/
│           │   ├── data_contoh.sql
│           │   └── schema.sql
│           │
│           └── fxml/
│               ├── antrean.fxml
│               ├── beranda.fxml
│               ├── jenis_sampah.fxml
│               ├── koneksi.fxml
│               ├── laporan.fxml
│               ├── nasabah.fxml
│               ├── penjemputan.fxml
│               ├── saldo.fxml
│               ├── setoran.fxml
│               └── utama.fxml
│
├── screenshot/
│   ├── 00-BuatDB.png
│   ├── 01-Koneksi.png
│   ├── 02-Beranda.png
│   ├── 03-TambahNasabah.png
│   ├── 04-Setoran.png
│   ├── 05-Antrean.png
│   ├── 06-Penjemputan.png
│   ├── 07-Nasabah.png
│   ├── 08-Saldo.png
│   ├── 09-HargaSampah.png
│   ├── 10-Laporan.png
│   └── 11-ModeGelap.png
│
├── pom.xml
└── README.md
```

| Folder atau File | Isi |
|---|---|
| `src/main/java/app/` | Class utama yang membuka jendela |
| `src/main/java/controller/` | Mengatur setiap halaman |
| `src/main/java/service/` | Aturan bank sampah |
| `src/main/java/repository/` | Perintah SQL |
| `src/main/java/database/` | Koneksi dan transaksi PostgreSQL, beserta [README-nya](src/main/java/database/README.md) |
| `src/main/java/model/` | Data: nasabah, setoran, penjemputan, dan lainnya |
| `src/main/java/exception/` | Exception buatan sendiri |
| `src/main/java/util/` | Format angka, tabel, tema, dan pekerjaan latar |
| `src/main/resources/css/` | Warna dan gaya tampilan |
| `src/main/resources/database/` | Perintah SQL untuk membuat tabel dan mengisi data contoh |
| `src/main/resources/fxml/` | Susunan setiap halaman |
| `screenshot/` | Gambar untuk README |
| `pom.xml` | Library dan class utama |

## 🏛️ Cara Kerja Aplikasi

Setiap class memiliki satu tugas. Permintaan pengguna berjalan dari tampilan ke database melalui urutan berikut:

```mermaid
flowchart LR
    A["FXML dan CSS<br/>tampilan"] --> B["Controller<br/>membaca form"]
    B --> C["Service<br/>memeriksa aturan"]
    C --> D["Repository<br/>menjalankan SQL"]
    D --> E[("PostgreSQL")]
```

Contohnya ketika petugas menarik saldo:

1. `SaldoController` membaca jumlah dari form dan meminta konfirmasi.
2. `SaldoService` memeriksa apakah saldonya cukup.
3. `SaldoRepository` menyimpan penarikan dengan perintah `INSERT`.
4. Hasilnya dikembalikan ke controller, lalu tabel riwayat diperbarui.

Pemisahan ini membuat kode mudah dicari. Masalah pada SQL dicari di `repository`, sedangkan perubahan aturan cukup dilakukan di `service`.

### Koneksi ke PostgreSQL

Koneksi hanya dibuka oleh `Database.java`, lalu dipinjamkan ke repository. Bagian kode dan urutannya dijelaskan di [README package database](src/main/java/database/README.md).

### Transaksi Database

Semua perintah dijalankan melalui method `jalankan()` di [`Database.java`](src/main/java/database/Database.java):

```java
T hasil = operasi.jalankan(koneksi);
koneksi.commit();
return hasil;
```

Jika semua perintah berhasil, perubahan disimpan dengan `commit`. Jika ada satu yang gagal, semuanya dibatalkan dengan `rollback`.

### Parameter SQL

Nilai dari pengguna tidak digabung langsung ke teks SQL, tetapi dikirim melalui tanda tanya (`?`):

```java
String sql = "SELECT id FROM nasabah WHERE id = ? FOR UPDATE";

try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
    perintah.setInt(1, nasabahId);
    // ...
}
```

Cara ini mencegah **SQL injection**, yaitu perintah SQL yang disisipkan melalui isian form.

### Thread Terpisah

JavaFX memakai satu thread untuk menggambar tampilan. Jika thread itu dipakai menunggu database, jendela akan macet. Karena itu, [`TugasLatar.java`](src/main/java/util/TugasLatar.java) menjalankan pekerjaan database di thread lain memakai `Task`.

## 🗄️ Rancangan Database

```mermaid
erDiagram
    nasabah ||--o{ setoran : menyetor
    nasabah ||--o{ penarikan : menarik
    nasabah ||--o{ penjemputan : menjadwalkan
    jenis_sampah ||--o{ setoran : digolongkan

    nasabah {
        integer id PK
        varchar nama
        varchar no_hp
        varchar alamat
        date tanggal_daftar
    }
    jenis_sampah {
        integer id PK
        varchar kategori
        varchar nama
        numeric harga_per_kg
        boolean aktif
    }
    setoran {
        integer id PK
        integer nasabah_id FK
        integer jenis_sampah_id FK
        numeric berat
        numeric harga_per_kg
        numeric nilai
        varchar status
        timestamp tanggal
        timestamp tanggal_proses
    }
    penarikan {
        integer id PK
        integer nasabah_id FK
        numeric jumlah
        varchar keterangan
        timestamp tanggal
    }
    penjemputan {
        integer id PK
        integer nasabah_id FK
        date tanggal_jemput
        time jam
        varchar alamat
        varchar catatan
        varchar status
    }
```

Hal yang perlu diperhatikan dari rancangan ini:

- **Harga disalin ke tabel `setoran`.** Nilai setoran lama tidak berubah ketika harga di katalog diganti.
- **Kolom `nilai` dihitung oleh PostgreSQL** dari berat dan harga, sehingga tidak mungkin berbeda dengan keduanya.
- **Saldo tidak disimpan sebagai kolom.** View `v_saldo_nasabah` menghitungnya dari total setoran dikurangi total penarikan.
- **View `v_riwayat_saldo`** menggabungkan setoran dan penarikan, lalu menghitung saldo setelah setiap transaksi.

### Melihat Data di pgAdmin

Buka **Databases**, **ecocycle**, **Schemas**, **public**, lalu **Tables**. Klik kanan sebuah tabel, pilih **View/Edit Data**, lalu **All Rows**.

Untuk menjalankan query, klik database `ecocycle`, lalu buka **Tools** dan **Query Tool**. Contohnya:

```sql
-- Saldo setiap nasabah, dari yang terbesar
SELECT n.nama, v.total_setoran, v.total_penarikan, v.saldo
FROM v_saldo_nasabah v
JOIN nasabah n ON n.id = v.nasabah_id
ORDER BY v.saldo DESC;
```

```sql
-- Lima setoran terbaru
SELECT n.nama, j.nama AS jenis, s.berat, s.nilai, s.status
FROM setoran s
JOIN nasabah n ON n.id = s.nasabah_id
JOIN jenis_sampah j ON j.id = s.jenis_sampah_id
ORDER BY s.tanggal DESC
LIMIT 5;
```

Sebaiknya ubah data melalui aplikasi, karena sebagian aturan hanya diperiksa di package `service`.

## 🧩 Penerapan Materi PBO

| Materi | Penerapan di EcoCycle 14 |
|---|---|
| Encapsulation | Atribut `private` di `Nasabah`, `JenisSampah`, dan `SetoranSampah`, dengan validasi di dalam class-nya |
| Inheritance | `SetoranKertas` dan `SetoranPlastik` mewarisi `SetoranSampah`, sedangkan semua halaman mewarisi `HalamanController` |
| Multilevel inheritance | `SetoranBotolPET` mewarisi `SetoranPlastik` yang mewarisi `SetoranSampah` |
| Abstract class | `SetoranSampah` dan `HalamanController` tidak dapat dibuat objeknya secara langsung |
| Interface | `DapatDidaurUlang` untuk langkah daur ulang dan `Repository<T>` untuk operasi tabel |
| Polymorphism | `prosesDaurUlang()` dan `getRincian()` memberi hasil berbeda sesuai class objeknya |
| Overloading | `muat()` di `HalamanController` dan `duaBaris()` di `KolomTabel` |
| Exception handling | `ValidasiException` untuk kesalahan isian dan `DatabaseException` untuk masalah PostgreSQL |
| Collections | `List` untuk isi tabel, `Queue` untuk antrean, serta `HashMap` dan `EnumMap` untuk halaman dan ringkasan kategori |
| GUI | FXML untuk susunan, CSS untuk gaya, dan controller untuk perilaku |

Hubungan class setoran:

```mermaid
classDiagram
    DapatDidaurUlang <|.. SetoranSampah
    SetoranSampah <|-- SetoranKertas
    SetoranSampah <|-- SetoranPlastik
    SetoranPlastik <|-- SetoranBotolPET
    SetoranSampah --> Nasabah
    SetoranSampah --> JenisSampah

    class DapatDidaurUlang {
        <<interface>>
        prosesDaurUlang() List~String~
    }
    class SetoranSampah {
        <<abstract>>
        -BigDecimal berat
        -BigDecimal hargaPerKg
        +buat()$ SetoranSampah
        +hitungNilaiSetoran() BigDecimal
        +getRincian()* String
    }
```

Objek setoran dibuat melalui method `SetoranSampah.buat()`. Method ini memilih subclass yang sesuai dengan kategori sampahnya:

```java
return switch (jenis.getKategori()) {
    case KERTAS -> new SetoranKertas(id, nasabah, jenis, berat, hargaPerKg);
    case PLASTIK -> new SetoranPlastik(id, nasabah, jenis, berat, hargaPerKg);
    case BOTOL_PET -> new SetoranBotolPET(id, nasabah, jenis, berat, hargaPerKg);
};
```

Berat dan uang memakai `BigDecimal`, bukan `double`, karena `double` tidak dapat menyimpan semua angka desimal dengan tepat.

## 📏 Aturan yang Diterapkan

1. Nama nasabah tidak boleh kembar. Huruf besar dan kecil dianggap sama.
2. Berat setoran harus lebih dari 0 dan maksimal 10.000 kg.
3. Setoran yang sudah selesai diproses tidak dapat diubah atau dihapus.
4. Penarikan tidak boleh melebihi saldo.
5. Setoran tidak dapat diubah atau dihapus jika membuat saldo nasabah menjadi minus.
6. Penarikan yang sudah dicatat tidak dapat diubah atau dihapus.
7. Nasabah dan jenis sampah yang sudah dipakai tidak dapat dihapus. Jenis sampah dapat dinonaktifkan.
8. Tanggal penjemputan tidak boleh sudah lewat.

Saldo bertambah sejak setoran dicatat, tanpa menunggu proses daur ulang.

## 🧪 Skenario Pengujian

Skenario berikut memakai data contoh yang baru diisi:

| No. | Skenario | Hasil yang Diharapkan |
|---|---|---|
| 1 | Menghubungkan dengan password yang salah | Muncul pesan bahwa nama pengguna atau password salah. |
| 2 | Menghubungkan ke nama database yang belum ada | Tombol **Buat database** muncul. |
| 3 | Mengisi berat `12,75` untuk Botol PET jenis Bening | Timbangan menampilkan nilai Rp63.750. |
| 4 | Mengisi berat dengan huruf | Setoran ditolak dan muncul petunjuk pengisian. |
| 5 | Menambah nasabah bernama `ilham firmansyah` | Ditolak karena nama tersebut sudah terdaftar. |
| 6 | Menghapus Ilham Firmansyah | Ditolak karena masih memiliki setoran. |
| 7 | Membuka antrean daur ulang | Ilham Firmansyah berada di giliran pertama. |
| 8 | Menandai setoran pertama selesai | Maya Sari menjadi giliran berikutnya. |
| 9 | Menarik saldo melebihi jumlahnya | Ditolak dan saldo saat ini ditampilkan. |
| 10 | Mengubah harga di katalog | Nilai setoran lama tidak berubah. |
| 11 | Mengekspor laporan ke CSV | File dapat dibuka di Excel dengan pengaturan wilayah Indonesia. |
| 12 | Menutup lalu membuka kembali aplikasi | Seluruh data masih ada. |

## 🩺 Mengatasi Masalah

| Masalah | Penyebab dan solusi |
|---|---|
| `PostgreSQL tidak dapat dihubungi` | Service belum berjalan. Tekan Windows + R, buka `services.msc`, cari `postgresql-x64-17`, lalu pilih **Start**. Periksa juga host dan port. |
| `Nama pengguna atau password PostgreSQL salah` | Pakai password yang sama dengan yang digunakan di pgAdmin. |
| `Database "ecocycle" belum ada` | Klik **Buat database** atau buat melalui pgAdmin. |
| `mvn` tidak dikenali | Maven belum terpasang atau belum masuk ke `PATH`. Ikuti panduan instalasinya. |
| `there is no POM in this directory` | Terminal belum berada di folder `src/project_ecocycle/pertemuan_14`. |
| `JavaFX runtime components are missing` | Aplikasi dijalankan dengan tombol Run. Gunakan `mvn javafx:run`. |
| Muncul baris `WARNING` di terminal | Peringatan dari JavaFX pada JDK 25. Aplikasi tetap berjalan normal. |
| Ingin mengulang dari awal | Tutup aplikasi, lalu hapus database `ecocycle` di pgAdmin. Semua data di dalamnya ikut terhapus. |

## 📝 Catatan Implementasi

1. Harga sampah di katalog dan seluruh data contoh hanya untuk latihan.
2. Aplikasi belum memiliki login, sehingga semua pengguna memiliki akses yang sama.
3. Setiap pekerjaan membuka koneksi baru, lalu menutupnya kembali. Cara ini sederhana dan cukup untuk beberapa pengguna. Aplikasi yang lebih besar biasanya memakai *connection pool*.
4. `schema.sql` aman dijalankan berulang kali karena tabel yang sudah ada tidak dibuat ulang.

## 📚 Kesimpulan

EcoCycle pada Pertemuan 14 menggabungkan materi OOP dari pertemuan sebelumnya dengan JavaFX dan PostgreSQL. Class `SetoranSampah` beserta turunannya tetap menjadi inti aplikasi, sedangkan tampilan dan penyimpanannya diganti.

Pemisahan antara controller, service, dan repository membuat setiap bagian dapat dipahami dan diubah tanpa membongkar bagian lainnya.

---

**Project:** EcoCycle  
**Materi:** Pertemuan 14 — JavaFX dan PostgreSQL  
**Bahasa:** Java  
**Repository:** Belajar Java
