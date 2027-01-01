# 02 — JavaFX Controls

## 📌 Deskripsi

**JavaFX Controls** merupakan contoh program kedua pada materi Pertemuan 14 — JavaFX GUI.

Control adalah komponen yang dilihat dan digunakan pengguna, seperti input teks, dropdown, dan tombol. Pada contoh ini, berbagai control digunakan untuk membuat form data nasabah bank sampah **EcoCycle**.

Program juga menunjukkan cara membaca nilai dari setiap control ketika tombol **Tampilkan Data** diklik, serta cara mengembalikannya ke nilai awal melalui tombol **Reset Form**.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Mengenal berbagai control dasar JavaFX.
2. Menerima input teks menggunakan `TextField`, `PasswordField`, dan `TextArea`.
3. Menyediakan pilihan dropdown menggunakan `ComboBox` dan `ChoiceBox`.
4. Memilih tanggal menggunakan `DatePicker`.
5. Membuat pilihan tunggal menggunakan `RadioButton` dan `ToggleGroup`.
6. Membuat pilihan yang dapat dipilih bersamaan menggunakan `CheckBox`.
7. Membaca nilai dari setiap control.
8. Mengembalikan form ke nilai awal.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Package | `javafx.scene.control` |
| Layout | VBox dan HBox |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_02_javafx_controls/
├── JavaFXControlsDemo.java
├── 01-FormNasabah.png
├── 02-DataNasabah.png
└── README.md
```

Keterangan:

- `JavaFXControlsDemo.java` — Source code demonstrasi JavaFX Controls.
- `01-FormNasabah.png` — Screenshot form yang sudah diisi.
- `02-DataNasabah.png` — Screenshot setelah tombol Tampilkan Data diklik.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Label dan TextField

`Label` menampilkan teks, sedangkan `TextField` menerima input teks satu baris.

```java
Label labelNama = new Label("Nama Nasabah:");

TextField fieldNama = new TextField();
fieldNama.setPromptText("Contoh: Ilham Firmansyah");
```

`setPromptText()` menampilkan teks petunjuk selama input masih kosong. Teks petunjuk ini bukan isi dari input.

### 2. PasswordField

`PasswordField` bekerja seperti `TextField`, tetapi karakter yang diketik ditampilkan sebagai titik.

```java
PasswordField fieldPin = new PasswordField();
```

Isi aslinya tetap dapat dibaca program melalui `getText()`. Karena itu, contoh ini hanya menampilkan jumlah karakter PIN, bukan PIN-nya.

### 3. ComboBox

`ComboBox` menampilkan daftar pilihan dalam bentuk dropdown.

```java
ComboBox<String> comboJenis = new ComboBox<>();
comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
comboJenis.setValue("Kertas");
```

`<String>` menunjukkan bahwa setiap pilihan bertipe `String`. Method `setValue()` menentukan pilihan awal.

### 4. ChoiceBox

`ChoiceBox` juga berupa dropdown, tetapi lebih sederhana dan cocok untuk pilihan yang sedikit.

```java
ChoiceBox<String> choicePembayaran = new ChoiceBox<>();
choicePembayaran.getItems().addAll("Tunai", "Transfer");
choicePembayaran.setValue("Tunai");
```

### 5. DatePicker

`DatePicker` digunakan untuk memilih tanggal dari kalender. Nilainya bertipe `LocalDate`.

```java
DatePicker pickerTanggal = new DatePicker(LocalDate.now());
pickerTanggal.setEditable(false);
```

`LocalDate.now()` mengisi tanggal hari ini. `setEditable(false)` membuat tanggal hanya dapat dipilih dari kalender, sehingga pengguna tidak dapat mengetik format yang salah.

### 6. RadioButton dan ToggleGroup

`RadioButton` digunakan untuk pilihan tunggal. Agar hanya satu yang dapat dipilih, semua radio button harus dimasukkan ke `ToggleGroup` yang sama.

```java
ToggleGroup groupStatus = new ToggleGroup();
radioBaru.setToggleGroup(groupStatus);
radioLama.setToggleGroup(groupStatus);
radioBaru.setSelected(true);
```

### 7. CheckBox

`CheckBox` digunakan untuk pilihan yang berdiri sendiri, sehingga boleh dipilih lebih dari satu atau tidak dipilih sama sekali.

```java
CheckBox checkJemput = new CheckBox("Penjemputan");
CheckBox checkNotifikasi = new CheckBox("Notifikasi");
```

### 8. TextArea

`TextArea` menerima teks beberapa baris.

```java
TextArea areaAlamat = new TextArea();
areaAlamat.setPrefRowCount(3);
areaAlamat.setWrapText(true);
```

`setPrefRowCount(3)` mengatur tinggi area sekitar tiga baris, sedangkan `setWrapText(true)` membuat teks panjang turun ke baris berikutnya.

### 9. Button

`Button` menjalankan aksi ketika diklik.

```java
Button buttonTampilkan = new Button("Tampilkan Data");
Button buttonReset = new Button("Reset Form");
```

### 10. Membaca Nilai Control

Setiap control memiliki cara membaca nilai yang berbeda:

| Control | Method | Hasil |
|---|---|---|
| `TextField`, `PasswordField`, `TextArea` | `getText()` | `String` |
| `ComboBox<String>`, `ChoiceBox<String>` | `getValue()` | `String` |
| `DatePicker` | `getValue()` | `LocalDate` |
| `CheckBox` | `isSelected()` | `boolean` |
| `ToggleGroup` | `getSelectedToggle()` | `Toggle` yang sedang dipilih |

### 11. Perbandingan dengan Java Swing

| Java Swing | JavaFX |
|---|---|
| `JTextField` | `TextField` |
| `JPasswordField` | `PasswordField` |
| `JComboBox` | `ComboBox` atau `ChoiceBox` |
| `JRadioButton` dan `ButtonGroup` | `RadioButton` dan `ToggleGroup` |
| `JCheckBox` | `CheckBox` |
| `JTextArea` dan `JScrollPane` | `TextArea` (scroll sudah tersedia) |
| Tidak tersedia bawaan | `DatePicker` |

## 💻 Source Code

File: `JavaFXControlsDemo.java`

```java
package _02_javafx_controls;

import java.time.LocalDate; // Tipe data tanggal yang dipakai DatePicker

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXControlsDemo extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Label dan TextField: input teks satu baris
        Label labelNama = new Label("Nama Nasabah:");

        TextField fieldNama = new TextField();
        fieldNama.setPromptText("Contoh: Ilham Firmansyah"); // Teks petunjuk saat input masih kosong

        // 2. PasswordField: sama seperti TextField, tetapi isinya disamarkan
        Label labelPin = new Label("PIN Nasabah:");

        PasswordField fieldPin = new PasswordField();
        fieldPin.setPromptText("Masukkan PIN");

        // 3. ComboBox: daftar pilihan dropdown
        Label labelJenis = new Label("Jenis Sampah:");

        ComboBox<String> comboJenis = new ComboBox<>();
        comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
        comboJenis.setValue("Kertas"); // Pilihan awal

        // 4. ChoiceBox: dropdown yang lebih sederhana untuk pilihan yang sedikit
        Label labelPembayaran = new Label("Metode Pembayaran:");

        ChoiceBox<String> choicePembayaran = new ChoiceBox<>();
        choicePembayaran.getItems().addAll("Tunai", "Transfer");
        choicePembayaran.setValue("Tunai");

        // 5. DatePicker: memilih tanggal dari kalender
        Label labelTanggal = new Label("Tanggal Setoran:");

        DatePicker pickerTanggal = new DatePicker(LocalDate.now());
        pickerTanggal.setEditable(false); // Tanggal hanya dipilih dari kalender, tidak diketik

        // 6. RadioButton dan ToggleGroup: hanya satu yang dapat dipilih
        Label labelStatus = new Label("Status Nasabah:");

        RadioButton radioBaru = new RadioButton("Nasabah Baru");
        RadioButton radioLama = new RadioButton("Nasabah Lama");

        ToggleGroup groupStatus = new ToggleGroup();
        radioBaru.setToggleGroup(groupStatus);
        radioLama.setToggleGroup(groupStatus);
        radioBaru.setSelected(true);

        HBox boxStatus = new HBox(15, radioBaru, radioLama);

        // 7. CheckBox: boleh dipilih lebih dari satu
        Label labelLayanan = new Label("Layanan Tambahan:");

        CheckBox checkJemput = new CheckBox("Penjemputan");
        CheckBox checkNotifikasi = new CheckBox("Notifikasi");

        HBox boxLayanan = new HBox(15, checkJemput, checkNotifikasi);

        // 8. TextArea: input teks beberapa baris
        Label labelAlamat = new Label("Alamat Nasabah:");

        TextArea areaAlamat = new TextArea();
        areaAlamat.setPromptText("Tulis alamat lengkap");
        areaAlamat.setPrefRowCount(3);
        areaAlamat.setWrapText(true); // Teks panjang otomatis turun ke baris berikutnya

        // 9. Button: menjalankan aksi ketika diklik
        Button buttonTampilkan = new Button("Tampilkan Data");
        Button buttonReset = new Button("Reset Form");

        HBox boxTombol = new HBox(10, buttonTampilkan, buttonReset);
        boxTombol.setAlignment(Pos.CENTER);

        // Label untuk menampilkan data yang dibaca dari form
        Label labelHasil = new Label("Data form akan tampil di sini.");
        labelHasil.setWrapText(true);

        // 10. Membaca nilai setiap control
        buttonTampilkan.setOnAction(event -> {

            // getSelectedToggle() mengembalikan pilihan yang aktif di dalam group
            RadioButton radioDipilih =
                (RadioButton) groupStatus.getSelectedToggle();

            labelHasil.setText(
                "Nama: " + fieldNama.getText()
                + "\nPIN: " + fieldPin.getText().length() + " karakter"
                + "\nJenis Sampah: " + comboJenis.getValue()
                + "\nPembayaran: " + choicePembayaran.getValue()
                + "\nTanggal: " + pickerTanggal.getValue()
                + "\nStatus: " + radioDipilih.getText()
                + "\nPenjemputan: " + (checkJemput.isSelected() ? "Ya" : "Tidak")
                + "\nNotifikasi: " + (checkNotifikasi.isSelected() ? "Ya" : "Tidak")
                + "\nAlamat: " + areaAlamat.getText()
            );
        });

        // 11. Mengembalikan setiap control ke nilai awal
        buttonReset.setOnAction(event -> {

            fieldNama.clear();
            fieldPin.clear();
            comboJenis.setValue("Kertas");
            choicePembayaran.setValue("Tunai");
            pickerTanggal.setValue(LocalDate.now());
            radioBaru.setSelected(true);
            checkJemput.setSelected(false);
            checkNotifikasi.setSelected(false);
            areaAlamat.clear();

            labelHasil.setText("Data form akan tampil di sini.");
        });

        // 12. Menyusun control ke dalam dua kolom
        // Layout dibahas lebih lengkap pada materi 03
        VBox kolomKiri = new VBox(
            8,
            labelNama, fieldNama,
            labelPin, fieldPin,
            labelJenis, comboJenis,
            labelPembayaran, choicePembayaran,
            labelTanggal, pickerTanggal
        );
        kolomKiri.setPrefWidth(320);

        VBox kolomKanan = new VBox(
            8,
            labelStatus, boxStatus,
            labelLayanan, boxLayanan,
            labelAlamat, areaAlamat,
            labelHasil
        );
        kolomKanan.setPrefWidth(320);

        HBox form = new HBox(30, kolomKiri, kolomKanan);
        form.setAlignment(Pos.TOP_CENTER);

        VBox root = new VBox(20, form, boxTombol);
        root.setPadding(new Insets(20));

        // 13. Membuat Scene dan menampilkan Stage
        Scene scene = new Scene(root, 720, 480);

        stage.setTitle("Belajar JavaFX - JavaFX Controls");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Menampilkan Data Form

```java
buttonTampilkan.setOnAction(event -> {

    RadioButton radioDipilih =
        (RadioButton) groupStatus.getSelectedToggle();

    labelHasil.setText(
        "Nama: " + fieldNama.getText()
        // ...
    );
});
```

Ketika tombol diklik, program membaca nilai setiap control, menggabungkannya, lalu menampilkannya melalui `labelHasil`.

`getSelectedToggle()` mengembalikan tipe `Toggle`. Karena yang dibutuhkan adalah teks dari radio button, hasilnya diubah terlebih dahulu menjadi `RadioButton` melalui **casting**.

### 2. Mengubah Nilai CheckBox Menjadi Teks

```java
"\nPenjemputan: " + (checkJemput.isSelected() ? "Ya" : "Tidak")
```

`isSelected()` menghasilkan `true` atau `false`. Operator ternary mengubahnya menjadi `Ya` atau `Tidak` agar mudah dibaca.

### 3. Mengosongkan Form

```java
fieldNama.clear();
comboJenis.setValue("Kertas");
pickerTanggal.setValue(LocalDate.now());
radioBaru.setSelected(true);
checkJemput.setSelected(false);
```

Input teks dikosongkan dengan `clear()`, sedangkan control pilihan dikembalikan ke nilai awalnya.

### 4. Menyusun Form Menjadi Dua Kolom

```java
HBox form = new HBox(30, kolomKiri, kolomKanan);
VBox root = new VBox(20, form, boxTombol);
```

Setiap kolom merupakan sebuah `VBox`. Kedua kolom ditempatkan berdampingan menggunakan `HBox`, lalu tombol diletakkan di bawahnya. Layout akan dibahas lebih lengkap pada materi 03.

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run "-Dmain.class=_02_javafx_controls.JavaFXControlsDemo"
```

Bagian `-Dmain.class` menentukan contoh yang dijalankan. Tanda kutip diperlukan agar perintah terbaca dengan benar di PowerShell.

## 📸 Hasil Program

### 1. Form Nasabah

![Form Nasabah](01-FormNasabah.png)

Form sudah diisi, tetapi tombol belum diklik. PIN ditampilkan sebagai titik karena menggunakan `PasswordField`.

### 2. Data Nasabah

![Data Nasabah](02-DataNasabah.png)

Setelah tombol **Tampilkan Data** diklik, nilai setiap control tampil di bawah kolom alamat.

Perhatikan bagian tanggal: `DatePicker` menampilkan `31/12/2026`, sedangkan hasilnya `2026-12-31`. Keduanya adalah tanggal yang sama. `DatePicker` mengikuti format tanggal pada perangkat, sedangkan `LocalDate` yang diubah menjadi teks memakai format tahun-bulan-tanggal.

## 🧪 Latihan

1. Tambahkan pilihan `Logam` pada `ComboBox` jenis sampah.
2. Tambahkan `TextField` untuk nomor telepon, lalu tampilkan nilainya bersama data lain.
3. Tambahkan `CheckBox` baru bernama `Poin Reward`, dan pastikan pilihannya ikut kembali kosong saat form di-reset.

## 📝 Kesimpulan

JavaFX menyediakan control sesuai jenis input yang dibutuhkan: teks, pilihan tunggal, pilihan ganda, dropdown, dan tanggal. Memilih control yang tepat membantu mengurangi kesalahan input.

Form pada contoh ini belum memeriksa input yang kosong. Validasi akan dipelajari pada materi Event Handling. Sebelum itu, materi berikutnya adalah [03 — Layout Panes](../_03_layout_panes/README.md), yaitu cara menyusun komponen di dalam jendela.

Materi sebelumnya: [01 — Hello JavaFX](../_01_hello_javafx/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 02 — JavaFX Controls  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
