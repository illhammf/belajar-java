# EcoCycle — Pertemuan 13: Aplikasi Desktop Java Swing

## 📌 Deskripsi

Pada Pertemuan 13, EcoCycle berubah dari program terminal menjadi **aplikasi desktop** yang dibuat dengan **Java Swing**. Petugas bank sampah tidak lagi mengetik nomor menu, tetapi mengisi form, menekan tombol, dan melihat data di dalam tabel.

Swing sudah tersedia di dalam JDK. Aplikasi ini tidak memerlukan Maven, library tambahan, maupun database.

Perubahan dari versi Pertemuan 12:

| Bagian | Pertemuan 12 | Pertemuan 13 |
|---|---|---|
| Tampilan | Menu teks di terminal | Jendela Swing dengan 8 halaman |
| Cara mengisi data | Diketik satu per satu melalui `Scanner` | Form dengan pilihan, tombol, dan pesan kesalahan |
| Katalog sampah | Ditulis di dalam kode | Dapat ditambah dan diubah dari aplikasi |
| Saldo nasabah | Belum ada | Ada, lengkap dengan penarikan dan riwayat |
| Penjemputan dan laporan | Belum ada | Ada, termasuk grafik dan ekspor CSV |
| Penyimpanan | Collection di memori | Tetap Collection di memori |
| Susunan kode | Semua class dalam satu folder | Dipisah menjadi 4 package sesuai tugasnya |

Jika dibandingkan dengan versi Pertemuan 14, tampilannya hampir sama. Alasannya dijelaskan di bagian [Mengapa Tampilannya Mirip dengan Versi JavaFX?](#-mengapa-tampilannya-mirip-dengan-versi-javafx)

> Data masih hilang ketika aplikasi ditutup. Penyimpanan permanen dengan PostgreSQL dibahas pada [EcoCycle Pertemuan 14](../pertemuan_14/README.md).

## 🎯 Tujuan Pembelajaran

Setelah mempelajari project ini, diharapkan mahasiswa mampu:

1. Membangun aplikasi desktop dengan `JFrame` dan komponen Swing.
2. Memilih Layout Manager yang sesuai untuk setiap bagian tampilan.
3. Menangani klik tombol, mouse, dan keyboard melalui listener.
4. Menampilkan kumpulan objek di `JTable`.
5. Memisahkan tampilan dari data dan aturan program.
6. Menampilkan exception sebagai pesan yang dipahami pengguna.
7. Menerapkan OOP dan Collections di dalam aplikasi yang lebih besar.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Java JDK 25 | Bahasa pemrograman |
| Java Swing | Komponen tampilan: jendela, tombol, form, tabel, dan dialog |
| Java AWT | Layout Manager, event, warna, huruf, dan gambar |
| Java Collections Framework | Penyimpanan data selama aplikasi terbuka |
| Visual Studio Code | Menulis dan menjalankan kode |

Materi dasarnya tersedia di [README Pertemuan 13](../../pertemuan_13/README.md).

## ▶️ Cara Menjalankan

Semua perintah dijalankan dari direktori utama repository.

1. Kompilasi:

   ```powershell
   javac -d out -sourcepath src src/project_ecocycle/pertemuan_13/EcoCycle.java
   ```

2. Jalankan:

   ```powershell
   java -cp out project_ecocycle.pertemuan_13.EcoCycle
   ```

Perintahnya sedikit berbeda dengan pertemuan sebelumnya karena class-nya tersebar di beberapa package. Dengan `-sourcepath src`, `javac` mencari dan mengompilasi sendiri semua class yang dipakai oleh `EcoCycle.java`.

Di Visual Studio Code, aplikasi juga dapat dijalankan dengan membuka [`EcoCycle.java`](EcoCycle.java), lalu menekan tombol **Run**.

Ketika pertama kali dibuka, belum ada nasabah yang terdaftar. Ada dua cara untuk memulai:

- Klik **Isi data contoh** di Beranda untuk mencoba aplikasi dengan 6 nasabah dan 21 setoran. Tombol ini hanya muncul selama belum ada nasabah.
- Buka **Data nasabah**, lalu tambahkan nasabah sendiri.

![Beranda sebelum ada nasabah](screenshot/01-BerandaKosong.png)

## 🖥️ Halaman Aplikasi

| Halaman | Kegunaan |
|---|---|
| Beranda | Ringkasan bulan ini, grafik enam bulan, setoran terbaru, dan jadwal terdekat |
| Setoran | Mencatat, mencari, mengubah, dan menghapus setoran. Nilainya langsung dihitung ketika berat diketik |
| Antrean daur ulang | Memproses setoran menurut urutan masuk beserta langkah daur ulangnya |
| Penjemputan | Menjadwalkan, mengubah, menyelesaikan, dan membatalkan penjemputan |
| Data nasabah | Mengelola nama, nomor HP, dan alamat nasabah |
| Saldo | Menampilkan riwayat saldo dan mencatat penarikan |
| Harga sampah | Mengelola jenis sampah dan harga per kilogram |
| Laporan | Merangkum setoran menurut periode dan mengekspornya ke CSV |

Klik judul kolom tabel untuk mengurutkan datanya. **Mode gelap** dapat diaktifkan dari bagian bawah menu.

### Pintasan Keyboard dan Mouse

| Tombol | Kegunaan |
|---|---|
| Ctrl + 1 sampai Ctrl + 8 | Membuka halaman sesuai urutan menu |
| F1 | Menampilkan daftar pintasan |
| F2 | Membuka halaman Setoran |
| Enter di dalam form | Menekan tombol utama form, misalnya **Simpan setoran** |
| Enter atau klik dua kali pada baris tabel | Membuka rincian setoran, membuka saldo nasabah, atau mulai mengubah jadwal dan harga |
| Delete pada baris tabel | Menghapus setoran, nasabah, atau jenis sampah yang dipilih |

## 📸 Contoh Pemakaian

Gambar berikut diambil setelah **Isi data contoh** ditekan. Tanggalnya dihitung dari hari aplikasi dijalankan, sehingga tanggal di komputer lain akan berbeda.

### 1. Beranda

Panel hijau tua merangkum bulan ini. Di bawahnya ada pengingat penjemputan, grafik nilai setoran, dan perbandingan berat setiap kategori.

![Beranda setelah data contoh diisi](screenshot/02-Beranda.png)

### 2. Setoran

Form berada di sebelah kiri dan daftar setoran di sebelah kanan. Setoran yang belum didaur ulang berstatus **Menunggu**.

![Form dan daftar setoran](screenshot/03-Setoran.png)

### 3. Pesan Kesalahan

Nama Ilham Firmansyah sudah terdaftar, sehingga penambahannya ditolak. Pesannya muncul di dalam form, dan isian sebelumnya tidak hilang.

![Pesan kesalahan ketika nama nasabah sudah terdaftar](screenshot/04-PesanKesalahan.png)

### 4. Antrean Daur Ulang

Setoran yang masuk lebih dulu diproses lebih dulu. Langkah daur ulangnya menyesuaikan kategori sampah, dalam contoh ini kertas.

![Antrean daur ulang beserta langkahnya](screenshot/05-Antrean.png)

### 5. Penjemputan

Alamat terisi otomatis setelah nasabah dipilih dan masih dapat diubah.

![Jadwal penjemputan](screenshot/06-Penjemputan.png)

### 6. Data Nasabah

Jumlah setoran dan saldo dihitung dari catatan setiap nasabah.

![Data nasabah beserta saldonya](screenshot/07-Nasabah.png)

### 7. Saldo

Kolom **Masuk** berasal dari setoran, sedangkan kolom **Keluar** berasal dari penarikan.

![Saldo dan riwayat transaksi nasabah](screenshot/08-Saldo.png)

### 8. Harga Sampah

Katalog berisi 18 jenis sampah ketika aplikasi baru dibuka.

![Katalog harga sampah](screenshot/09-HargaSampah.png)

### 9. Laporan

Laporan merangkum setoran pada periode yang dipilih. Tombol **Ekspor CSV** menyimpannya sebagai file yang dapat dibuka di Excel.

![Laporan setoran enam bulan terakhir](screenshot/10-Laporan.png)

### 10. Menutup Aplikasi

Aplikasi meminta konfirmasi karena datanya akan hilang. Dialog ini dibuat dengan `JOptionPane`.

![Konfirmasi sebelum aplikasi ditutup](screenshot/11-KonfirmasiTutup.png)

### 11. Mode Gelap

Warna seluruh halaman berubah, sedangkan datanya tetap sama.

![Beranda dalam mode gelap](screenshot/12-ModeGelap.png)

## 🎨 Mengapa Tampilannya Mirip dengan Versi JavaFX?

Kemiripan dengan [EcoCycle Pertemuan 14](../pertemuan_14/README.md) memang disengaja. Warna, menu, dan susunan halamannya dibuat hampir sama agar perbedaan cara membuatnya mudah dibandingkan.

| Java Swing (Pertemuan 13) | JavaFX (Pertemuan 14) |
|---|---|
| ![Halaman Harga sampah versi Swing](screenshot/09-HargaSampah.png) | ![Halaman Harga sampah versi JavaFX](../pertemuan_14/screenshot/09-HargaSampah.png) |

Cara termudah membedakannya adalah melihat bagian bawah jendela. Versi Swing menampilkan tulisan **Data hanya tersimpan selama aplikasi terbuka**. Versi JavaFX menampilkan nama database dan tombol **Ganti koneksi**.

Tampilannya mirip, tetapi kode di baliknya berbeda:

| Bagian | Java Swing | JavaFX |
|---|---|---|
| Warna dan huruf | Ditulis di [`Gaya.java`](gaya/Gaya.java) | Ditulis di [`ecocycle.css`](../pertemuan_14/src/main/resources/css/ecocycle.css) |
| Bentuk tombol | Digambar sendiri oleh [`TombolUI.java`](gaya/TombolUI.java) | Diatur dengan beberapa baris CSS |
| Susunan halaman | Layout Manager di dalam kode Java | File FXML yang terpisah dari kode Java |
| Tabel | `JTable` | `TableView` |
| Grafik per bulan | Digambar sendiri dengan `Graphics2D` | Komponen `BarChart` |
| Pilihan tanggal | `JSpinner` | `DatePicker` |
| Penyimpanan | Collection di memori | PostgreSQL |

Contohnya adalah tombol bersudut bulat. Di Swing, bentuknya digambar dengan kode Java:

```java
RoundRectangle2D bentuk = new RoundRectangle2D.Double(
    0.5, 0.5, tombol.getWidth() - 1, tombol.getHeight() - 1, BULAT, BULAT
);
kuas.setColor(warna);
kuas.fill(bentuk);
```

Di JavaFX, hasil yang serupa cukup ditulis di CSS:

```css
.button {
    -fx-background-color: -permukaan;
    -fx-background-radius: 6;
    -fx-border-color: -garis;
    -fx-border-radius: 6;
    -fx-text-fill: -teks;
    -fx-padding: 8 16;
    -fx-cursor: hand;
}
```

Tampilan bawaan Swing sebenarnya lebih sederhana, seperti pada [contoh materi Pertemuan 13](../../pertemuan_13/README.md). Package `gaya` dibuat khusus untuk mengubahnya. Jadi, Swing dan JavaFX sama-sama dapat menghasilkan tampilan yang rapi, tetapi JavaFX menyediakan lebih banyak bantuan untuk mengatur gayanya.

## 📂 Struktur Folder

```text
pertemuan_13/
├── model/
│   ├── DapatDidaurUlang.java
│   ├── JenisSampah.java
│   ├── KategoriSampah.java
│   ├── Nasabah.java
│   ├── Penarikan.java
│   ├── Penjemputan.java
│   ├── Ringkasan.java
│   ├── SetoranBotolPET.java
│   ├── SetoranKertas.java
│   ├── SetoranPlastik.java
│   ├── SetoranSampah.java
│   ├── StatusPenjemputan.java
│   └── TransaksiSaldo.java
│
├── data/
│   ├── BankSampah.java
│   ├── DataContoh.java
│   ├── EksporCsv.java
│   ├── FormatData.java
│   └── KatalogAwal.java
│
├── tampilan/
│   ├── BarisDaftar.java
│   ├── GrafikBatang.java
│   ├── GrafikKategori.java
│   ├── Halaman.java
│   ├── HalamanAntrean.java
│   ├── HalamanBeranda.java
│   ├── HalamanHarga.java
│   ├── HalamanLaporan.java
│   ├── HalamanNasabah.java
│   ├── HalamanPenjemputan.java
│   ├── HalamanSaldo.java
│   ├── HalamanSetoran.java
│   ├── HanyaAngka.java
│   ├── JendelaUtama.java
│   ├── Kolom.java
│   ├── KolomWaktu.java
│   ├── PanelDaftar.java
│   ├── PanelForm.java
│   ├── PanelLentur.java
│   ├── PengamatTeks.java
│   ├── SelTabel.java
│   ├── Susun.java
│   ├── Tabel.java
│   ├── TeksPanjang.java
│   └── TombolMenu.java
│
├── gaya/
│   ├── AreaUI.java
│   ├── GarisBulat.java
│   ├── Gaya.java
│   ├── GulirUI.java
│   ├── IkonDialog.java
│   ├── IkonKategori.java
│   ├── IkonMenu.java
│   ├── IkonNomor.java
│   ├── IkonPilihan.java
│   ├── IkonUrut.java
│   ├── KolomUI.java
│   ├── Lencana.java
│   ├── PanelBulat.java
│   ├── PanelGulir.java
│   ├── PilihanUI.java
│   ├── PutarUI.java
│   ├── TombolPanah.java
│   └── TombolUI.java
│
├── screenshot/
│   ├── 01-BerandaKosong.png
│   ├── 02-Beranda.png
│   ├── 03-Setoran.png
│   ├── 04-PesanKesalahan.png
│   ├── 05-Antrean.png
│   ├── 06-Penjemputan.png
│   ├── 07-Nasabah.png
│   ├── 08-Saldo.png
│   ├── 09-HargaSampah.png
│   ├── 10-Laporan.png
│   ├── 11-KonfirmasiTutup.png
│   └── 12-ModeGelap.png
│
├── EcoCycle.java
└── README.md
```

| Folder atau File | Isi |
|---|---|
| `model/` | Data: nasabah, setoran, penjemputan, dan lainnya |
| `data/` | Penyimpanan, aturan bank sampah, format angka, dan CSV |
| `tampilan/` | Jendela, halaman, form, tabel, dan grafik |
| `gaya/` | Warna, huruf, ikon, dan bentuk komponen |
| `screenshot/` | Gambar untuk README |
| `EcoCycle.java` | Class utama yang membuka jendela |

### Urutan Membaca Kode

Project ini berisi banyak file, tetapi tidak perlu dibaca sekaligus. Mulailah dari urutan berikut:

1. [`EcoCycle.java`](EcoCycle.java) — titik awal program.
2. [`model/SetoranSampah.java`](model/SetoranSampah.java) — class inti yang dikembangkan sejak Pertemuan 5.
3. [`data/BankSampah.java`](data/BankSampah.java) — seluruh data dan aturannya, tanpa kode tampilan.
4. [`tampilan/JendelaUtama.java`](tampilan/JendelaUtama.java) — jendela, menu, dan perpindahan halaman.
5. [`tampilan/HalamanNasabah.java`](tampilan/HalamanNasabah.java) — contoh halaman dengan form dan tabel.
6. [`tampilan/HalamanSetoran.java`](tampilan/HalamanSetoran.java) — halaman dengan listener paling lengkap.

Package `gaya` hanya mengatur penampilan, seperti CSS pada halaman web. Package ini boleh dipelajari paling akhir.

## 🏛️ Cara Kerja Aplikasi

Tampilan tidak menyimpan atau mengubah data sendiri. Semua permintaan dikirim ke `BankSampah`:

```mermaid
flowchart LR
    A["Pengguna<br/>menekan tombol"] --> B["Halaman<br/>membaca form"]
    B --> C["BankSampah<br/>memeriksa aturan"]
    C --> D["Collections<br/>menyimpan data"]
    C -- "hasil atau exception" --> B
```

Contohnya ketika petugas menyimpan setoran:

1. Tombol **Simpan setoran** menjalankan `ActionListener` di `HalamanSetoran`.
2. Halaman membaca isi form, lalu memanggil `tambahSetoran()` di `BankSampah`.
3. Berat dan harganya diperiksa ketika objek setoran dibuat.
4. Jika data valid, setoran disimpan dan tabel diperbarui. Jika tidak, pesan kesalahan muncul di dalam form.

Pemisahan ini membuat tampilan dapat diganti tanpa mengubah aturan. Pada Pertemuan 14, tampilannya diganti dengan JavaFX dan penyimpanannya diganti dengan PostgreSQL.

## 🪟 Penerapan Materi Java Swing

| Materi | Penerapan di EcoCycle 13 | Lihat di |
|---|---|---|
| `JFrame` | Jendela utama aplikasi | `JendelaUtama` |
| `JOptionPane` | Konfirmasi, pesan kesalahan, dan bantuan | `JendelaUtama` |
| `JTextField`, `JTextArea` | Nama, berat, harga, pencarian, dan alamat | Halaman yang memiliki form |
| `JComboBox` | Pilihan nasabah, jenis sampah, dan penyaring tabel | `HalamanSetoran` |
| `JRadioButton`, `ButtonGroup` | Pilihan kategori sampah | `HalamanSetoran` |
| `JCheckBox` | Mode gelap dan status jenis sampah | `JendelaUtama`, `HalamanHarga` |
| `JSpinner` | Tanggal dan jam | `KolomWaktu` |
| `JTable` | Semua tabel, termasuk pengurutan dan penyaringan | `Tabel` |
| `ActionListener` | Aksi tombol dan pilihan | Semua halaman |
| `MouseListener`, `MouseMotionListener` | Klik dua kali pada tabel dan menunjuk batang grafik | `Tabel`, `GrafikBatang` |
| `KeyListener` | Menolak huruf di kolom angka, tombol Enter dan Delete di tabel | `HanyaAngka`, `Tabel` |
| `WindowListener` | Konfirmasi sebelum aplikasi ditutup | `JendelaUtama` |

### Layout Manager

| Layout | Cara kerja | Dipakai untuk |
|---|---|---|
| `BorderLayout` | Membagi ruang menjadi atas, bawah, kiri, kanan, dan tengah | Jendela utama dan kerangka setiap halaman |
| `GridBagLayout` | Menyusun komponen dalam baris dan kolom yang ukurannya bebas | Isi form, dari atas ke bawah |
| `GridLayout` | Membuat kotak yang semuanya sama besar | Kolom berat dan harga yang berdampingan |
| `FlowLayout` | Menyusun komponen dari kiri ke kanan | Barisan tombol |
| `BoxLayout` | Menyusun komponen dalam satu arah | Dua baris teks di dalam sel tabel |
| `CardLayout` | Menumpuk beberapa panel dan menampilkan salah satunya | Perpindahan halaman |

Susunan yang sering dipakai dikumpulkan di [`Susun.java`](tampilan/Susun.java), sehingga pengaturannya tidak perlu ditulis ulang di setiap halaman.

### Membuka Jendela

Swing memakai satu thread khusus bernama **Event Dispatch Thread** untuk menggambar tampilan dan menjalankan listener. Karena itu, jendela dibuat di dalam `invokeLater()`:

```java
SwingUtilities.invokeLater(() -> {
    Gaya.pasang(false);  // false berarti mode terang
    Gaya.pantauFokus();

    new JendelaUtama(new BankSampah()).setVisible(true);
});
```

### Berpindah Halaman

Delapan halaman ditumpuk di dalam satu `CardLayout`. Ketika menu ditekan, hanya halaman yang dipilih yang ditampilkan, lalu datanya dimuat ulang:

```java
daftarMenu.get(kunci).setSelected(true);
susunanHalaman.show(tempatHalaman, kunci.name());
getRootPane().setDefaultButton(halaman.getTombolBawaan());
halaman.muatData();
```

`setDefaultButton()` menentukan tombol yang ikut tertekan ketika pengguna menekan Enter di dalam form.

### Menangani Keyboard

[`HanyaAngka.java`](tampilan/HanyaAngka.java) mencegah huruf masuk ke kolom berat dan harga. Method `consume()` membatalkan tombol yang baru saja ditekan:

```java
char huruf = event.getKeyChar();

if (!Character.isISOControl(huruf) && "0123456789.,".indexOf(huruf) < 0) {
    event.consume();
}
```

Pintasan seperti Ctrl + 2 memakai **Key Bindings**, bukan `KeyListener`. `KeyListener` hanya berjalan pada komponen yang sedang dipakai, sedangkan Key Bindings dapat berlaku untuk seluruh jendela.

### Menangani Mouse

Klik dua kali pada tabel dikenali dari jumlah kliknya. `rowAtPoint()` memastikan yang diklik adalah sebuah baris, bukan area kosong:

```java
public void mouseClicked(MouseEvent event) {
    if (event.getClickCount() == 2 && rowAtPoint(event.getPoint()) >= 0) {
        aksi.run();
    }
}
```

### Menampilkan Pesan Kesalahan

Aturan yang dilanggar dilaporkan dengan `IllegalArgumentException`, seperti pada Pertemuan 11 dan 12. Exception tersebut ditangkap di satu tempat, yaitu method `coba()` di [`Halaman.java`](tampilan/Halaman.java):

```java
try {
    perintah.run();
    return true;

} catch (IllegalArgumentException e) {
    if (form != null) {
        form.aturPesan(e.getMessage());
    } else {
        jendela.tampilkanKesalahan(e.getMessage());
    }

    return false;
}
```

Kesalahan pengisian tampil langsung di dalam form, sedangkan kesalahan lainnya tampil di dialog.

### Menggambar Grafik

Swing tidak memiliki komponen grafik. [`GrafikBatang.java`](tampilan/GrafikBatang.java) menggambarnya sendiri dengan meng-override `paintComponent()` dan memakai `Graphics2D`.

## 🧩 Penerapan Materi Sebelumnya

### OOP

| Materi | Penerapan di EcoCycle 13 |
|---|---|
| Encapsulation | Atribut `private` di package `model`, dengan validasi di dalam class-nya |
| Inheritance | `SetoranKertas` dan `SetoranPlastik` mewarisi `SetoranSampah`, sedangkan semua halaman mewarisi `Halaman` |
| Multilevel inheritance | `SetoranBotolPET` mewarisi `SetoranPlastik` yang mewarisi `SetoranSampah` |
| Abstract class | `SetoranSampah` dan `Halaman` tidak dapat dibuat objeknya secara langsung |
| Interface | `DapatDidaurUlang` untuk langkah daur ulang |
| Polymorphism | `prosesDaurUlang()` memberi langkah berbeda, dan `muatData()` mengisi setiap halaman dengan caranya sendiri |
| Exception handling | `IllegalArgumentException` untuk aturan yang dilanggar dan `IOException` untuk kegagalan menulis file |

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
        -double berat
        -long hargaPerKg
        +buat()$ SetoranSampah
        +hitungNilaiSetoran() long
        +getRincian()* String
    }
```

### Collections Framework

Collection dari Pertemuan 12 tetap dipakai di [`BankSampah.java`](data/BankSampah.java):

| Collection | Kegunaan |
|---|---|
| `ArrayList` | Daftar setoran, katalog, penarikan, dan penjemputan |
| `HashSet` | Nasabah unik berdasarkan nama |
| `Queue` | Antrean daur ulang dengan urutan FIFO |
| `Deque` | Riwayat setoran dari yang terbaru |
| `HashMap` | Ringkasan setoran setiap nasabah |
| `LinkedHashMap` | Nilai setoran setiap bulan, urutan bulannya tetap |
| `EnumMap` | Ringkasan setiap kategori, urutannya mengikuti `enum` |

Setiap setoran baru dimasukkan ke tiga collection sekaligus:

```java
daftarSetoran.add(setoran);
antreanDaurUlang.offer(setoran);
riwayatSetoran.addFirst(setoran);
```

Ketiganya menunjuk ke objek yang sama. Ketika berat setoran diubah, hasilnya langsung terlihat di semua halaman.

## 📏 Aturan yang Diterapkan

1. Nama nasabah tidak boleh kembar. Huruf besar dan kecil dianggap sama.
2. Berat setoran harus lebih dari 0 dan maksimal 10.000 kg.
3. Kategori setoran tidak dapat diganti setelah disimpan, sedangkan jenis, berat, dan harganya dapat diubah.
4. Setoran yang sudah selesai diproses tidak dapat diubah atau dihapus.
5. Penarikan tidak boleh melebihi saldo.
6. Setoran tidak dapat diubah atau dihapus jika membuat saldo nasabah menjadi minus.
7. Nasabah dan jenis sampah yang sudah dipakai tidak dapat dihapus. Jenis sampah dapat dinonaktifkan.
8. Tanggal penjemputan tidak boleh sudah lewat.

Saldo bertambah sejak setoran dicatat, tanpa menunggu proses daur ulang.

## 🧪 Skenario Pengujian

Skenario berikut dikerjakan berurutan setelah menekan **Isi data contoh**:

| No. | Skenario | Hasil yang Diharapkan |
|---|---|---|
| 1 | Memilih Botol PET jenis Bening, lalu mengisi berat `12,75` | Timbangan menampilkan nilai Rp63.750. |
| 2 | Mengetik huruf di kolom berat | Hurufnya tidak masuk ke kolom. |
| 3 | Menyimpan setoran dengan berat kosong | Setoran ditolak dan petunjuk pengisian muncul di form. |
| 4 | Menambah nasabah bernama `ilham firmansyah` | Ditolak karena nama tersebut sudah terdaftar. |
| 5 | Menghapus Ilham Firmansyah | Ditolak karena masih memiliki setoran. |
| 6 | Menarik saldo Ilham Firmansyah sebesar `1000000` | Ditolak dan saldo Rp119.800 ditampilkan. |
| 7 | Membuka antrean daur ulang | Ilham Firmansyah berada di giliran pertama. |
| 8 | Menandai setoran pertama selesai | Maya Sari menjadi giliran berikutnya. |
| 9 | Memilih setoran berstatus Selesai di halaman Setoran | Tombol **Ubah** dan **Hapus** tidak aktif. |
| 10 | Mengubah harga di katalog | Nilai setoran lama tidak berubah. |
| 11 | Mengaktifkan mode gelap | Warna berubah dan semua data tetap ada. |
| 12 | Mengekspor laporan ke CSV | File dapat dibuka di Excel dengan pengaturan wilayah Indonesia. |
| 13 | Menutup aplikasi | Muncul konfirmasi bahwa data akan hilang. |
| 14 | Membuka kembali aplikasi | Data kosong karena belum memakai database. |

## 🩺 Mengatasi Masalah

| Masalah | Penyebab dan solusi |
|---|---|
| `package project_ecocycle.pertemuan_13... does not exist` | Bagian `-sourcepath src` belum ditulis, atau terminal tidak berada di direktori utama repository. |
| `Could not find or load main class` | Kode belum dikompilasi, atau perintah `java` dijalankan dari folder lain. |
| `UnsupportedClassVersionError` | Versi `java` lebih lama daripada `javac`. Samakan keduanya dengan memeriksa `java -version` dan `javac -version`. |
| Perubahan kode tidak terlihat | Kompilasi ulang, lalu jalankan kembali aplikasinya. |
| File CSV tidak dapat ditulis | File dengan nama yang sama sedang dibuka di Excel. Tutup dulu, lalu ekspor lagi. |
| Data hilang setelah aplikasi ditutup | Memang demikian pada versi ini. Gunakan **Ekspor CSV** untuk menyimpan catatan setoran. |

## 📝 Catatan Implementasi

1. Harga sampah di katalog dan seluruh data contoh hanya untuk latihan.
2. File CSV hanya untuk dibaca di Excel. Aplikasi belum dapat memuatnya kembali.
3. Mode gelap membuat ulang semua komponen, sehingga isian form yang belum disimpan ikut kosong.
4. Harga disalin ke setiap setoran. Karena itu, nilai setoran lama tidak berubah ketika katalog diubah.
5. Saldo tidak disimpan, tetapi dihitung dari setoran dikurangi penarikan, sehingga selalu sesuai dengan riwayatnya.
6. Berat memakai `double` dan nilainya dibulatkan ke rupiah terdekat. Pada Pertemuan 14, keduanya diganti dengan `BigDecimal` agar perhitungannya lebih tepat.

## 📚 Kesimpulan

EcoCycle pada Pertemuan 13 memindahkan program terminal ke dalam jendela tanpa meninggalkan materi sebelumnya. Class `SetoranSampah` beserta turunannya dan Collections Framework tetap menjadi inti aplikasi, sedangkan Java Swing menjadi cara baru untuk memakainya.

Karena data masih berada di memori, langkah berikutnya adalah menyimpannya secara permanen. Hal itu dikerjakan pada Pertemuan 14 dengan PostgreSQL.

---

**Project:** EcoCycle  
**Materi:** Pertemuan 13 — Java GUI (Swing)  
**Bahasa:** Java  
**Repository:** Belajar Java
