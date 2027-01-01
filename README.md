# Belajar Java

🌐 **Bahasa:** Indonesia | [English](README.en.md)

🚆 **Versi web interaktif:** https://illhammf.github.io/belajar-java/

**Belajar Java** adalah repository untuk mempelajari bahasa pemrograman **Java** dari dasar, mulai dari menampilkan teks di terminal sampai membuat aplikasi desktop yang terhubung ke database.

Materinya mengikuti mata kuliah **Pemrograman Berorientasi Objek (PBO)** atau **Object-Oriented Programming (OOP)** selama 14 pertemuan. Setiap pertemuan berisi penjelasan, contoh kode yang dapat dijalankan, serta latihan atau kuis apabila tersedia.

Seluruh materi kemudian diterapkan pada satu project bernama **EcoCycle**, yaitu aplikasi bank sampah. Project ini dimulai dari program terminal sederhana dan berkembang sedikit demi sedikit di setiap pertemuan, sehingga perubahan kodenya dapat dipelajari dan dibandingkan.

[![Peta Pulau Jawa dengan 14 kota, satu kota untuk setiap pertemuan](web/aset/bagikan.png)](https://illhammf.github.io/belajar-java/)

Materi yang sama juga tersedia di [web interaktif](https://illhammf.github.io/belajar-java/). Di sana, kode dapat dilihat berjalan baris demi baris, konsepnya dapat dicoba langsung, dan setiap pertemuan memiliki kuis dengan penjelasan.

---

## 👥 Untuk Siapa Repository Ini?

- **Pemula yang belum pernah memakai Java.** Panduannya dimulai dari memasang Java dan menjalankan program pertama.
- **Mahasiswa PBO** yang membutuhkan penjelasan, contoh, dan latihan sesuai urutan perkuliahan.
- **Yang sudah memahami dasar Java** dan ingin melanjutkan ke aplikasi desktop atau database.

---

## 🗺️ Peta Belajar

Ikuti tahap berikut secara berurutan. Jika sudah memahami suatu tahap, langsung lanjutkan ke tahap berikutnya.

| Tahap | Pertemuan | Yang Dipelajari | Setelahnya Dapat |
|---|---|---|---|
| 1. Dasar Java | 01–04 | Class dan object, tipe data, operator, percabangan, perulangan, method, dan array | Membuat program terminal sederhana |
| 2. Konsep OOP | 05–10 | Encapsulation, memory management, inheritance, dan polymorphism | Menyusun program dari beberapa class yang saling berhubungan |
| 3. Kesalahan dan kumpulan data | 11–12 | Exception handling dan Collections Framework | Menangani input yang salah dan mengelola banyak data |
| 4. Aplikasi desktop | 13–14 | Java Swing, JavaFX, CSS, FXML, dan Maven | Membuat aplikasi dengan jendela, form, dan tabel |
| 5. Project EcoCycle | 03–14 | Penerapan semua materi, ditambah PostgreSQL | Membangun aplikasi yang menyimpan datanya di database |

---

## 🚀 Mulai Belajar

### 1. Siapkan Komputer

Pasang JDK 25 dan Visual Studio Code dengan mengikuti [Panduan Instalasi Java & Visual Studio Code](src/pertemuan_01/instalasi/README.md).

### 2. Salin Repository

```powershell
git clone https://github.com/illhammf/belajar-java.git
cd belajar-java
```

Jika belum memasang Git, tekan tombol **Code** di halaman GitHub, pilih **Download ZIP**, lalu ekstrak filenya.

### 3. Jalankan Program Pertama

Jalankan dua perintah berikut dari direktori utama repository. Perintah pertama mengompilasi kode, sedangkan perintah kedua menjalankannya.

```powershell
javac -d out -sourcepath src src/pertemuan_01/contoh/Mahasiswa.java
java -cp out pertemuan_01.contoh.Mahasiswa
```

Hasilnya:

```text
Nama : Ilham
Umur : 20
Ilham sedang belajar Java.
```

Jika hasilnya sama, komputer sudah siap. Lanjutkan dengan membaca [Pertemuan 01](src/pertemuan_01/README.md).

### 4. Jalankan Contoh Lainnya

Pola perintah yang sama berlaku untuk semua program di Pertemuan 01–13 dan EcoCycle 03–13:

```powershell
javac -d out -sourcepath src src/<lokasi folder>/<NamaFile>.java
java -cp out <nama.package>.<NamaFile>
```

- Pilih file yang memiliki method `main()`.
- Nama package sama dengan lokasi folder di dalam `src`, tetapi garis miring diganti dengan titik. Contohnya, folder `pertemuan_01/contoh` menjadi `pertemuan_01.contoh`.
- Dengan `-sourcepath src`, class lain yang dibutuhkan ikut dikompilasi.

Pertemuan 14 menggunakan Maven. Cara menjalankannya dijelaskan di [README Pertemuan 14](src/pertemuan_14/README.md).

---

## 💡 Cara Belajar yang Disarankan

1. Baca `README.md` di folder pertemuan untuk memahami konsepnya, atau pelajari versi animasinya di [web interaktif](https://illhammf.github.io/belajar-java/).
2. Jalankan contoh kodenya tanpa diubah, lalu cocokkan hasilnya dengan penjelasan.
3. Ubah sebagian kode, tebak hasilnya, lalu jalankan lagi.
4. Kerjakan kuisnya sendiri sebelum melihat jawaban di folder kuis.
5. Buka EcoCycle pada pertemuan yang sama untuk melihat penerapannya di dalam project.

---

## 📚 Materi Pembelajaran

Berikut merupakan daftar materi yang dipelajari berdasarkan urutan pertemuan perkuliahan.

| Pertemuan | Materi | Status |
|---|---|---|
| [Pertemuan 01](src/pertemuan_01/) | Introduction to Object Oriented Programming | ✅ |
| [Pertemuan 02](src/pertemuan_02/) | Data Type, Variable, Method and Expression | ✅ |
| [Pertemuan 03](src/pertemuan_03/) | Control Statement | ✅ |
| [Pertemuan 04](src/pertemuan_04/) | Function and Parameter | ✅ |
| [Pertemuan 05](src/pertemuan_05/) | Encapsulation (Concept) | ✅ |
| [Pertemuan 06](src/pertemuan_06/) | Implementation Encapsulation in Case Study | ✅ |
| [Pertemuan 07](src/pertemuan_07/) | Memory Management | ✅ |
| [Pertemuan 08](src/pertemuan_08/) | Inheritance (Basic & Case Study) | ✅ |
| [Pertemuan 09](src/pertemuan_09/) | Inheritance (Detail) | ✅ |
| [Pertemuan 10](src/pertemuan_10/) | Polymorphism | ✅ |
| [Pertemuan 11](src/pertemuan_11/) | Exception Handling | ✅ |
| [Pertemuan 12](src/pertemuan_12/) | Standard Template Library | ✅ |
| [Pertemuan 13](src/pertemuan_13/) | Java GUI (Graphical User Interface) | ✅ |
| [Pertemuan 14](src/pertemuan_14/) | JavaFX GUI (Maven, CSS, dan FXML) | ✅ |

> Materi setiap pertemuan akan diperbarui secara bertahap mengikuti proses pembelajaran dan materi perkuliahan.

---

## 📈 Learning Progress

Repository ini direncanakan mencakup 14 pertemuan pembelajaran. Progress berikut menunjukkan perkembangan penyelesaian materi dan dokumentasi setiap pertemuan.

```text
Pertemuan 01  ████████████████████ 100%
Pertemuan 02  ████████████████████ 100%
Pertemuan 03  ████████████████████ 100%
Pertemuan 04  ████████████████████ 100%
Pertemuan 05  ████████████████████ 100%
Pertemuan 06  ████████████████████ 100%
Pertemuan 07  ████████████████████ 100%
Pertemuan 08  ████████████████████ 100%
Pertemuan 09  ████████████████████ 100%
Pertemuan 10  ████████████████████ 100%
Pertemuan 11  ████████████████████ 100%
Pertemuan 12  ████████████████████ 100%
Pertemuan 13  ████████████████████ 100%
Pertemuan 14  ████████████████████ 100%
```

**Progress pembelajaran: 14 dari 14 pertemuan (100%).**

> Progress akan diperbarui seiring bertambahnya materi, contoh program, latihan, dan dokumentasi setiap pertemuan.

---

## ♻️ Project Implementation — EcoCycle

**EcoCycle** merupakan project simulasi sistem bank sampah yang dikembangkan menggunakan bahasa pemrograman Java dengan menerapkan konsep Object-Oriented Programming (OOP).

Project ini dibuat sebagai sarana praktik untuk mengimplementasikan materi yang telah dipelajari selama perkuliahan ke dalam sebuah program yang memiliki struktur dan permasalahan yang lebih terarah.

Dalam pengembangannya, EcoCycle menggunakan pendekatan **bertahap dan kumulatif**. Artinya, setiap versi project tidak hanya menerapkan materi pada pertemuan tersebut, tetapi juga mempertahankan dan mengembangkan seluruh konsep dari pertemuan-pertemuan sebelumnya.

Sebagai contoh, ketika project memasuki Pertemuan 05, implementasinya sudah mencakup materi Pertemuan 01 hingga Pertemuan 05. Begitu juga pada Pertemuan 11, project sudah mengintegrasikan berbagai konsep yang telah dipelajari dari Pertemuan 01 hingga Pertemuan 11.

Dengan pendekatan ini, setiap folder pertemuan merepresentasikan perkembangan project dari waktu ke waktu.

Pertemuan 03 hingga 12 berupa program terminal. Pada Pertemuan 13, EcoCycle menjadi aplikasi desktop Java Swing. Pada Pertemuan 14, tampilannya dikembangkan dengan JavaFX dan datanya disimpan di PostgreSQL.

![Beranda EcoCycle Pertemuan 13](src/project_ecocycle/pertemuan_13/screenshot/02-Beranda.png)

Tampilan kedua versi desktop sengaja dibuat mirip agar perbedaan kode Swing dan JavaFX mudah dibandingkan. [Lihat perbandingannya](src/project_ecocycle/pertemuan_13/README.md#-mengapa-tampilannya-mirip-dengan-versi-javafx).

### Tujuan Pengembangan

- Menerapkan konsep Java dan OOP ke dalam sebuah project praktik.
- Memahami hubungan antara class, object, attribute, constructor, dan method.
- Mengimplementasikan konsep encapsulation, inheritance, polymorphism, exception handling, dan konsep OOP lainnya.
- Mengembangkan struktur program secara bertahap berdasarkan materi perkuliahan.
- Memahami bagaimana suatu konsep pemrograman dapat digunakan untuk menyelesaikan permasalahan dalam sebuah aplikasi.
- Membiasakan penulisan kode yang terstruktur, terorganisasi, dan mudah dikembangkan.

### Project Development Progress

Berikut merupakan tahapan pengembangan EcoCycle berdasarkan materi perkuliahan yang telah dipelajari.

| Pertemuan | Implementasi Project | Konsep / Materi yang Diterapkan | Status |
|---|---|---|---|
| [03](src/project_ecocycle/pertemuan_03/) | Implementasi Awal EcoCycle | Materi Pertemuan 01–03: Introduction to OOP, Data Type, Variable, Method, Expression, dan Control Statement | ✅ |
| [04](src/project_ecocycle/pertemuan_04/) | Pengembangan Sistem EcoCycle | Seluruh materi sebelumnya + Function and Parameter | ✅ |
| [05](src/project_ecocycle/pertemuan_05/) | Sistem Setoran Sampah | Seluruh materi sebelumnya + Encapsulation (Concept) | ✅ |
| [06](src/project_ecocycle/pertemuan_06/) | Pengembangan Sistem Setoran | Seluruh materi sebelumnya + Implementation Encapsulation in Case Study | ✅ |
| [07](src/project_ecocycle/pertemuan_07/) | Pengembangan Sistem EcoCycle | Seluruh materi sebelumnya + Memory Management | ✅ |
| [08](src/project_ecocycle/pertemuan_08/) | Pengembangan Sistem EcoCycle | Seluruh materi sebelumnya + Inheritance (Basic & Case Study) | ✅ |
| [09](src/project_ecocycle/pertemuan_09/) | Pengembangan Struktur Inheritance | Penguatan dan pengembangan konsep Inheritance, termasuk Multilevel Inheritance dan Interface | ✅ |
| [10](src/project_ecocycle/pertemuan_10/) | Pengembangan Sistem EcoCycle | Seluruh materi sebelumnya + Polymorphism | ✅ |
| [11](src/project_ecocycle/pertemuan_11/) | Pengembangan Validasi dan Penanganan Kesalahan | Seluruh materi sebelumnya + Exception Handling | ✅ |
| [12](src/project_ecocycle/pertemuan_12/) | Pengelolaan Data Nasabah, Katalog Sampah, dan Setoran | Seluruh materi sebelumnya + Standard Template Library (Java Collections Framework) | ✅ |
| [13](src/project_ecocycle/pertemuan_13/) | Aplikasi Desktop dengan Java Swing | Seluruh materi sebelumnya + Java GUI (Swing) | ✅ |
| [14](src/project_ecocycle/pertemuan_14/) | Aplikasi Desktop dengan JavaFX dan Database | Seluruh materi sebelumnya + JavaFX GUI dan database PostgreSQL | ✅ |

**Keterangan status:**

- ✅ Selesai — Implementasi project pada tahap tersebut telah dikerjakan.

> Setiap versi EcoCycle merupakan pengembangan kumulatif. Materi sebelumnya tetap menjadi bagian dari implementasi, sedangkan materi baru digunakan untuk memperluas dan menyempurnakan kemampuan project.

### Dokumentasi Project

Seluruh source code pengembangan EcoCycle dapat ditemukan pada direktori:

```text
src/project_ecocycle/
```

Setiap folder pertemuan memiliki implementasi tersendiri sehingga perkembangan program dapat dipelajari dan dibandingkan secara berurutan. Cara menjalankan setiap versinya dijelaskan di [README EcoCycle](src/project_ecocycle/README.md).

---

## 🛠️ Development Environment

Pembelajaran dan pengembangan project dalam repository ini menggunakan beberapa tools dan teknologi berikut.

| Tools | Keterangan |
|---|---|
| Java JDK 25 | Java Development Kit untuk kompilasi dan menjalankan program Java |
| Visual Studio Code | Code editor untuk menulis dan mengelola source code |
| Extension Pack for Java | Ekstensi pendukung pengembangan Java di Visual Studio Code |
| Apache Maven | Build tool untuk mengelola library dan menjalankan project JavaFX pada Pertemuan 14 dan EcoCycle 14 |
| JavaFX 25 | Framework GUI untuk membangun aplikasi desktop, diunduh otomatis melalui Maven |
| PostgreSQL 17 | Database untuk menyimpan data EcoCycle 14 secara permanen |
| Git | Version control untuk mengelola perubahan source code |
| GitHub | Platform untuk menyimpan dan mendokumentasikan repository |

### Panduan Instalasi

Untuk memulai pembelajaran, silakan mengikuti panduan instalasi dan konfigurasi Java berikut:

👉 [Panduan Instalasi Java & Visual Studio Code](src/pertemuan_01/instalasi/README.md)

Khusus untuk materi JavaFX pada Pertemuan 14, diperlukan juga Apache Maven:

👉 [Panduan Instalasi Apache Maven & JavaFX](src/pertemuan_14/00_instalasi/README.md)

EcoCycle Pertemuan 14 memerlukan Maven dan PostgreSQL. Persiapan database dijelaskan di sini:

👉 [Menyiapkan PostgreSQL untuk EcoCycle](src/project_ecocycle/pertemuan_14/README.md#-kapan-harus-membuka-postgresql)

---

## 📁 Struktur Repository

Repository ini memiliki empat bagian utama, yaitu direktori materi pembelajaran, direktori implementasi project EcoCycle, direktori laporan serta tugas praktikum, dan direktori web interaktif.

```text
Belajar Java/
├── .github/
│   └── workflows/
│
├── docs/
│   ├── pertemuan01/
│   ├── pertemuan02/
│   ├── pertemuan03/
│   ├── pertemuan04/
│   ├── pertemuan05/
│   ├── pertemuan06/
│   ├── pertemuan07/
│   ├── pertemuan08/
│   ├── pertemuan09/
│   ├── pertemuan10/
│   ├── pertemuan11/
│   ├── pertemuan12/
│   ├── pertemuan13/
│   └── pertemuan14/
│
├── src/
│   ├── pertemuan_01/
│   │   ├── instalasi/
│   │   ├── contoh/
│   │   ├── quiz/
│   │   ├── README.md
│   │   └── Week 1 - Intro to Object Oriented Programming.pptx
│   │
│   ├── pertemuan_02/
│   │   ├── contoh/
│   │   ├── bangunruang/
│   │   ├── quiz/
│   │   ├── README.md
│   │   └── Week 2 - Tipe Data, Variabel, Method dan Ekspresi dalam OOP.pptx
│   │
│   ├── pertemuan_03/
│   │   ├── contoh/
│   │   ├── quiz/
│   │   ├── README.md
│   │   └── Week 3 - Control Statement.pptx
│   │
│   ├── pertemuan_04/
│   │   ├── contoh/
│   │   ├── quiz/
│   │   ├── README.md
│   │   └── Week 4 - Function and Parameter.pptx
│   │
│   ├── pertemuan_05/
│   │   ├── contoh/
│   │   ├── README.md
│   │   └── Week 5-6 - Encapsulation (Concept)[1].pdf
│   │
│   ├── pertemuan_06/
│   │   ├── kuis_01/
│   │   ├── kuis_02/
│   │   ├── kuis_03/
│   │   ├── kuis_04_opsional/
│   │   └── README.md
│   │
│   ├── pertemuan_07/
│   │   ├── contoh/
│   │   ├── KUIS/
│   │   ├── README.md
│   │   ├── KUIS PBO.pptx
│   │   └── Week_7_-_Memory_Management[1].pdf
│   │
│   ├── pertemuan_08/
│   │   ├── materi/
│   │   ├── kuis/
│   │   ├── README.md
│   │   └── Week 8-9 - Inheritance (Basic & Detail ).pdf
│   │
│   ├── pertemuan_09/
│   │   ├── materi/
│   │   ├── kuis/
│   │   ├── README.md
│   │   └── Modul Praktikum 8-9 - Inheritance (Basic  Detail).pdf
│   │
│   ├── pertemuan_10/
│   │   ├── materi/
│   │   ├── kuis/
│   │   ├── README.md
│   │   └── Week 10 -  Polymorphism.pdf
│   │
│   ├── pertemuan_11/
│   │   ├── materi/
│   │   ├── kuis/
│   │   ├── README.md
│   │   └── Week 11 -  Exception Handling.pdf
│   │
│   ├── pertemuan_12/
│   │   ├── materi/
│   │   ├── kuis/
│   │   ├── README.md
│   │   ├── Kuis praktikum PBO 2.pdf
│   │   └── Week 12 -  Standard Template Library.pdf
│   │
│   ├── pertemuan_13/
│   │   ├── contoh/
│   │   ├── README.md
│   │   └── Week 13 -  Java GUI.pdf
│   │
│   ├── pertemuan_14/
│   │   ├── 00_instalasi/
│   │   ├── src/
│   │   │   └── main/
│   │   │       ├── java/
│   │   │       └── resources/
│   │   │
│   │   ├── pom.xml
│   │   ├── README.md
│   │   └── Week 14 -  Class Presentation and Cource Review.pdf
│   │
│   └── project_ecocycle/
│       ├── pertemuan_03/
│       ├── pertemuan_04/
│       ├── pertemuan_05/
│       ├── pertemuan_06/
│       ├── pertemuan_07/
│       ├── pertemuan_08/
│       ├── pertemuan_09/
│       ├── pertemuan_10/
│       ├── pertemuan_11/
│       ├── pertemuan_12/
│       ├── pertemuan_13/
│       ├── pertemuan_14/
│       └── README.md
│
├── web/
│   ├── alat/
│   ├── aset/
│   ├── demo/
│   ├── materi/
│   ├── index.html
│   ├── materi.html
│   └── README.md
│
├── .gitignore
├── README.en.md
└── README.md
```

*Catatan: Struktur di atas merupakan gambaran direktori utama. Isi setiap folder dapat berkembang mengikuti kebutuhan materi dan praktik perkuliahan.*

### Penjelasan Direktori

**1. `src/pertemuan_xx/`**

Direktori ini digunakan untuk menyimpan seluruh materi pembelajaran berdasarkan pertemuan perkuliahan.

Setiap folder pertemuan dapat memiliki beberapa direktori dan file pendukung:

- `README.md` — Dokumentasi penjelasan materi yang dipelajari.
- `materi/` — Pengelompokan materi pembelajaran.
- `contoh/` — Kumpulan implementasi kode berdasarkan contoh yang terdapat dalam slide materi perkuliahan.
- `kuis/` atau `quiz/` — Kumpulan latihan, soal, dan tugas pemrograman apabila tersedia.
- File lainnya — Source code atau dokumen pendukung sesuai kebutuhan materi.

Tidak semua pertemuan harus memiliki struktur folder yang sama. Susunan direktori disesuaikan dengan karakteristik materi dan instruksi perkuliahan.

Pertemuan 14 menggunakan struktur project Maven. Source code JavaFX berada di `src/main/java/`, file CSS dan FXML berada di `src/main/resources/`, dan konfigurasinya berada di `pom.xml`.

**2. `src/project_ecocycle/`**

Direktori khusus untuk menyimpan source code pengembangan project EcoCycle.

Setiap folder `pertemuan_xx/` merupakan versi pengembangan project berdasarkan materi perkuliahan yang telah diselesaikan sampai pertemuan tersebut.

Dengan struktur ini, setiap tahap pengembangan dapat dipelajari secara terpisah tanpa mengubah implementasi dari pertemuan sebelumnya.

EcoCycle Pertemuan 13 terdiri dari beberapa package. Perintah untuk menjalankannya dijelaskan di [README EcoCycle 13](src/project_ecocycle/pertemuan_13/README.md).

EcoCycle Pertemuan 14 merupakan project Maven tersendiri, sehingga dijalankan dari foldernya dengan perintah `mvn javafx:run`.

**3. `docs/`**

Direktori untuk menyimpan laporan praktikum dan tugas dalam format PDF, dikelompokkan berdasarkan pertemuan.

**4. `web/`**

Sumber web interaktif yang dapat dibuka di https://illhammf.github.io/belajar-java/. Cara melihatnya di komputer sendiri, mengubah materinya, dan menambah demo dijelaskan di [README Web](web/README.md).

Webnya diterbitkan secara otomatis melalui GitHub Actions. Pengaturannya berada di `.github/workflows/`.

**5. `README.md` dan `README.en.md`**

Dokumentasi utama repository dalam bahasa Indonesia dan bahasa Inggris. Isinya meliputi peta belajar, cara memulai, daftar materi, progress, project EcoCycle, lingkungan pengembangan, dan struktur direktori.

---

## 🎯 Tujuan Repository

Secara keseluruhan, repository ini memiliki beberapa tujuan utama:

1. Menyediakan bahan belajar Java yang berurutan, dari dasar hingga aplikasi desktop dengan database.
2. Membantu memahami fundamental Java dan konsep Pemrograman Berorientasi Objek.
3. Menyediakan contoh implementasi kode berdasarkan materi perkuliahan.
4. Menyediakan latihan, kuis, dan tugas pemrograman sebagai bahan evaluasi.
5. Menerapkan materi yang telah dipelajari melalui pengembangan project EcoCycle.
6. Mendokumentasikan proses pembelajaran selama 14 pertemuan agar dapat digunakan kembali sebagai referensi.

Repository ini diharapkan dapat membantu proses pembelajaran menjadi lebih terarah melalui kombinasi antara teori, praktik coding, latihan, dan pengembangan project secara berkelanjutan.

---

## 👨‍💻 Author

**Ilham Firmansyah**

GitHub: [@illhammf](https://github.com/illhammf)

---

*Learning Java, Understanding OOP, and Building Something Useful.*

> Mempelajari Java, Memahami OOP, dan Membangun Sesuatu yang Bermanfaat.