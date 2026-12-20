# EcoCycle — Pertemuan 12: Java Collections Framework

## 📌 Deskripsi

EcoCycle merupakan aplikasi berbasis Java sederhana untuk mengelola data setoran sampah dari nasabah. Pada Pertemuan 12, aplikasi dikembangkan dengan menerapkan **Java Collections Framework** untuk mengelola data setoran, daftar nasabah, antrean daur ulang, riwayat transaksi, serta ringkasan setoran berdasarkan kategori sampah.

Implementasi ini merupakan kelanjutan dari project EcoCycle pada Pertemuan 11. Konsep inheritance, polymorphism, dan interface yang telah diterapkan sebelumnya tetap dipertahankan, kemudian dikembangkan menggunakan berbagai jenis Collection agar pengelolaan data menjadi lebih terstruktur.

## 🎯 Tujuan Pembelajaran

Setelah menyelesaikan implementasi ini, diharapkan mahasiswa mampu:

1. Memahami konsep Java Collections Framework.
2. Menggunakan `ArrayList` untuk menyimpan kumpulan objek.
3. Menggunakan `HashSet` untuk menyimpan data unik.
4. Menggunakan `Queue` untuk mengelola antrean.
5. Menggunakan `Deque` untuk mengelola riwayat data.
6. Menggunakan `HashMap` untuk menyimpan data berdasarkan pasangan key-value.
7. Menggunakan `Iterator` untuk menelusuri elemen Collection.
8. Mengintegrasikan Collections Framework dengan konsep OOP yang telah dipelajari sebelumnya.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| JDK | JDK 25 |
| IDE | Visual Studio Code |
| Paradigma | Object-Oriented Programming |
| Framework/API | Java Collections Framework |
| Struktur Data | ArrayList, HashSet, Queue, Deque, HashMap |
| Traversal | Iterator dan Enhanced For Loop |

## 📂 Struktur Project

```text
pertemuan_12/
├── EcoCycle.java
├── Nasabah.java
├── JenisSampah.java
├── KatalogSampah.java
├── SetoranSampah.java
├── SetoranKertas.java
├── SetoranPlastik.java
├── SetoranBotolPET.java
├── DapatDidaurUlang.java
└── README.md
```

## 🧩 Implementasi Collections Framework

### 1. ArrayList — Daftar Setoran

`ArrayList` digunakan untuk menyimpan seluruh objek setoran sampah yang dimasukkan oleh nasabah.

```java
private static final ArrayList<SetoranSampah> daftarSetoran =
        new ArrayList<>();
```

Setiap objek setoran ditambahkan menggunakan:

```java
daftarSetoran.add(setoran);
```

**Fungsi:**
- Menyimpan seluruh data transaksi setoran.
- Mempertahankan urutan penambahan data.
- Memungkinkan akses data berdasarkan indeks.
- Menjadi sumber data untuk menampilkan seluruh setoran dan menghitung ringkasan.

### 2. HashSet — Daftar Nasabah Unik

`HashSet` digunakan untuk menyimpan objek `Nasabah` (nama, No. HP, dan alamat) tanpa duplikasi nama.

```java
private static final Set<Nasabah> daftarNasabah =
        new HashSet<>();
```

Penambahan nasabah:

```java
daftarNasabah.add(nasabah);
```

**Fungsi:**
- Menyimpan data nasabah yang unik.
- Mencegah nasabah yang sama tersimpan berulang kali.
- Menyediakan koleksi nasabah tanpa membutuhkan indeks.

**Catatan:** Kesamaan nasabah ditentukan oleh `equals()` dan `hashCode()` pada class `Nasabah`, yang tidak membedakan huruf besar dan kecil. Contohnya, `Andi` dan `andi` dianggap nasabah yang sama. Urutan elemen `HashSet` tidak dijamin, sehingga data diurutkan berdasarkan nama sebelum ditampilkan.

Karena nama menentukan `hashCode()`, objek dikeluarkan dulu dari `HashSet` sebelum namanya diedit, lalu dimasukkan kembali:

```java
daftarNasabah.remove(nasabah);
nasabah.setNama(dataBaru.getNama());
daftarNasabah.add(nasabah);
```

### 3. Queue — Antrean Daur Ulang

`Queue` digunakan untuk mengelola setoran yang menunggu proses daur ulang dengan prinsip FIFO (*First In, First Out*).

```java
private static final Queue<SetoranSampah> antreanDaurUlang =
        new LinkedList<>();
```

Setoran dimasukkan ke antrean:

```java
antreanDaurUlang.offer(setoran);
```

Setoran dikeluarkan untuk diproses:

```java
SetoranSampah setoran = antreanDaurUlang.poll();
```

**Fungsi:**
- Menyimpan setoran yang belum diproses.
- Memproses setoran sesuai urutan masuk.
- Mengeluarkan setoran dari antrean setelah diproses.

### 4. Deque — Riwayat Setoran Terbaru

`Deque` digunakan untuk menyimpan riwayat setoran dengan akses penambahan dari bagian depan.

```java
private static final Deque<SetoranSampah> riwayatSetoran =
        new ArrayDeque<>();
```

Setiap setoran baru dimasukkan menggunakan:

```java
riwayatSetoran.addFirst(setoran);
```

**Fungsi:**
- Menyimpan riwayat setoran.
- Menempatkan transaksi terbaru di bagian depan.
- Memungkinkan riwayat ditampilkan dari transaksi terbaru ke transaksi sebelumnya.

Berbeda dengan `Queue`, `Deque` mendukung penambahan dan penghapusan elemen dari kedua ujung koleksi.

### 5. HashMap — Ringkasan Setoran

`HashMap` digunakan untuk menyimpan informasi ringkasan berdasarkan kategori sampah menggunakan pasangan key-value.

```java
private static final Map<String, Double> ringkasanNilai =
        new HashMap<>();

private static final Map<String, Integer> ringkasanJumlah =
        new HashMap<>();
```

Data ringkasan diperbarui menggunakan `merge()`:

```java
ringkasanNilai.merge(
        kategori,
        setoran.hitungNilaiSetoran(),
        Double::sum
);

ringkasanJumlah.merge(
        kategori,
        1,
        Integer::sum
);
```

**Fungsi:**
- Menyimpan total nilai setoran setiap kategori.
- Menghitung jumlah transaksi berdasarkan kategori.
- Mengelompokkan data berdasarkan key kategori.

Kategori yang digunakan:
- Kertas
- Plastik
- Botol PET
- Lainnya

Pemeriksaan kategori Botol PET dilakukan sebelum Plastik karena `SetoranBotolPET` merupakan subclass dari `SetoranPlastik`.

### 6. Iterator — Menelusuri Data

`Iterator` digunakan untuk menelusuri seluruh data setoran yang tersimpan di dalam `ArrayList`.

```java
Iterator<SetoranSampah> iterator =
        daftarSetoran.iterator();

while (iterator.hasNext()) {
    SetoranSampah setoran = iterator.next();

    setoran.tampilkanInformasi();
}
```

**Fungsi:**
- Memeriksa ketersediaan elemen menggunakan `hasNext()`.
- Mengambil elemen berikutnya menggunakan `next()`.
- Menelusuri koleksi tanpa mengakses indeks secara langsung.

## 🗃️ Katalog Jenis Sampah

Pilihan jenis sampah disimpan sebagai `List<JenisSampah>` di `KatalogSampah.java`. Untuk menambah jenis atau mengubah harga, cukup edit daftar di file tersebut.

| Kategori | Pilihan |
|---|---|
| Kertas | HVS, Kardus, Koran, Majalah, Buku Bekas, Duplex, Kertas Campur, Lainnya |
| Plastik | HDPE, PVC, LDPE, PP, PS, Plastik Campur, Lainnya |
| Botol PET | Bening, Biru Muda, Hijau, Warna Lain, Campur (kode resin otomatis 1) |

Harga pada katalog hanya contoh dan dapat diganti saat menambahkan setoran.

## 🏗️ Integrasi dengan Konsep OOP

Implementasi Collections Framework tidak menggantikan konsep OOP yang telah dipelajari pada pertemuan sebelumnya.

Struktur class tetap menggunakan inheritance dan interface.

### Hierarchical Inheritance

`SetoranKertas` dan `SetoranPlastik` merupakan subclass dari `SetoranSampah`.

### Multilevel Inheritance

`SetoranBotolPET` merupakan subclass dari `SetoranPlastik`, yang juga mewarisi atribut dan perilaku dari `SetoranSampah`.

### Interface

Interface `DapatDidaurUlang` menyediakan kontrak method:

```java
public interface DapatDidaurUlang {
    void prosesDaurUlang();
}
```

Class yang mengimplementasikan interface tersebut menyediakan implementasi proses daur ulang sesuai jenis sampahnya.

### Polymorphism

Objek berbagai jenis setoran tetap disimpan menggunakan referensi bertipe `SetoranSampah`.

```java
ArrayList<SetoranSampah> daftarSetoran;
```

Pemanggilan method seperti `tampilkanInformasi()` dan `prosesDaurUlang()` dapat menghasilkan perilaku berbeda sesuai class objek sebenarnya.

## ⚙️ Fitur Aplikasi

| No. | Fitur | Deskripsi |
|---|---|---|
| 1 | Tambah Setoran | Memasukkan data setoran dengan memilih jenis sampah dari katalog. |
| 2 | Lihat Semua Setoran | Menampilkan seluruh transaksi yang tersimpan. |
| 3 | Proses Antrean Daur Ulang | Memproses setoran berdasarkan urutan FIFO. |
| 4 | Ringkasan Setoran | Menampilkan jumlah transaksi dan total nilai berdasarkan kategori. |
| 5 | Daftar Nasabah | Menampilkan nama, No. HP, dan alamat nasabah unik. |
| 6 | Riwayat Setoran Terbaru | Menampilkan transaksi terbaru terlebih dahulu. |
| 7 | Edit Data Nasabah | Mengubah nama, No. HP, atau alamat nasabah. |
| 8 | Edit Setoran | Mengubah jenis, berat, atau harga setoran. |
| 9 | Keluar | Mengakhiri aplikasi. |

## ▶️ Cara Menjalankan

### Prasyarat

Pastikan perangkat telah memiliki:
- Java Development Kit (JDK) 25 atau versi yang mendukung fitur bahasa yang digunakan.
- Java Compiler (`javac`).
- Terminal atau Visual Studio Code.

Periksa instalasi Java:

```bash
java -version
javac -version
```

### Kompilasi

Jalankan perintah berikut dari direktori utama repository:

```powershell
javac -d out src/project_ecocycle/pertemuan_12/*.java
```

### Menjalankan Aplikasi

```powershell
java -cp out project_ecocycle.pertemuan_12.EcoCycle
```

## 🧪 Skenario Pengujian

Beberapa skenario yang dapat digunakan untuk menguji implementasi:

| No. | Skenario | Hasil yang Diharapkan |
|---|---|---|
| 1 | Menambahkan setoran kertas | Data masuk ke daftar setoran dan antrean daur ulang. |
| 2 | Menambahkan setoran plastik | Data tersimpan dengan kategori Plastik. |
| 3 | Menambahkan setoran Botol PET | Data dikenali sebagai kategori Botol PET, bukan Plastik. |
| 4 | Menambahkan beberapa setoran dari nasabah yang sama | Nasabah hanya muncul satu kali pada HashSet. |
| 5 | Menampilkan seluruh setoran | Semua transaksi ditampilkan sesuai urutan penambahan. |
| 6 | Memproses antrean | Setoran diproses berdasarkan prinsip FIFO. |
| 7 | Menampilkan ringkasan | Jumlah dan nilai transaksi dikelompokkan berdasarkan kategori. |
| 8 | Menampilkan riwayat | Setoran terbaru muncul terlebih dahulu. |
| 9 | Menambahkan setoran setelah antrean kosong | Setoran baru dapat dimasukkan dan diproses kembali. |
| 10 | Mengedit nama nasabah | Nama baru muncul di semua setoran milik nasabah tersebut. |
| 11 | Mengganti nama dengan nama nasabah lain | Perubahan ditolak dan data lama tetap utuh. |
| 12 | Mengedit berat atau harga setoran | Nilai setoran dan ringkasan ikut berubah. |

## 📝 Catatan Implementasi

1. Seluruh data masih disimpan di memori aplikasi dan belum menggunakan database.
2. Data akan kembali kosong ketika aplikasi dihentikan.
3. `HashSet` dan `HashMap` tidak menjamin urutan elemen.
4. `ArrayList` menyimpan seluruh transaksi, sedangkan `Queue` hanya menyimpan setoran yang masih menunggu proses daur ulang.
5. `Deque` menyimpan riwayat transaksi secara terpisah dari antrean.
6. Ringkasan diperbarui ketika transaksi baru ditambahkan atau diedit.

## 📚 Kesimpulan

Pada Pertemuan 12, project EcoCycle dikembangkan dengan menerapkan Java Collections Framework untuk mengelola berbagai jenis data secara lebih efektif.

Penggunaan `ArrayList`, `HashSet`, `Queue`, `Deque`, `HashMap`, dan `Iterator` memberikan fungsi yang berbeda sesuai kebutuhan aplikasi.

Implementasi ini juga mempertahankan konsep Object-Oriented Programming yang telah diterapkan pada pertemuan sebelumnya, sehingga EcoCycle menjadi contoh integrasi antara inheritance, polymorphism, interface, dan Collections Framework dalam satu aplikasi sederhana.

---

**Project:** EcoCycle  
**Materi:** Pertemuan 12 — Java Collections Framework  
**Bahasa:** Java  
**Repository:** Belajar Java