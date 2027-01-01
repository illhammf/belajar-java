# Menghubungkan EcoCycle ke PostgreSQL

## 📌 Deskripsi

README ini menjelaskan bagian kode yang menghubungkan EcoCycle dengan PostgreSQL, langkah menghubungkannya, dan cara memastikan datanya benar-benar tersimpan.

Java tidak dapat langsung berbicara dengan PostgreSQL. Ada tiga hal yang dibutuhkan:

| Kebutuhan | Penjelasan | Letaknya di EcoCycle |
|---|---|---|
| Driver JDBC | Library yang menerjemahkan perintah Java agar dipahami PostgreSQL | `pom.xml` |
| Alamat dan akun | Lokasi server, nama database, nama pengguna, dan password | Form koneksi dan `PengaturanDatabase.java` |
| Koneksi | Jalur yang dipakai untuk mengirim SQL dan menerima hasilnya | `Database.java` |

**JDBC** (*Java Database Connectivity*) adalah bagian dari Java untuk bekerja dengan database.

## 📂 Struktur Folder

```text
database/
├── BerkasPengaturan.java
├── Database.java
├── OperasiDatabase.java
├── PengaturanDatabase.java
└── README.md
```

## 🔌 Bagian yang Menghubungkan ke PostgreSQL

Inti koneksinya ada di method `bukaKoneksi()` pada [`Database.java`](Database.java):

```java
private Connection bukaKoneksi(PengaturanDatabase tujuan) throws SQLException {

    Properties opsi = new Properties();
    opsi.setProperty("user", tujuan.pengguna());
    opsi.setProperty("password", tujuan.password());
    opsi.setProperty("connectTimeout", "5");  // Detik, agar tidak menunggu lama
    opsi.setProperty("socketTimeout", "30");
    opsi.setProperty("ApplicationName", "EcoCycle");

    return DriverManager.getConnection(tujuan.url(), opsi);
}
```

Baris terakhir adalah saat Java benar-benar masuk ke PostgreSQL. `DriverManager` memakai alamat dan akun yang diberikan, lalu mengembalikan objek `Connection`.

File lain mendukung proses tersebut:

| File | Tugasnya |
|---|---|
| [`pom.xml`](../../../../pom.xml) | Mengunduh driver PostgreSQL |
| [`koneksi.fxml`](../../resources/fxml/koneksi.fxml) | Tampilan form koneksi |
| [`KoneksiController.java`](../controller/KoneksiController.java) | Membaca form dan memulai koneksi |
| [`PengaturanDatabase.java`](PengaturanDatabase.java) | Menyimpan alamat dan akun, lalu menyusunnya menjadi alamat JDBC |
| [`Database.java`](Database.java) | Membuka koneksi, menjalankan transaksi, membuat tabel, dan menerjemahkan error |
| [`OperasiDatabase.java`](OperasiDatabase.java) | Bentuk pekerjaan yang dapat dititipkan ke `Database` |
| [`BerkasPengaturan.java`](BerkasPengaturan.java) | Mengingat isian koneksi di file `database.properties` |
| [`schema.sql`](../../resources/database/schema.sql) | Perintah untuk membuat tabel, view, dan katalog harga |

Class di package `repository` juga memakai koneksi, tetapi tidak membukanya sendiri. Koneksinya diterima dari `Database`.

## 🪜 Langkah Menghubungkan

### 1. Pastikan PostgreSQL berjalan

Di Windows, PostgreSQL biasanya menyala otomatis bersama komputer. Untuk memeriksanya, tekan Windows + R, buka `services.msc`, lalu cari `postgresql-x64-17`. Statusnya harus **Running**.

### 2. Buat database `ecocycle`

Langkah ini cukup dilakukan satu kali. Di pgAdmin, klik kanan **Databases**, pilih **Create**, lalu **Database...** Isi namanya, kemudian klik **Save**.

![Membuat database ecocycle di pgAdmin](../../../../screenshot/00-BuatDB.png)

Kolom **Comment** boleh dikosongkan. Tabel tidak perlu dibuat, karena aplikasi yang membuatnya.

### 3. Jalankan aplikasi

Dari direktori utama repository:

```powershell
cd src/project_ecocycle/pertemuan_14
mvn javafx:run
```

### 4. Isi form koneksi

![Form koneksi EcoCycle ke PostgreSQL](../../../../screenshot/01-Koneksi.png)

| Isian | Nilai | Keterangan |
|---|---|---|
| Host | `localhost` | PostgreSQL berada di komputer yang sama |
| Port | `5432` | Port bawaan PostgreSQL |
| Nama database | `ecocycle` | Harus sama dengan nama yang dibuat di pgAdmin |
| Nama pengguna | `postgres` | Pengguna bawaan PostgreSQL |
| Password | Milik masing-masing | Password yang dibuat ketika memasang PostgreSQL |

### 5. Klik Hubungkan

Jika berhasil, halaman Beranda terbuka. Bagian bawah menu menampilkan tulisan **Terhubung ke ecocycle di localhost**.

### 6. Periksa tabelnya di pgAdmin

Klik kanan database `ecocycle`, lalu pilih **Refresh**. Buka **Schemas**, **public**, kemudian **Tables**. Seharusnya ada lima tabel: `jenis_sampah`, `nasabah`, `penarikan`, `penjemputan`, dan `setoran`.

## 🔍 Yang Terjadi Setelah Tombol Hubungkan Diklik

```mermaid
flowchart TD
    A["Tombol Hubungkan diklik"] --> B["KoneksiController<br/>membaca isi form"]
    B --> C["PengaturanDatabase<br/>menyusun alamat JDBC"]
    C --> D["Database<br/>membuka koneksi"]
    D --> E{"Berhasil?"}
    E -- Ya --> F["schema.sql dijalankan<br/>dan tabel disiapkan"]
    F --> G["Halaman Beranda terbuka"]
    E -- Tidak --> H["Pesan kesalahan<br/>tampil di form"]
```

### 1. Maven menyediakan driver

Driver ditulis sebagai *dependency* di `pom.xml`. Nomor versinya disimpan di bagian `properties` pada file yang sama.

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>${postgresql.version}</version>
</dependency>
```

Tanpa driver ini, Java akan menampilkan error `No suitable driver found`.

### 2. Form dibaca menjadi satu objek

`bacaForm()` di `KoneksiController` mengumpulkan isi form ke dalam objek `PengaturanDatabase`:

```java
return new PengaturanDatabase(
    fieldHost.getText().trim(),
    port,
    fieldDatabase.getText().trim(),
    fieldPengguna.getText().trim(),
    fieldPassword.getText()
);
```

Isian yang salah, misalnya port berupa huruf, ditolak di tahap ini sebelum PostgreSQL dihubungi.

### 3. Alamat JDBC disusun

```java
public String url() {
    return "jdbc:postgresql://" + host + ":" + port + "/" + namaDatabase;
}
```

Dengan isian bawaan, hasilnya adalah:

```text
jdbc:postgresql://localhost:5432/ecocycle
```

### 4. Koneksi dibuka dan tabel disiapkan

```java
Database database = new Database(pengaturan);

if (buatDulu) {
    database.buatDatabase();
}

// Sekaligus menguji koneksi: gagal di sini berarti belum terhubung
database.siapkanTabel();
return Layanan.buat(database);
```

- `buatDulu` hanya bernilai `true` jika yang diklik adalah tombol **Buat database**.
- `siapkanTabel()` membuka koneksi melalui `bukaKoneksi()`, lalu menjalankan `schema.sql`.
- `Layanan.buat()` membuat semua service dan memberikan objek `Database` yang sama kepada masing-masing.

Kode ini dijalankan di thread terpisah oleh `TugasLatar`, sehingga jendela tidak macet selama menunggu PostgreSQL.

### 5. Isian disimpan dan halaman utama dibuka

Setelah berhasil, isian koneksi disimpan di `database.properties`, kemudian `EcoCycleApp` mengganti halaman koneksi dengan halaman utama.

## 💾 Contoh: Menyimpan Nasabah ke PostgreSQL

Setelah terhubung, semua halaman memakai jalur yang sama. Contohnya ketika tombol **Simpan nasabah** diklik:

**1. Controller** mengambil isi form, lalu meneruskannya ke service.

```java
() -> layanan.nasabah().simpan(id, nama, noHp, alamat),
```

**2. Service** memeriksa datanya dengan membuat objek `Nasabah`, lalu meminta koneksi melalui `database.jalankan()`.

```java
return database.jalankan(koneksi -> {
    if (id == 0) {
        repository.simpan(koneksi, nasabah);
    } else {
        repository.ubah(koneksi, nasabah);
    }

    return nasabah;
});
```

**3. Repository** mengirim perintah SQL. Setiap tanda tanya diisi dengan data dari form.

```java
String sql = """
    INSERT INTO nasabah (nama, no_hp, alamat)
    VALUES (?, NULLIF(?, ''), NULLIF(?, ''))
    """;

try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
    perintah.setString(1, data.getNama());
    perintah.setString(2, data.getNoHp());
    perintah.setString(3, data.getAlamat());
    perintah.executeUpdate();
}
```

**4. Database** menyimpan perubahan dengan `commit`. Jika terjadi kesalahan, perubahan dibatalkan dengan `rollback`.

```java
T hasil = operasi.jalankan(koneksi);
koneksi.commit();
return hasil;
```

Setelah itu, koneksi ditutup otomatis oleh `try-with-resources`.

### Membuktikan Datanya Tersimpan

Tambahkan satu nasabah melalui aplikasi. Di pgAdmin, klik database `ecocycle`, buka **Tools**, lalu **Query Tool**, dan jalankan:

```sql
SELECT id, nama, alamat, tanggal_daftar
FROM nasabah
ORDER BY id DESC;
```

Nasabah yang baru ditambahkan berada di baris pertama.

## 🩺 Jika Gagal Terhubung

PostgreSQL mengirim kode error yang disebut **SQLState**. Method `terjemahkan()` di `Database.java` mengubahnya menjadi pesan yang mudah dipahami:

| Kode | Pesan di aplikasi | Yang perlu diperiksa |
|---|---|---|
| `08001`, `08006` | PostgreSQL tidak dapat dihubungi | Service sudah berjalan, serta host dan port sudah benar |
| `28P01`, `28000`, `08004` | Nama pengguna atau password PostgreSQL salah | Password sama dengan yang dipakai di pgAdmin |
| `3D000` | Database belum ada | Klik **Buat database**, atau buat melalui pgAdmin |
| `42P04` | Database sudah ada | Klik **Hubungkan**, tidak perlu membuatnya lagi |

Masalah lain dibahas di bagian [Mengatasi Masalah](../../../../README.md#-mengatasi-masalah).

## 🔒 Keamanan Password

- Password tidak ditulis di dalam kode Java, tetapi diisi melalui form.
- Jika **Ingat password di komputer ini** dicentang, password disimpan sebagai teks biasa di `database.properties`.
- File tersebut sudah didaftarkan di `.gitignore`, sehingga tidak ikut terunggah ke GitHub.
- Jangan menampilkan isi `database.properties` di screenshot atau membagikannya kepada orang lain.

## 📚 Kesimpulan

Koneksi EcoCycle ke PostgreSQL hanya dibuka di `Database.java`. Form koneksi menyediakan alamat dan akunnya, sedangkan repository memakai koneksi itu untuk menjalankan SQL. Dengan susunan ini, perubahan pada cara terhubung cukup dilakukan di satu tempat.

Kembali ke [README EcoCycle Pertemuan 14](../../../../README.md).
