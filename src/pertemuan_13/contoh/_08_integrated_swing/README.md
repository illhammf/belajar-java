# 08 — Integrated Java Swing Demo

## 📌 Deskripsi

**Integrated Java Swing Demo** merupakan contoh program kedelapan pada materi Pertemuan 13 — Java GUI (Graphical User Interface).

Pada contoh ini, mahasiswa mempelajari bagaimana menggabungkan berbagai materi Java Swing yang telah dipelajari pada contoh sebelumnya ke dalam satu aplikasi desktop sederhana.

Program yang dibuat adalah **Student Management GUI**, yaitu aplikasi simulasi pengelolaan data mahasiswa yang menyediakan form input, tabel data, dialog informasi, serta interaksi menggunakan mouse dan keyboard.

Contoh ini mengintegrasikan tujuh materi sebelumnya, mulai dari pembuatan jendela menggunakan `JFrame`, penggunaan `JOptionPane`, komponen Swing, Layout Manager, Action Event, Mouse Event, hingga Keyboard Event.

Program menggunakan penyimpanan data sementara melalui `DefaultTableModel`, sehingga data hanya tersedia selama aplikasi berjalan dan belum menggunakan database.

## 🎯 Tujuan Pembelajaran

Setelah mempelajari contoh ini, mahasiswa diharapkan mampu:

1. Menggabungkan berbagai komponen Java Swing dalam satu aplikasi.
2. Membuat jendela aplikasi menggunakan `JFrame`.
3. Menggunakan `JOptionPane` untuk menampilkan informasi, peringatan, dan konfirmasi.
4. Mengimplementasikan berbagai komponen Swing seperti `JTextField`, `JComboBox`, `JRadioButton`, `JCheckBox`, `JTextArea`, `JButton`, dan `JTable`.
5. Menggabungkan beberapa Layout Manager dalam satu aplikasi.
6. Menggunakan `ActionListener` untuk menangani tindakan tombol.
7. Menggunakan `MouseListener` untuk menangani interaksi pada tabel.
8. Menggunakan `KeyAdapter` untuk menangani shortcut keyboard.
9. Mengelola data sementara menggunakan `DefaultTableModel`.
10. Memahami hubungan antara komponen GUI dan Event Handling.

## 🛠️ Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa Pemrograman | Java |
| Library GUI | Java Swing |
| Event Package | `java.awt.event` |
| Layout Manager | BorderLayout, GridLayout, FlowLayout |
| Table Model | DefaultTableModel |
| IDE | Visual Studio Code |
| JDK | JDK 25 |

## 📂 Struktur Folder

```text
_08_integrated_swing/
├── IntegratedSwingDemo.java
├── 01_TampilanAwal.png
├── 02_FormTerisi.png
├── 03_DetailMahasiswa.png
├── 04_KonfirmasiHapus.png
└── README.md
```

Keterangan:

- `IntegratedSwingDemo.java` — Source code aplikasi demonstrasi integrasi Java Swing.
- `01_TampilanAwal.png` — Screenshot tampilan awal aplikasi Student Management GUI.
- `02_FormTerisi.png` — Screenshot form mahasiswa yang telah diisi.
- `03_DetailMahasiswa.png` — Screenshot dialog informasi detail mahasiswa.
- `04_KonfirmasiHapus.png` — Screenshot dialog konfirmasi penghapusan data mahasiswa.
- `README.md` — Dokumentasi pembelajaran.

## 📚 Materi yang Diintegrasikan

### 1. Hello Swing — JFrame

Materi pertama diterapkan melalui pembuatan jendela utama aplikasi.

```java
frame = new JFrame("Student Management GUI");

frame.setSize(1000, 650);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLocationRelativeTo(null);
```

`JFrame` berfungsi sebagai jendela utama yang menampung seluruh komponen aplikasi.

### 2. JOptionPane

`JOptionPane` digunakan untuk memberikan informasi dan interaksi kepada pengguna melalui dialog.

Contoh:

```java
JOptionPane.showMessageDialog(
    frame,
    "Data mahasiswa berhasil ditambahkan!",
    "Berhasil",
    JOptionPane.INFORMATION_MESSAGE
);
```

Pada aplikasi ini, JOptionPane digunakan untuk:

- Menampilkan informasi ketika data berhasil ditambahkan.
- Memberikan peringatan ketika input belum lengkap.
- Menampilkan detail mahasiswa.
- Meminta konfirmasi sebelum menghapus data.
- Meminta konfirmasi sebelum keluar dari aplikasi.

### 3. Swing Components

Aplikasi menggunakan berbagai komponen Swing untuk membangun form dan menampilkan data.

| Komponen | Penggunaan |
|---|---|
| `JLabel` | Menampilkan label dan informasi |
| `JTextField` | Input NIM dan nama |
| `JComboBox` | Pilihan program studi |
| `JRadioButton` | Pilihan jenis kelamin |
| `JCheckBox` | Pilihan status dan organisasi |
| `JTextArea` | Input alamat |
| `JButton` | Tombol tambah, reset, dan hapus |
| `JTable` | Menampilkan daftar mahasiswa |
| `JScrollPane` | Memberikan fasilitas scroll pada tabel dan alamat |

Penggunaan berbagai komponen tersebut membuat aplikasi dapat menerima input dan menampilkan informasi dengan lebih terstruktur.

### 4. Layout Manager

Beberapa Layout Manager digabungkan untuk mengatur susunan komponen.

| Layout Manager | Penggunaan |
|---|---|
| `BorderLayout` | Mengatur header, konten utama, dan status bar |
| `GridLayout` | Mengatur form dan pembagian konten |
| `FlowLayout` | Mengatur kelompok tombol dan pilihan |

Contoh:

```java
frame.setLayout(new BorderLayout(10, 10));

JPanel panelContent = new JPanel(
    new GridLayout(1, 2, 10, 10)
);
```

Dengan kombinasi tersebut, tampilan aplikasi dapat dibagi menjadi beberapa bagian yang lebih teratur.

### 5. Action Event

Action Event digunakan untuk menangani tindakan yang dilakukan pengguna melalui tombol.

Contoh:

```java
buttonTambah.addActionListener(this);
buttonReset.addActionListener(this);
buttonHapus.addActionListener(this);
```

Ketiga tombol tersebut didaftarkan menggunakan `addActionListener()`.

Kemudian, event ditangani melalui method:

```java
@Override
public void actionPerformed(ActionEvent event) {

    if (event.getSource() == buttonTambah) {
        tambahData();

    } else if (event.getSource() == buttonReset) {
        resetForm();

    } else if (event.getSource() == buttonHapus) {
        hapusData();
    }
}
```

Dengan cara ini, satu method `actionPerformed()` dapat menangani beberapa tindakan berbeda.

### 6. Mouse Event

Mouse Event diterapkan pada tabel mahasiswa.

Contoh:

```java
tableMahasiswa.addMouseListener(new MouseAdapter() {

    @Override
    public void mouseClicked(MouseEvent event) {

        int baris = tableMahasiswa.getSelectedRow();

        if (baris >= 0) {
            // Mengambil data mahasiswa
        }
    }
});
```

Pengguna dapat memilih baris tabel menggunakan mouse.

Selain itu, program menggunakan `getClickCount()` untuk mendeteksi klik dua kali.

```java
if (event.getClickCount() == 2) {
    // Menampilkan detail mahasiswa
}
```

Ketika baris diklik dua kali, aplikasi menampilkan informasi detail mahasiswa melalui `JOptionPane`.

### 7. Keyboard Event

Keyboard Event digunakan untuk menyediakan shortcut agar pengguna dapat menjalankan beberapa tindakan menggunakan keyboard.

Program menggunakan `KeyAdapter`:

```java
frame.addKeyListener(new KeyAdapter() {

    @Override
    public void keyPressed(KeyEvent event) {

        switch (event.getKeyCode()) {

            case KeyEvent.VK_F1:
                // Menampilkan bantuan

                break;

            case KeyEvent.VK_F2:
                // Fokus ke input NIM

                break;

            case KeyEvent.VK_F5:
                // Reset form

                break;

            case KeyEvent.VK_DELETE:
                // Menghapus data

                break;

            case KeyEvent.VK_ESCAPE:
                // Keluar dari aplikasi

                break;
        }
    }
});
```

Shortcut yang tersedia:

| Tombol | Fungsi |
|---|---|
| F1 | Menampilkan bantuan |
| F2 | Memindahkan fokus ke input NIM |
| F5 | Mereset form |
| Delete | Menghapus data terpilih |
| Escape | Meminta konfirmasi keluar |

**Catatan:** Pada implementasi ini, `KeyListener` dipasang pada `JFrame`. Event keyboard bergantung pada fokus komponen. Untuk aplikasi yang lebih kompleks, Swing Key Bindings melalui `InputMap` dan `ActionMap` dapat digunakan agar shortcut lebih konsisten.

## 💻 Source Code

File: `IntegratedSwingDemo.java`

```java
package pertemuan_13.contoh._08_integrated_swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class IntegratedSwingDemo implements ActionListener {

    private JFrame frame;

    private JTextField fieldNim;
    private JTextField fieldNama;

    private JComboBox<String> comboProdi;

    private JRadioButton radioLaki;
    private JRadioButton radioPerempuan;

    private JCheckBox checkAktif;
    private JCheckBox checkOrganisasi;

    private JTextArea areaAlamat;

    private JButton buttonTambah;
    private JButton buttonReset;
    private JButton buttonHapus;

    private JTable tableMahasiswa;
    private DefaultTableModel tableModel;

    private JLabel labelStatus;

    public IntegratedSwingDemo() {

        // Membuat jendela utama
        frame = new JFrame("Student Management GUI");

        frame.setSize(1000, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Membuat header aplikasi
        JLabel labelJudul = new JLabel(
            "STUDENT MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        labelJudul.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JPanel panelHeader = new JPanel(new BorderLayout());

        panelHeader.add(labelJudul, BorderLayout.CENTER);

        // Membuat form input mahasiswa
        JPanel panelForm = new JPanel(
            new GridLayout(0, 1, 5, 5)
        );

        panelForm.setBorder(
            BorderFactory.createTitledBorder(
                "Form Data Mahasiswa"
            )
        );

        fieldNim = new JTextField();
        fieldNama = new JTextField();

        comboProdi = new JComboBox<>(
            new String[] {
                "Teknik Informatika",
                "Sistem Informasi",
                "Manajemen",
                "Akuntansi"
            }
        );

        radioLaki = new JRadioButton("Laki-laki");
        radioPerempuan = new JRadioButton("Perempuan");

        ButtonGroup groupGender = new ButtonGroup();

        groupGender.add(radioLaki);
        groupGender.add(radioPerempuan);

        radioLaki.setSelected(true);

        checkAktif = new JCheckBox("Mahasiswa Aktif", true);
        checkOrganisasi = new JCheckBox("Mengikuti Organisasi");

        areaAlamat = new JTextArea(3, 20);
        areaAlamat.setLineWrap(true);
        areaAlamat.setWrapStyleWord(true);

        JScrollPane scrollAlamat = new JScrollPane(areaAlamat);

        panelForm.add(new JLabel("NIM:"));
        panelForm.add(fieldNim);

        panelForm.add(new JLabel("Nama Mahasiswa:"));
        panelForm.add(fieldNama);

        panelForm.add(new JLabel("Program Studi:"));
        panelForm.add(comboProdi);

        panelForm.add(new JLabel("Jenis Kelamin:"));

        JPanel panelGender = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        panelGender.add(radioLaki);
        panelGender.add(radioPerempuan);

        panelForm.add(panelGender);

        panelForm.add(new JLabel("Status:"));

        JPanel panelStatus = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        panelStatus.add(checkAktif);
        panelStatus.add(checkOrganisasi);

        panelForm.add(panelStatus);

        panelForm.add(new JLabel("Alamat:"));
        panelForm.add(scrollAlamat);

        // Membuat tombol aksi
        buttonTambah = new JButton("Tambah Data");
        buttonReset = new JButton("Reset Form");
        buttonHapus = new JButton("Hapus Data");

        JPanel panelButton = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        panelButton.add(buttonTambah);
        panelButton.add(buttonReset);
        panelButton.add(buttonHapus);

        panelForm.add(panelButton);

        // Mendaftarkan ActionListener
        buttonTambah.addActionListener(this);
        buttonReset.addActionListener(this);
        buttonHapus.addActionListener(this);

        // Membuat tabel data mahasiswa
        String[] kolom = {
            "NIM",
            "Nama",
            "Program Studi",
            "Jenis Kelamin",
            "Status",
            "Organisasi"
        };

        tableModel = new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableMahasiswa = new JTable(tableModel);

        tableMahasiswa.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTable = new JScrollPane(tableMahasiswa);

        JPanel panelTable = new JPanel(new BorderLayout());

        panelTable.setBorder(
            BorderFactory.createTitledBorder(
                "Daftar Mahasiswa"
            )
        );

        panelTable.add(scrollTable, BorderLayout.CENTER);

        // Mouse Event
        tableMahasiswa.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent event) {

                int baris = tableMahasiswa.getSelectedRow();

                if (baris >= 0) {

                    String nama = tableModel.getValueAt(
                        baris, 1
                    ).toString();

                    labelStatus.setText(
                        "Mahasiswa dipilih: " + nama
                    );

                    if (event.getClickCount() == 2) {

                        JOptionPane.showMessageDialog(
                            frame,
                            "NIM: " + tableModel.getValueAt(baris, 0)
                            + "\nNama: " + nama
                            + "\nProgram Studi: "
                            + tableModel.getValueAt(baris, 2)
                            + "\nJenis Kelamin: "
                            + tableModel.getValueAt(baris, 3)
                            + "\nStatus: "
                            + tableModel.getValueAt(baris, 4)
                            + "\nOrganisasi: "
                            + tableModel.getValueAt(baris, 5),
                            "Detail Mahasiswa",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });

        // Membuat status bar
        labelStatus = new JLabel(
            "Siap digunakan | Tekan F1 untuk bantuan"
        );

        labelStatus.setBorder(
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        );

        // Keyboard Event
        frame.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent event) {

                switch (event.getKeyCode()) {

                    case KeyEvent.VK_F1:

                        JOptionPane.showMessageDialog(
                            frame,
                            "SHORTCUT KEYBOARD\n\n"
                            + "F1 : Menampilkan bantuan\n"
                            + "F2 : Fokus ke input NIM\n"
                            + "F5 : Reset form\n"
                            + "DELETE : Hapus data terpilih\n"
                            + "ESC : Keluar dari aplikasi",
                            "Bantuan Keyboard",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        break;

                    case KeyEvent.VK_F2:
                        fieldNim.requestFocusInWindow();
                        break;

                    case KeyEvent.VK_F5:
                        resetForm();
                        break;

                    case KeyEvent.VK_DELETE:
                        hapusData();
                        break;

                    case KeyEvent.VK_ESCAPE:

                        int pilihan = JOptionPane.showConfirmDialog(
                            frame,
                            "Apakah Anda yakin ingin keluar?",
                            "Konfirmasi Keluar",
                            JOptionPane.YES_NO_OPTION
                        );

                        if (pilihan == JOptionPane.YES_OPTION) {
                            frame.dispose();
                        }

                        break;
                }
            }
        });

        // Menggabungkan panel
        JPanel panelContent = new JPanel(
            new GridLayout(1, 2, 10, 10)
        );

        panelContent.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        panelContent.add(panelForm);
        panelContent.add(panelTable);

        frame.add(panelHeader, BorderLayout.NORTH);
        frame.add(panelContent, BorderLayout.CENTER);
        frame.add(labelStatus, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // Menangani Action Event
    @Override
    public void actionPerformed(ActionEvent event) {

        if (event.getSource() == buttonTambah) {

            tambahData();

        } else if (event.getSource() == buttonReset) {

            resetForm();

        } else if (event.getSource() == buttonHapus) {

            hapusData();
        }
    }

    // Menambahkan data mahasiswa
    private void tambahData() {

        String nim = fieldNim.getText().trim();
        String nama = fieldNama.getText().trim();

        if (nim.isEmpty() || nama.isEmpty()) {

            JOptionPane.showMessageDialog(
                frame,
                "NIM dan Nama wajib diisi!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Memeriksa NIM duplikat
        for (int i = 0; i < tableModel.getRowCount(); i++) {

            String nimTersimpan = tableModel.getValueAt(
                i, 0
            ).toString();

            if (nim.equalsIgnoreCase(nimTersimpan)) {

                JOptionPane.showMessageDialog(
                    frame,
                    "NIM sudah terdaftar!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        String prodi = comboProdi.getSelectedItem().toString();

        String gender = radioLaki.isSelected()
            ? "Laki-laki"
            : "Perempuan";

        String status = checkAktif.isSelected()
            ? "Aktif"
            : "Tidak Aktif";

        String organisasi = checkOrganisasi.isSelected()
            ? "Ya"
            : "Tidak";

        String alamat = areaAlamat.getText().trim();

        tableModel.addRow(new Object[] {
            nim,
            nama,
            prodi,
            gender,
            status,
            organisasi
        });

        JOptionPane.showMessageDialog(
            frame,
            "Data mahasiswa berhasil ditambahkan!\n"
            + "Nama: " + nama
            + "\nAlamat: " + alamat,
            "Berhasil",
            JOptionPane.INFORMATION_MESSAGE
        );

        labelStatus.setText(
            "Data berhasil ditambahkan: " + nama
        );

        resetForm();
    }

    // Mengosongkan form
    private void resetForm() {

        fieldNim.setText("");
        fieldNama.setText("");

        comboProdi.setSelectedIndex(0);

        radioLaki.setSelected(true);

        checkAktif.setSelected(true);
        checkOrganisasi.setSelected(false);

        areaAlamat.setText("");

        fieldNim.requestFocusInWindow();

        labelStatus.setText("Form berhasil direset.");
    }

    // Menghapus data mahasiswa
    private void hapusData() {

        int baris = tableMahasiswa.getSelectedRow();

        if (baris < 0) {

            JOptionPane.showMessageDialog(
                frame,
                "Pilih data mahasiswa yang ingin dihapus!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String nama = tableModel.getValueAt(
            baris, 1
        ).toString();

        int konfirmasi = JOptionPane.showConfirmDialog(
            frame,
            "Hapus data mahasiswa " + nama + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            tableModel.removeRow(baris);

            labelStatus.setText(
                "Data berhasil dihapus: " + nama
            );
        }
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new IntegratedSwingDemo();
        });
    }
}
```

## ▶️ Cara Menjalankan Program

Pastikan JDK sudah terpasang, kemudian jalankan dari direktori utama repository **Belajar Java**.

### Kompilasi

```powershell
javac -d out src/pertemuan_13/contoh/_08_integrated_swing/IntegratedSwingDemo.java
```

### Eksekusi

```powershell
java -cp out pertemuan_13.contoh._08_integrated_swing.IntegratedSwingDemo
```

## 📸 Hasil Program

### 1. Tampilan Awal Aplikasi

![Tampilan Awal Student Management GUI](01_TampilanAwal.png)

Screenshot memperlihatkan tampilan awal aplikasi Student Management GUI yang terdiri dari form input mahasiswa, tabel data, dan status bar.

### 2. Form Mahasiswa Terisi

![Form Mahasiswa Terisi](02_FormTerisi.png)

Screenshot memperlihatkan pengisian data mahasiswa melalui berbagai komponen Swing, seperti input NIM, nama, program studi, jenis kelamin, status, dan alamat.

### 3. Detail Mahasiswa

![Detail Mahasiswa](03_DetailMahasiswa.png)

Screenshot memperlihatkan dialog informasi yang menampilkan detail mahasiswa setelah pengguna memilih baris tabel dan melakukan klik dua kali.

### 4. Konfirmasi Penghapusan

![Konfirmasi Hapus Data](04_KonfirmasiHapus.png)

Screenshot memperlihatkan dialog konfirmasi sebelum data mahasiswa dihapus dari tabel.

## 🧪 Skenario Pengujian

| No. | Skenario | Hasil yang Diharapkan |
|---:|---|---|
| 1 | Menambahkan data tanpa NIM | Muncul peringatan |
| 2 | Menambahkan data tanpa nama | Muncul peringatan |
| 3 | Menambahkan data lengkap | Data muncul di tabel |
| 4 | Menambahkan NIM duplikat | Muncul peringatan |
| 5 | Memilih baris tabel | Status menampilkan nama mahasiswa |
| 6 | Klik dua kali baris tabel | Dialog detail mahasiswa muncul |
| 7 | Menghapus tanpa memilih data | Muncul peringatan |
| 8 | Menghapus data terpilih | Muncul dialog konfirmasi |
| 9 | Menekan F1 | Dialog bantuan muncul |
| 10 | Menekan F5 | Form direset |
| 11 | Menekan Delete | Data terpilih dihapus |
| 12 | Menekan Escape | Dialog konfirmasi keluar muncul |

## 📝 Kesimpulan

Pada contoh kedelapan ini, mahasiswa telah mempelajari bagaimana mengintegrasikan berbagai materi Java GUI ke dalam satu aplikasi desktop sederhana.

Melalui Student Management GUI, mahasiswa dapat memahami hubungan antara pembuatan jendela, komponen Swing, Layout Manager, dialog, dan Event Handling.

Materi Hello Swing, JOptionPane, Swing Components, Layout Manager, Action Event, Mouse Event, dan Keyboard Event diterapkan secara bersamaan sehingga menghasilkan aplikasi yang dapat menerima input dan merespons interaksi pengguna.

Contoh ini menjadi penutup praktik materi Java GUI Pertemuan 13 sekaligus persiapan untuk menerapkan antarmuka grafis pada proyek Java yang lebih besar.

---

**Materi:** Pertemuan 13 — Java GUI  
**Contoh:** 08 — Integrated Java Swing Demo  
**Aplikasi:** Student Management GUI  
**Bahasa Pemrograman:** Java  
**Library:** Java Swing