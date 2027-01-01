# 06 — Dialog dan Alert

## 📌 Deskripsi

**Dialog dan Alert** merupakan contoh program keenam pada materi Pertemuan 14 — JavaFX GUI.

Dialog adalah jendela kecil yang muncul di atas jendela utama untuk menampilkan pesan, meminta input, atau meminta konfirmasi. Alert adalah jenis dialog yang sudah disiapkan JavaFX untuk menampilkan pesan.

Program ini mengelola daftar nasabah **EcoCycle**. Pengguna dapat menambah nasabah, mengubah layanan, dan menghapus nasabah melalui dialog.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Menampilkan pesan menggunakan `Alert`.
2. Membedakan `AlertType` INFORMATION, WARNING, ERROR, dan CONFIRMATION.
3. Meminta input teks menggunakan `TextInputDialog`.
4. Meminta pengguna memilih menggunakan `ChoiceDialog`.
5. Membaca hasil dialog melalui `Optional`.
6. Meminta konfirmasi sebelum menghapus data.
7. Membuat teks tombol sendiri menggunakan `ButtonType`.
8. Mencegah jendela tertutup tanpa konfirmasi.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Komponen Utama | Alert, TextInputDialog, ChoiceDialog, dan ListView |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_06_dialog_alert/
├── DialogAlertDemo.java
├── Nasabah.java
├── 01-TampilanAwal.png
├── 02-Peringatan.png
├── 03-TambahNasabah.png
├── 04-Informasi.png
├── 05-UbahLayanan.png
├── 06-GagalMenghapus.png
├── 07-KonfirmasiHapus.png
└── README.md
```

Keterangan:

- `DialogAlertDemo.java` — Source code tampilan dan seluruh dialog.
- `Nasabah.java` — Class data untuk satu nasabah.
- `01-TampilanAwal.png` — Screenshot daftar nasabah saat aplikasi dibuka.
- `02-Peringatan.png` — Screenshot Alert WARNING.
- `03-TambahNasabah.png` — Screenshot TextInputDialog.
- `04-Informasi.png` — Screenshot Alert INFORMATION.
- `05-UbahLayanan.png` — Screenshot ChoiceDialog.
- `06-GagalMenghapus.png` — Screenshot Alert ERROR.
- `07-KonfirmasiHapus.png` — Screenshot Alert CONFIRMATION.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Jenis Dialog

| Dialog | Fungsi | Hasil |
|---|---|---|
| `Alert` | Menampilkan pesan atau konfirmasi | `Optional<ButtonType>` |
| `TextInputDialog` | Meminta satu input teks | `Optional<String>` |
| `ChoiceDialog<T>` | Meminta satu pilihan dari daftar | `Optional<T>` |

### 2. AlertType

| AlertType | Digunakan Ketika | Contoh pada Program |
|---|---|---|
| `INFORMATION` | Memberi tahu bahwa proses berhasil | Nasabah berhasil ditambahkan |
| `WARNING` | Ada yang perlu diperhatikan pengguna | Belum memilih nasabah |
| `ERROR` | Proses tidak dapat dilakukan | Nasabah masih memiliki saldo |
| `CONFIRMATION` | Membutuhkan persetujuan pengguna | Menghapus nasabah |

### 3. showAndWait()

```java
Optional<String> hasil = dialog.showAndWait();
```

`showAndWait()` menampilkan dialog, lalu menunggu sampai dialog ditutup. Baris kode berikutnya baru dijalankan setelah pengguna memberikan jawaban.

### 4. Optional

Pengguna dapat membatalkan dialog, sehingga hasilnya bisa saja tidak ada. Karena itu, hasil dialog dibungkus dengan `Optional`.

```java
if (hasil.isEmpty()) {
    return;
}

String nama = hasil.get().trim();
```

Jika pengguna hanya perlu ditangani ketika menekan OK, `ifPresent()` lebih ringkas:

```java
dialog.showAndWait().ifPresent(layanan -> {
    nasabah.setLayanan(layanan);
    daftarNasabah.refresh();
});
```

**Perhatikan:** menekan Cancel dan menekan OK dengan input kosong adalah dua hal berbeda. Cancel menghasilkan `Optional` kosong, sedangkan OK dengan input kosong menghasilkan teks `""`. Karena itu, nama tetap perlu diperiksa dengan `isEmpty()`.

### 5. Bagian-Bagian Dialog

| Method | Bagian yang Diatur |
|---|---|
| `setTitle()` | Judul jendela dialog |
| `setHeaderText()` | Teks utama di bagian atas |
| `setContentText()` | Keterangan atau label input |
| `initOwner()` | Jendela pemilik dialog |

`initOwner(jendelaUtama)` membuat dialog selalu tampil di atas jendela utama. Jika header tidak dibutuhkan, gunakan `setHeaderText(null)`.

### 6. ListView

`ListView` menampilkan data dalam bentuk daftar. Teks setiap baris diambil dari method `toString()` milik objeknya.

```java
@Override
public String toString() {
    return nama + "  |  " + layanan + "  |  Saldo " + getSaldoRupiah();
}
```

`ListView` cocok untuk daftar sederhana. Jika data memiliki banyak kolom, gunakan `TableView` seperti pada materi 05.

### 7. Perbandingan dengan Java Swing

| Java Swing | JavaFX |
|---|---|
| `JOptionPane.showMessageDialog()` | `Alert` INFORMATION, WARNING, atau ERROR |
| `JOptionPane.showConfirmDialog()` | `Alert` CONFIRMATION |
| `JOptionPane.showInputDialog()` | `TextInputDialog` |
| `showInputDialog()` dengan daftar pilihan | `ChoiceDialog` |
| Hasil `null` ketika dibatalkan | `Optional` kosong ketika dibatalkan |

## 💻 Source Code

### File: `Nasabah.java`

```java
package _06_dialog_alert;

public class Nasabah {

    private final String nama;
    private final double saldo;
    private String layanan;

    public Nasabah(String nama, String layanan, double saldo) {
        this.nama = nama;
        this.layanan = layanan;
        this.saldo = saldo;
    }

    public String getNama() {
        return nama;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getLayanan() {
        return layanan;
    }

    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    public String getSaldoRupiah() {
        return "Rp" + String.format("%,.0f", saldo).replace(',', '.');
    }

    // ListView memakai toString() untuk menampilkan setiap objek
    @Override
    public String toString() {
        return nama + "  |  " + layanan + "  |  Saldo " + getSaldoRupiah();
    }
}
```

### File: `DialogAlertDemo.java`

```java
package _06_dialog_alert;

import java.util.Optional;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DialogAlertDemo extends Application {

    private final ListView<Nasabah> daftarNasabah = new ListView<>();

    // Jendela utama disimpan agar dialog selalu tampil di atasnya
    private Stage jendelaUtama;

    @Override
    public void start(Stage stage) {

        jendelaUtama = stage;

        // Data contoh
        daftarNasabah.getItems().addAll(
            new Nasabah("Budi Santoso", "Dijemput", 25000),
            new Nasabah("Siti Aminah", "Antar Sendiri", 0),
            new Nasabah("Andi Pratama", "Dijemput", 12000)
        );

        Button buttonTambah = new Button("Tambah Nasabah");
        Button buttonLayanan = new Button("Ubah Layanan");
        Button buttonHapus = new Button("Hapus Nasabah");

        buttonTambah.setOnAction(event -> tambahNasabah());
        buttonLayanan.setOnAction(event -> ubahLayanan());
        buttonHapus.setOnAction(event -> hapusNasabah());

        HBox boxTombol = new HBox(
            10, buttonTambah, buttonLayanan, buttonHapus
        );

        VBox root = new VBox(
            15, new Label("Daftar Nasabah EcoCycle:"), daftarNasabah, boxTombol
        );
        root.setPadding(new Insets(20));
        VBox.setVgrow(daftarNasabah, Priority.ALWAYS);

        // 6. Meminta konfirmasi ketika jendela akan ditutup
        stage.setOnCloseRequest(event -> {

            boolean yakin = mintaKonfirmasi(
                "Keluar", "Keluar dari aplikasi?",
                "Perubahan data tidak disimpan.", "Keluar"
            );

            if (!yakin) {
                event.consume(); // Membatalkan penutupan jendela
            }
        });

        Scene scene = new Scene(root, 520, 360);

        stage.setTitle("Belajar JavaFX - Dialog dan Alert");
        stage.setScene(scene);
        stage.show();
    }

    // 1. TextInputDialog: meminta satu input teks
    private void tambahNasabah() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.initOwner(jendelaUtama);
        dialog.setTitle("Tambah Nasabah");
        dialog.setHeaderText("Masukkan nama nasabah baru");
        dialog.setContentText("Nama:");

        // showAndWait() menunggu sampai dialog ditutup
        Optional<String> hasil = dialog.showAndWait();

        // Optional kosong berarti pengguna membatalkan dialog
        if (hasil.isEmpty()) {
            return;
        }

        String nama = hasil.get().trim();

        if (nama.isEmpty()) {
            tampilkanAlert(
                AlertType.WARNING, "Peringatan",
                "Nama nasabah tidak boleh kosong!"
            );
            return;
        }

        daftarNasabah.getItems().add(new Nasabah(nama, "Antar Sendiri", 0));

        tampilkanAlert(
            AlertType.INFORMATION, "Informasi",
            "Nasabah " + nama + " berhasil ditambahkan."
        );
    }

    // 2. ChoiceDialog: meminta pengguna memilih satu dari beberapa pilihan
    private void ubahLayanan() {

        Nasabah nasabah = ambilNasabahDipilih();

        if (nasabah == null) {
            return;
        }

        // Parameter pertama adalah pilihan awal, sisanya adalah daftar pilihan
        ChoiceDialog<String> dialog = new ChoiceDialog<>(
            nasabah.getLayanan(), "Antar Sendiri", "Dijemput"
        );
        dialog.initOwner(jendelaUtama);
        dialog.setTitle("Ubah Layanan");
        dialog.setHeaderText("Pilih layanan untuk " + nasabah.getNama());
        dialog.setContentText("Layanan:");

        // ifPresent() hanya dijalankan jika pengguna menekan OK
        dialog.showAndWait().ifPresent(layanan -> {
            nasabah.setLayanan(layanan);
            daftarNasabah.refresh(); // Menampilkan ulang data yang berubah
        });
    }

    // 3. Alert ERROR dan CONFIRMATION sebelum data dihapus
    private void hapusNasabah() {

        Nasabah nasabah = ambilNasabahDipilih();

        if (nasabah == null) {
            return;
        }

        if (nasabah.getSaldo() > 0) {
            tampilkanAlert(
                AlertType.ERROR, "Gagal Menghapus",
                nasabah.getNama() + " masih memiliki saldo "
                + nasabah.getSaldoRupiah() + "."
            );
            return;
        }

        boolean yakin = mintaKonfirmasi(
            "Hapus Nasabah", "Hapus " + nasabah.getNama() + "?",
            "Data yang dihapus tidak dapat dikembalikan.", "Hapus"
        );

        if (yakin) {
            daftarNasabah.getItems().remove(nasabah);
            daftarNasabah.getSelectionModel().clearSelection();
        }
    }

    // Mengembalikan null dan menampilkan peringatan jika belum ada yang dipilih
    private Nasabah ambilNasabahDipilih() {

        Nasabah nasabah = daftarNasabah.getSelectionModel().getSelectedItem();

        if (nasabah == null) {
            tampilkanAlert(
                AlertType.WARNING, "Peringatan",
                "Pilih nasabah terlebih dahulu!"
            );
        }

        return nasabah;
    }

    // 4. Alert: menampilkan pesan, jenisnya ditentukan oleh AlertType
    private void tampilkanAlert(AlertType jenis, String judul, String pesan) {

        Alert alert = new Alert(jenis);
        alert.initOwner(jendelaUtama);
        alert.setTitle(judul);
        alert.setHeaderText(null); // Tidak memakai bagian header
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    // 5. Alert CONFIRMATION dengan teks tombol buatan sendiri
    private boolean mintaKonfirmasi(
            String judul, String pertanyaan, String keterangan, String teksSetuju) {

        ButtonType tombolSetuju = new ButtonType(teksSetuju, ButtonData.OK_DONE);
        ButtonType tombolBatal = new ButtonType("Batal", ButtonData.CANCEL_CLOSE);

        Alert alert = new Alert(
            AlertType.CONFIRMATION, keterangan, tombolSetuju, tombolBatal
        );
        alert.initOwner(jendelaUtama);
        alert.setTitle(judul);
        alert.setHeaderText(pertanyaan);

        Optional<ButtonType> hasil = alert.showAndWait();

        return hasil.isPresent() && hasil.get() == tombolSetuju;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Method tampilkanAlert()

```java
private void tampilkanAlert(AlertType jenis, String judul, String pesan) {
```

Alert INFORMATION, WARNING, dan ERROR hanya berbeda pada jenis, judul, dan pesannya. Karena itu, ketiganya dibuat melalui satu method dengan parameter `AlertType`. Ikon dialog mengikuti jenisnya secara otomatis.

### 2. Memeriksa Nasabah yang Dipilih

```java
Nasabah nasabah = ambilNasabahDipilih();

if (nasabah == null) {
    return;
}
```

`ambilNasabahDipilih()` digunakan oleh tombol Ubah Layanan dan Hapus Nasabah. Jika belum ada yang dipilih, method menampilkan peringatan dan mengembalikan `null`, sehingga proses berikutnya dihentikan.

### 3. Menampilkan Ulang Data

```java
nasabah.setLayanan(layanan);
daftarNasabah.refresh();
```

Yang berubah adalah isi objek, bukan isi daftar. `ListView` tidak mengetahui perubahan tersebut, sehingga perlu diminta menampilkan ulang dengan `refresh()`.

### 4. Tombol Buatan Sendiri

```java
ButtonType tombolSetuju = new ButtonType(teksSetuju, ButtonData.OK_DONE);
ButtonType tombolBatal = new ButtonType("Batal", ButtonData.CANCEL_CLOSE);
```

Teks tombol seperti **Hapus** dan **Batal** lebih jelas daripada OK dan Cancel. `ButtonData` memberi tahu JavaFX peran tombol tersebut. Dengan `CANCEL_CLOSE`, menekan **Esc** atau menutup dialog dianggap sama dengan Batal.

### 5. Konfirmasi Sebelum Menghapus

```java
return hasil.isPresent() && hasil.get() == tombolSetuju;
```

Method `mintaKonfirmasi()` hanya mengembalikan `true` jika pengguna benar-benar menekan tombol setuju. Data tidak dihapus untuk jawaban lainnya.

### 6. Mencegah Jendela Tertutup

```java
if (!yakin) {
    event.consume();
}
```

`setOnCloseRequest()` dijalankan ketika pengguna menutup jendela utama. `event.consume()` membatalkan event tersebut, sehingga jendela tetap terbuka.

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run "-Dmain.class=_06_dialog_alert.DialogAlertDemo"
```

## 📸 Hasil Program

### 1. Tampilan Awal

![Tampilan Awal](01-TampilanAwal.png)

Daftar berisi tiga nasabah contoh beserta layanan dan saldonya.

### 2. Peringatan

![Alert Peringatan](02-Peringatan.png)

Tombol **Hapus Nasabah** diklik tanpa memilih nasabah, sehingga muncul Alert WARNING.

### 3. Tambah Nasabah

![TextInputDialog Tambah Nasabah](03-TambahNasabah.png)

`TextInputDialog` meminta nama nasabah baru.

### 4. Informasi

![Alert Informasi](04-Informasi.png)

Setelah tombol OK ditekan, nasabah masuk ke daftar dan Alert INFORMATION ditampilkan.

### 5. Ubah Layanan

![ChoiceDialog Ubah Layanan](05-UbahLayanan.png)

`ChoiceDialog` menampilkan pilihan layanan untuk Siti Aminah. Layanan diubah menjadi **Dijemput**.

### 6. Gagal Menghapus

![Alert Gagal Menghapus](06-GagalMenghapus.png)

Budi Santoso masih memiliki saldo Rp25.000, sehingga penghapusan ditolak dengan Alert ERROR. Di belakang dialog terlihat layanan Siti Aminah sudah berubah menjadi Dijemput.

### 7. Konfirmasi Hapus

![Alert Konfirmasi Hapus](07-KonfirmasiHapus.png)

Saldo Siti Aminah Rp0, sehingga dapat dihapus. Program meminta konfirmasi terlebih dahulu dengan tombol **Hapus** dan **Batal**.

## 🧪 Latihan

1. Tampilkan Alert INFORMATION setelah nasabah berhasil dihapus.
2. Tolak nama nasabah yang sudah ada di dalam daftar dengan Alert WARNING.
3. Tambahkan layanan baru bernama `Ambil di Pos` pada `ChoiceDialog`.

## 📝 Kesimpulan

`Alert` digunakan untuk menyampaikan pesan, `TextInputDialog` untuk meminta teks, dan `ChoiceDialog` untuk meminta pilihan. Hasil dialog dibaca melalui `Optional` karena pengguna selalu dapat membatalkannya.

Gunakan dialog seperlunya. Terlalu banyak dialog dapat mengganggu pengguna, sehingga konfirmasi sebaiknya dipakai untuk tindakan penting, seperti menghapus data.

Pada materi berikutnya, [07 — CSS Styling](../_07_css_styling/README.md), tampilan aplikasi akan dipercantik menggunakan CSS.

Materi sebelumnya: [05 — TableView](../_05_tableview/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 06 — Dialog dan Alert  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
