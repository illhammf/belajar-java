# Persiapan dan Instalasi JavaFX Development Environment

## 📌 Deskripsi

Sebelum memulai pembelajaran JavaFX pada Pertemuan 14, diperlukan beberapa perangkat lunak dan tools pendukung untuk membangun, menjalankan, serta mengembangkan aplikasi desktop berbasis Java.

Pada dokumentasi ini, kita akan mempersiapkan lingkungan pengembangan menggunakan:

- Java Development Kit (JDK) 25.
- Apache Maven.
- Visual Studio Code.
- JavaFX.
- JavaFX Scene Builder (opsional).

Apache Maven digunakan untuk mengelola dependency, melakukan proses kompilasi, dan menjalankan proyek JavaFX. Sementara itu, JavaFX digunakan sebagai framework untuk membangun antarmuka grafis aplikasi desktop.

Persiapan ini menjadi fondasi sebelum membuat contoh pertama, yaitu Hello JavaFX.

## 🎯 Tujuan

Setelah menyelesaikan persiapan ini, mahasiswa diharapkan mampu:

1. Memahami kebutuhan perangkat lunak untuk pengembangan JavaFX.
2. Memastikan JDK telah terpasang dengan benar.
3. Memahami fungsi Apache Maven.
4. Menginstal dan mengonfigurasi Apache Maven pada Windows.
5. Memastikan Maven dapat dijalankan melalui terminal.
6. Mempersiapkan Visual Studio Code untuk pengembangan JavaFX.
7. Memahami fungsi JavaFX dan Scene Builder.

## 🛠️ Software dan Tools yang Dibutuhkan

| No. | Software / Tools | Fungsi |
|---:|---|---|
| 1 | JDK 25 | Menyediakan Java Runtime dan Java Compiler |
| 2 | Apache Maven | Mengelola dependency dan proses build |
| 3 | Visual Studio Code | IDE untuk menulis dan mengelola kode |
| 4 | Extension Pack for Java | Dukungan pengembangan Java di VS Code |
| 5 | Maven for Java | Integrasi Maven dengan VS Code |
| 6 | JavaFX 25 | Framework antarmuka grafis |
| 7 | JavaFX Scene Builder | Mendesain antarmuka FXML secara visual |

**Catatan:** JavaFX dan library pendukungnya nantinya akan dikelola melalui Maven. Kita tidak perlu mengunduh JavaFX SDK secara manual untuk pendekatan Maven yang digunakan dalam pembelajaran ini.

## 1. Java Development Kit (JDK)

JDK merupakan perangkat pengembangan yang dibutuhkan untuk menulis, mengompilasi, dan menjalankan aplikasi Java.

Pada pembelajaran ini digunakan **JDK 25**.

### Memeriksa Instalasi JDK

Buka terminal PowerShell atau terminal Visual Studio Code.

Jalankan:

```powershell
java -version
```

Kemudian:

```powershell
javac -version
```

Jika instalasi berhasil, terminal akan menampilkan informasi versi Java dan Java Compiler.

Contoh hasil:

```text
java version "25"
javac 25
```

Jika kedua perintah berhasil dijalankan, JDK sudah dapat digunakan.

## 2. Apache Maven

### Pengertian Apache Maven

Apache Maven merupakan build automation dan dependency management tool untuk proyek Java.

Maven membantu pengembang dalam:

- Mengelola library dan dependency.
- Mengunduh dependency secara otomatis.
- Mengatur konfigurasi proyek melalui `pom.xml`.
- Melakukan kompilasi source code.
- Menjalankan proses build.
- Mengelola struktur proyek berdasarkan standar Maven.

Pada proyek JavaFX, Maven akan digunakan untuk mengelola dependency JavaFX sehingga proses pengembangan lebih terstruktur.

### A. Mengunduh Apache Maven

Buka situs resmi Apache Maven:

https://maven.apache.org/download.cgi

Pada halaman download, pilih bagian **Apache Maven**.

Pilih versi rilis stabil yang direkomendasikan.

Untuk Windows, unduh:

**Binary zip archive**

Contoh nama file:

```text
apache-maven-3.10.3-bin.zip
```

Jangan memilih Source zip archive karena kita membutuhkan distribusi Maven yang sudah siap digunakan, bukan source code untuk membangun Maven sendiri.

### B. Mengekstrak Apache Maven

Setelah proses download selesai:

1. Buka folder Downloads.
2. Temukan file ZIP Apache Maven.
3. Ekstrak file tersebut.
4. Pindahkan folder hasil ekstraksi ke lokasi yang mudah diakses.

Contoh lokasi instalasi:

```text
C:\Program Files\Apache\Maven
```

Pastikan struktur folder Maven memiliki direktori `bin`.

Contoh:

```text
C:\Program Files\Apache\Maven\
├── bin/
├── boot/
├── conf/
└── lib/
```

Di dalam folder `bin` terdapat file executable Maven, yaitu `mvn.cmd`.

### C. Mengatur Environment Variables

Agar Maven dapat dijalankan dari terminal mana pun, kita perlu mengatur Environment Variables pada Windows.

**Langkah-langkah:**

1. Buka Windows Search.
2. Cari `Edit the system environment variables`.
3. Buka menu tersebut.
4. Klik tombol `Environment Variables`.
5. Pada bagian System Variables, pilih `New`.

Buat variabel berikut:

| Variable Name | Variable Value |
|---|---|
| `MAVEN_HOME` | `C:\Program Files\Apache\Maven` |

Sesuaikan nilai tersebut dengan lokasi folder Maven hasil ekstraksi.

Selanjutnya, cari variabel `Path` pada bagian System Variables.

1. Pilih `Path`.
2. Klik `Edit`.
3. Klik `New`.
4. Tambahkan:

```text
%MAVEN_HOME%\bin
```

5. Klik OK hingga seluruh jendela pengaturan tertutup.

Tutup terminal yang sedang terbuka, kemudian buka kembali agar perubahan PATH terbaca.

### D. Memeriksa Instalasi Maven

Buka terminal baru dan jalankan:

```powershell
mvn -version
```

Jika berhasil, Maven akan menampilkan informasi versi, lokasi instalasi, dan Java yang digunakan.

Contoh:

```text
Apache Maven 3.10.3
Maven home: C:\Program Files\Apache\Maven
Java version: 25
```

Jika informasi tersebut muncul, Apache Maven sudah berhasil dikonfigurasi.

### E. Dokumentasi Halaman Download

![Halaman resmi Apache Maven](ApacheMaven.png)

*Gambar 1. Halaman resmi download Apache Maven.*

## 3. Visual Studio Code

Visual Studio Code digunakan sebagai IDE untuk menulis, mengelola, dan menjalankan program JavaFX.

Pastikan Visual Studio Code sudah terpasang.

Unduh melalui situs resmi:

https://code.visualstudio.com/

### Extension yang Dibutuhkan

Buka Extensions Marketplace pada Visual Studio Code.

Pasang extension berikut:

| Extension | Publisher | Fungsi |
|---|---|---|
| Extension Pack for Java | Microsoft | Dukungan pengembangan Java |
| Maven for Java | Microsoft | Integrasi proyek Maven |

Extension Pack for Java menyediakan dukungan Java seperti debugging, project management, dan language support.

Maven for Java membantu mengelola proyek Maven melalui Visual Studio Code.

## 4. JavaFX

### Pengertian JavaFX

JavaFX merupakan framework untuk membangun aplikasi desktop dengan antarmuka grafis menggunakan Java.

JavaFX menyediakan berbagai fitur, seperti:

- Stage dan Scene.
- Berbagai komponen GUI.
- Layout Containers.
- Event Handling.
- TableView.
- Dialog dan Alert.
- CSS Styling.
- FXML.

Pada pembelajaran ini digunakan **JavaFX 25** agar sesuai dengan JDK 25.

### Dependency JavaFX melalui Maven

JavaFX akan ditambahkan ke proyek menggunakan konfigurasi `pom.xml`.

Beberapa dependency yang akan digunakan:

| Dependency | Fungsi |
|---|---|
| `javafx-controls` | Menyediakan komponen GUI |
| `javafx-fxml` | Mendukung penggunaan FXML |

Kita juga akan menggunakan JavaFX Maven Plugin untuk menjalankan aplikasi melalui Maven.

Konfigurasi lengkap dependency akan dibuat pada tahap pembuatan proyek JavaFX pertama.

Dokumentasi resmi:

https://openjfx.io/openjfx-docs/

## 5. JavaFX Scene Builder (Opsional)

JavaFX Scene Builder merupakan aplikasi visual untuk merancang antarmuka JavaFX menggunakan FXML.

Dengan Scene Builder, pengembang dapat menyusun komponen GUI secara visual tanpa harus menulis seluruh struktur tampilan secara manual.

Scene Builder akan digunakan pada materi FXML.

Unduh melalui:

https://gluonhq.com/products/scene-builder/

Scene Builder tidak wajib dipasang pada tahap awal karena kita akan mempelajari JavaFX menggunakan kode Java terlebih dahulu.

## 6. PostgreSQL (Untuk Tahap Integrasi EcoCycle)

PostgreSQL akan digunakan ketika kita memasuki tahap integrasi database pada project EcoCycle.

PostgreSQL berfungsi untuk menyimpan data aplikasi secara permanen.

Contoh data yang nantinya dikelola:

- Data nasabah.
- Data setoran sampah.
- Kategori sampah.
- Riwayat transaksi.
- Data antrean daur ulang.

Pada tahap pembelajaran JavaFX dasar, PostgreSQL belum diperlukan.

Kita akan menghubungkan JavaFX dengan PostgreSQL menggunakan JDBC dan PostgreSQL JDBC Driver ketika sudah memasuki tahap integrasi EcoCycle.

Situs resmi:

https://www.postgresql.org/download/

## 7. Pemeriksaan Akhir Lingkungan

Setelah seluruh persiapan selesai, jalankan perintah berikut pada terminal:

```powershell
java -version
javac -version
mvn -version
```

Pastikan seluruh perintah dapat dijalankan tanpa error.

### Checklist Persiapan

- [ ] JDK 25 sudah terpasang.
- [ ] Java Compiler dapat dijalankan.
- [ ] Apache Maven sudah diunduh dan diekstrak.
- [ ] Environment Variables Maven sudah dikonfigurasi.
- [ ] Perintah `mvn -version` berhasil.
- [ ] Visual Studio Code sudah terpasang.
- [ ] Extension Pack for Java sudah terpasang.
- [ ] Maven for Java sudah terpasang.
- [ ] JavaFX 25 siap digunakan melalui Maven.
- [ ] Scene Builder sudah disiapkan untuk materi FXML (opsional).

## 8. Konfigurasi Lingkungan yang Digunakan

Berikut konfigurasi lingkungan pengembangan yang digunakan dalam pembelajaran:

| Komponen | Versi / Konfigurasi |
|---|---|
| Operating System | Windows 11 |
| JDK | 25 |
| Java Compiler | javac 25 |
| Apache Maven | 3.9.12 |
| IDE | Visual Studio Code |
| JavaFX | 25 |
| Build Tool | Maven |
| Database tahap EcoCycle | PostgreSQL 17 |

**Catatan:** Versi Apache Maven pada tabel merupakan versi yang sudah terpasang pada lingkungan pengembangan. Pengguna baru dapat menggunakan rilis stabil yang tersedia pada situs resmi Apache Maven.

## 9. Struktur Folder

```text
00_instalasi/
├── ApacheMaven.png
└── README.md
```

## 📝 Kesimpulan

Persiapan lingkungan pengembangan merupakan tahap penting sebelum memulai pembelajaran JavaFX.

JDK digunakan sebagai perangkat pengembangan Java, Apache Maven membantu mengelola dependency dan proses build, sedangkan Visual Studio Code digunakan sebagai IDE.

JavaFX akan digunakan untuk membangun antarmuka aplikasi desktop melalui Java, CSS, dan FXML.

PostgreSQL disiapkan untuk tahap pengembangan lanjutan ketika JavaFX mulai diintegrasikan dengan project EcoCycle.

Setelah seluruh persiapan selesai, pembelajaran dapat dilanjutkan ke contoh pertama, yaitu **Hello JavaFX**.

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Bagian:** Persiapan dan Instalasi  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX