# 04 — Event Handling

## 📌 Deskripsi

**Event Handling** merupakan contoh program keempat pada materi Pertemuan 14 — JavaFX GUI.

Event adalah kejadian yang terjadi pada aplikasi, misalnya tombol diklik, mouse bergerak, atau tombol keyboard ditekan. Event handling adalah cara program merespons kejadian tersebut.

Program ini berupa form setoran sampah **EcoCycle** dengan panel **Riwayat Event**. Setiap kejadian yang ditangani program dicatat pada panel tersebut, sehingga urutan event dapat diamati secara langsung.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Memahami konsep event, event source, dan event handler.
2. Menangani `ActionEvent` pada `Button`, `TextField`, dan `ComboBox`.
3. Memantau perubahan input menggunakan `ChangeListener`.
4. Menangani `MouseEvent` ketika mouse masuk dan keluar dari komponen.
5. Menangani `KeyEvent` ketika tombol keyboard ditekan.
6. Menulis event handler menggunakan lambda expression.
7. Memeriksa input sebelum data diproses.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Framework GUI | JavaFX 25 |
| Build Tool | Apache Maven |
| Event | ActionEvent, MouseEvent, KeyEvent, dan ChangeListener |
| Layout | HBox, VBox, dan GridPane |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_04_event_handling/
├── EventHandlingDemo.java
├── 01-ValidasiInput.png
├── 02-SetoranTercatat.png
├── 03-ResetForm.png
└── README.md
```

Keterangan:

- `EventHandlingDemo.java` — Source code demonstrasi Event Handling.
- `01-ValidasiInput.png` — Screenshot pesan kesalahan ketika nama kosong.
- `02-SetoranTercatat.png` — Screenshot setoran yang berhasil dicatat.
- `03-ResetForm.png` — Screenshot setelah form dikosongkan dengan tombol Esc.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Dipelajari

### 1. Konsep Event Handling

| Istilah | Arti | Contoh |
|---|---|---|
| Event source | Komponen tempat event terjadi | `buttonSimpan` |
| Event | Kejadian yang terjadi | Tombol diklik |
| Event handler | Kode yang dijalankan sebagai respons | `simpanSetoran()` |

```text
Pengguna klik tombol → JavaFX membuat ActionEvent → event handler dijalankan
```

### 2. Event yang Digunakan

| Event | Terjadi Ketika | Method |
|---|---|---|
| `ActionEvent` pada `Button` | Tombol diklik | `setOnAction()` |
| `ActionEvent` pada `TextField` | Enter ditekan | `setOnAction()` |
| `ActionEvent` pada `ComboBox` | Pilihan berubah | `setOnAction()` |
| `MouseEvent` | Mouse masuk atau keluar dari komponen | `setOnMouseEntered()`, `setOnMouseExited()` |
| `KeyEvent` | Tombol keyboard ditekan | `setOnKeyPressed()` |

### 3. ActionEvent

`ActionEvent` mewakili aksi utama sebuah komponen. Method yang digunakan sama, yaitu `setOnAction()`, tetapi pemicunya berbeda untuk setiap komponen.

```java
fieldBerat.setOnAction(event -> {
    catat("ActionEvent: Enter pada input berat");
    simpanSetoran();
});
```

Tombol Simpan dan Enter pada input berat memanggil method yang sama, yaitu `simpanSetoran()`. Dengan begitu, kode penyimpanan cukup ditulis satu kali.

### 4. ChangeListener

`ChangeListener` memantau perubahan nilai sebuah **property**. Pada contoh ini, yang dipantau adalah isi input berat.

```java
fieldBerat.textProperty().addListener(
    (observable, nilaiLama, nilaiBaru) -> {
        // ...
        perbaruiTotal();
    }
);
```

| Parameter | Isi |
|---|---|
| `observable` | Property yang dipantau |
| `nilaiLama` | Nilai sebelum berubah |
| `nilaiBaru` | Nilai setelah berubah |

Listener dijalankan setiap kali isi input berubah, sehingga estimasi total langsung diperbarui saat pengguna mengetik.

### 5. MouseEvent

```java
tombol.setOnMouseExited(event -> labelPetunjuk.setText(PETUNJUK_AWAL));
```

`setOnMouseEntered()` dijalankan ketika mouse masuk ke area tombol, sedangkan `setOnMouseExited()` dijalankan ketika mouse keluar. Keduanya digunakan untuk menampilkan petunjuk tombol.

### 6. KeyEvent

```java
scene.setOnKeyPressed(event -> {
    if (event.getCode() == KeyCode.ESCAPE) {
        catat("KeyEvent: tombol Esc ditekan");
        resetForm();
    }
});
```

`getCode()` menunjukkan tombol keyboard yang ditekan.

Handler dipasang pada `Scene`, bukan pada setiap input. Event keyboard diterima lebih dahulu oleh komponen yang aktif, kemudian diteruskan ke wadah di atasnya sampai ke `Scene`. Proses ini disebut **event bubbling**. Karena itu, tombol Esc tetap berfungsi ketika kursor berada di input mana pun.

### 7. Lambda Expression

Event handler pada contoh ini ditulis menggunakan lambda expression.

```java
buttonSimpan.setOnAction(event -> {
    catat("ActionEvent: tombol Simpan diklik");
    simpanSetoran();
});
```

`event` adalah data tentang kejadian tersebut, sedangkan kode di antara `{ }` adalah respons yang dijalankan.

### 8. Perbandingan dengan Java Swing

| Java Swing | JavaFX |
|---|---|
| `addActionListener()` | `setOnAction()` |
| `MouseListener` | `setOnMouseEntered()`, `setOnMouseClicked()`, dan lainnya |
| `KeyListener` | `setOnKeyPressed()` |
| `DocumentListener` | `textProperty().addListener()` |
| Satu `actionPerformed()` yang memeriksa `getSource()` | Handler terpisah untuk setiap komponen |

## 💻 Source Code

File: `EventHandlingDemo.java`

```java
package _04_event_handling;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class EventHandlingDemo extends Application {

    private static final String PETUNJUK_AWAL =
        "Enter pada input berat = simpan, Esc = reset.";

    // Control dijadikan atribut karena dipakai oleh beberapa method
    private final TextField fieldNama = new TextField();
    private final ComboBox<String> comboJenis = new ComboBox<>();
    private final TextField fieldBerat = new TextField();

    private final Label labelTotal = new Label("Rp0");
    private final Label labelPesan = new Label();
    private final Label labelPetunjuk = new Label(PETUNJUK_AWAL);
    private final TextArea areaRiwayat = new TextArea();

    @Override
    public void start(Stage stage) {

        comboJenis.getItems().addAll("Kertas", "Plastik", "Botol PET");
        comboJenis.setValue("Kertas");

        Button buttonSimpan = new Button("Simpan");
        Button buttonReset = new Button("Reset");

        // 1. ActionEvent pada Button: terjadi ketika tombol diklik
        buttonSimpan.setOnAction(event -> {
            catat("ActionEvent: tombol Simpan diklik");
            simpanSetoran();
        });

        buttonReset.setOnAction(event -> {
            catat("ActionEvent: tombol Reset diklik");
            resetForm();
        });

        // 2. ActionEvent pada TextField: terjadi ketika Enter ditekan
        fieldBerat.setOnAction(event -> {
            catat("ActionEvent: Enter pada input berat");
            simpanSetoran();
        });

        // 3. ActionEvent pada ComboBox: terjadi ketika pilihan berubah
        comboJenis.setOnAction(event -> {
            catat("ActionEvent: jenis menjadi " + comboJenis.getValue());
            perbaruiTotal();
        });

        // 4. ChangeListener: memantau perubahan isi input setiap kali diketik
        fieldBerat.textProperty().addListener(
            (observable, nilaiLama, nilaiBaru) -> {
                catat(
                    "ChangeListener: berat \"" + nilaiLama
                    + "\" menjadi \"" + nilaiBaru + "\""
                );
                perbaruiTotal();
            }
        );

        // 5. MouseEvent: terjadi ketika mouse masuk atau keluar dari tombol
        pasangPetunjuk(buttonSimpan, "Memeriksa input, lalu mencatat setoran.");
        pasangPetunjuk(buttonReset, "Mengosongkan semua input.");

        // Menyusun form
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("Nama Nasabah:"), 0, 0);
        form.add(fieldNama, 1, 0);

        form.add(new Label("Jenis Sampah:"), 0, 1);
        form.add(comboJenis, 1, 1);

        form.add(new Label("Berat (kg):"), 0, 2);
        form.add(fieldBerat, 1, 2);

        form.add(new Label("Estimasi Total:"), 0, 3);
        form.add(labelTotal, 1, 3);

        HBox boxTombol = new HBox(10, buttonSimpan, buttonReset);
        labelPesan.setWrapText(true);

        VBox kolomKiri = new VBox(
            15, form, boxTombol, labelPetunjuk, labelPesan
        );
        kolomKiri.setPrefWidth(330);

        // Riwayat hanya untuk dibaca, tidak dapat diketik
        areaRiwayat.setEditable(false);
        areaRiwayat.setWrapText(true);
        VBox.setVgrow(areaRiwayat, Priority.ALWAYS);

        VBox kolomKanan = new VBox(
            10, new Label("Riwayat Event:"), areaRiwayat
        );
        HBox.setHgrow(kolomKanan, Priority.ALWAYS);

        HBox root = new HBox(25, kolomKiri, kolomKanan);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 760, 420);

        // 6. KeyEvent: terjadi ketika tombol keyboard ditekan
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                catat("KeyEvent: tombol Esc ditekan");
                resetForm();
            }
        });

        stage.setTitle("Belajar JavaFX - Event Handling");
        stage.setScene(scene);
        stage.show();
    }

    // Memeriksa input sebelum setoran dicatat
    private void simpanSetoran() {

        String nama = fieldNama.getText().trim();
        double berat = bacaBerat();

        if (nama.isEmpty()) {
            tampilkanPesan("Nama nasabah tidak boleh kosong!", Color.CRIMSON);
            fieldNama.requestFocus(); // Memindahkan kursor ke input yang salah
            return;
        }

        if (berat == 0) {
            tampilkanPesan(
                "Berat harus berupa angka lebih dari 0!", Color.CRIMSON
            );
            fieldBerat.requestFocus();
            return;
        }

        tampilkanPesan(
            "Setoran " + nama + " tercatat: "
            + comboJenis.getValue() + " " + berat + " kg, "
            + formatRupiah(berat * ambilHarga()) + ".",
            Color.SEAGREEN
        );
    }

    private void resetForm() {

        fieldNama.clear();
        comboJenis.setValue("Kertas");
        fieldBerat.clear();

        labelPesan.setText("");
        fieldNama.requestFocus();
    }

    private void perbaruiTotal() {
        labelTotal.setText(formatRupiah(bacaBerat() * ambilHarga()));
    }

    // Mengubah isi input berat menjadi angka. Input yang tidak valid dianggap 0
    private double bacaBerat() {

        try {
            // Koma diganti titik agar penulisan 2,5 juga dapat dibaca
            double berat = Double.parseDouble(
                fieldBerat.getText().trim().replace(',', '.')
            );

            return berat > 0 ? berat : 0;

        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // Harga acuan per kilogram
    private double ambilHarga() {

        return switch (comboJenis.getValue()) {
            case "Kertas" -> 1000;
            case "Plastik" -> 1200;
            case "Botol PET" -> 2500;
            default -> 0;
        };
    }

    // Menampilkan petunjuk selama mouse berada di atas tombol
    private void pasangPetunjuk(Button tombol, String petunjuk) {

        tombol.setOnMouseEntered(event -> {
            catat("MouseEvent: mouse di atas tombol " + tombol.getText());
            labelPetunjuk.setText(petunjuk);
        });

        tombol.setOnMouseExited(event -> labelPetunjuk.setText(PETUNJUK_AWAL));
    }

    private void tampilkanPesan(String pesan, Color warna) {
        labelPesan.setText(pesan);
        labelPesan.setTextFill(warna);
    }

    // Menambahkan satu baris ke riwayat event
    private void catat(String kejadian) {
        areaRiwayat.appendText(kejadian + "\n");
    }

    private String formatRupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(',', '.');
    }

    public static void main(String[] args) {
        launch(args);
    }
}
```

## 🔍 Penjelasan Source Code

### 1. Control Dijadikan Atribut

```java
private final TextField fieldNama = new TextField();
private final ComboBox<String> comboJenis = new ComboBox<>();
private final TextField fieldBerat = new TextField();
```

Pada materi sebelumnya, control dibuat di dalam `start()`. Di sini control dibaca juga oleh `simpanSetoran()`, `resetForm()`, dan method lain, sehingga control dijadikan atribut class.

### 2. Validasi Input

```java
if (nama.isEmpty()) {
    tampilkanPesan("Nama nasabah tidak boleh kosong!", Color.CRIMSON);
    fieldNama.requestFocus();
    return;
}
```

Jika nama kosong, program menampilkan pesan, memindahkan kursor ke input nama, lalu berhenti melalui `return`. Setoran hanya dicatat jika semua pemeriksaan berhasil.

### 3. Membaca Angka dengan Aman

```java
try {
    double berat = Double.parseDouble(
        fieldBerat.getText().trim().replace(',', '.')
    );

    return berat > 0 ? berat : 0;

} catch (NumberFormatException e) {
    return 0;
}
```

Isi `TextField` selalu berupa `String`, sehingga perlu diubah menjadi angka. Jika pengguna mengetik huruf, `Double.parseDouble()` melempar `NumberFormatException`. Exception tersebut ditangkap agar program tidak error, dan input dianggap `0`.

Method ini menerapkan materi **Exception Handling** dari Pertemuan 11.

### 4. Menentukan Harga

```java
return switch (comboJenis.getValue()) {
    case "Kertas" -> 1000;
    case "Plastik" -> 1200;
    case "Botol PET" -> 2500;
    default -> 0;
};
```

`switch` mengembalikan harga per kilogram sesuai jenis sampah yang dipilih.

### 5. Method pasangPetunjuk()

Kedua tombol membutuhkan handler mouse yang sama, hanya teksnya yang berbeda. Kode tersebut ditulis satu kali di `pasangPetunjuk()`, lalu dipanggil untuk setiap tombol.

```java
pasangPetunjuk(buttonSimpan, "Memeriksa input, lalu mencatat setoran.");
pasangPetunjuk(buttonReset, "Mengosongkan semua input.");
```

## ▶️ Cara Menjalankan Program

Dari direktori utama repository **Belajar Java**, masuk ke folder Pertemuan 14:

```powershell
cd src/pertemuan_14
```

Jalankan program:

```powershell
mvn javafx:run "-Dmain.class=_04_event_handling.EventHandlingDemo"
```

## 📸 Hasil Program

### 1. Validasi Input

![Validasi Input](01-ValidasiInput.png)

Tombol **Simpan** diklik ketika form masih kosong. Event tetap terjadi dan tercatat pada riwayat, tetapi setoran ditolak karena nama belum diisi.

### 2. Setoran Tercatat

![Setoran Tercatat](02-SetoranTercatat.png)

Form diisi dengan Plastik seberat 2.5 kg. Estimasi total menjadi Rp3.000, yaitu 2.5 × Rp1.200.

Perhatikan tiga baris `ChangeListener` pada riwayat. Listener berjalan untuk setiap karakter yang diketik: `2`, `2.`, lalu `2.5`.

### 3. Reset Form

![Reset Form](03-ResetForm.png)

Tombol **Esc** ditekan, sehingga form kembali kosong.

Setelah baris `KeyEvent`, riwayat juga mencatat perubahan jenis menjadi Kertas dan berat menjadi kosong. Artinya, perubahan yang dilakukan oleh kode program, bukan hanya oleh pengguna, juga dapat memicu event.

## 🧪 Latihan

1. Tambahkan validasi agar nama nasabah minimal terdiri dari 3 huruf.
2. Tambahkan jenis sampah `Logam` dengan harga Rp3.000 per kilogram.
3. Buat agar **Ctrl + S** juga mencatat setoran. Petunjuk: periksa `event.isControlDown()` dan `KeyCode.S` pada handler keyboard.

## 📝 Kesimpulan

Event handling membuat tampilan JavaFX dapat merespons pengguna. `ActionEvent` digunakan untuk aksi utama, `MouseEvent` dan `KeyEvent` untuk interaksi mouse dan keyboard, sedangkan `ChangeListener` untuk memantau perubahan nilai.

Setoran pada contoh ini hanya ditampilkan sebagai pesan dan belum disimpan. Pada materi berikutnya, [05 — TableView](../_05_tableview/README.md), data setoran akan dikumpulkan dan ditampilkan dalam tabel.

Materi sebelumnya: [03 — Layout Panes](../_03_layout_panes/README.md).

---

**Materi:** Pertemuan 14 — JavaFX GUI  
**Contoh:** 04 — Event Handling  
**Bahasa Pemrograman:** Java  
**Build Tool:** Apache Maven  
**GUI Framework:** JavaFX
