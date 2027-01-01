package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.model.Nasabah;

// Menambah, mencari, mengubah, dan menghapus nasabah
class HalamanNasabah extends Halaman {

    private final PanelForm form = new PanelForm("Tambah nasabah");
    private final JTextField kolomNama =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: Ilham Firmansyah");
    private final JTextField kolomNoHp =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: 0812 0000 0001");
    private final JTextArea areaAlamat = Gaya.denganPetunjuk(
        new JTextArea(3, 10), "Contoh: Kabupaten Tangerang, Banten");
    private final JButton tombolSimpan = Gaya.tombolUtama("Simpan nasabah");
    private final JButton tombolBatal = new JButton("Bersihkan");

    private final JTextField kolomCari =
        Gaya.denganPetunjuk(new JTextField(), "Cari nama, nomor HP, atau alamat");
    private final JLabel labelRingkasan = Gaya.label("");
    private final JButton tombolSaldo = new JButton("Lihat saldo");
    private final JButton tombolUbah = new JButton("Ubah");
    private final JButton tombolHapus = Gaya.tombolBahaya("Hapus");

    // Bukan field static, karena kolom Setoran dan Saldo memerlukan bank
    private final Tabel<Nasabah> tabel = new Tabel<>(
        "Tidak ada nasabah untuk ditampilkan.",
        List.of(
            new Kolom<>("Nama", 136, Nasabah::getNama),
            new Kolom<Nasabah>(
                "Nomor HP", 116, n -> FormatData.atauKosong(n.getNoHp())).tetap(),
            new Kolom<>("Alamat", 200, n -> FormatData.atauKosong(n.getAlamat())),
            new Kolom<Nasabah>(
                "Setoran", 76, n -> String.valueOf(bank.hitungJumlahSetoran(n)))
                .angka(n -> bank.hitungJumlahSetoran(n)),
            new Kolom<Nasabah>(
                "Saldo", 96, n -> FormatData.rupiah(bank.hitungSaldo(n)))
                .angka(n -> bank.hitungSaldo(n))
        )
    );

    private transient Nasabah sedangDiubah;  // null berarti mode tambah

    HalamanNasabah(JendelaUtama jendela) {

        super(jendela, "Data nasabah", "Nama, kontak, dan saldo setiap nasabah");

        form.tambah("Nama", kolomNama);
        form.tambah("Nomor HP (boleh kosong)", kolomNoHp);
        form.tambah("Alamat (boleh kosong)", areaAlamat);
        form.tambahTombol(tombolSimpan, tombolBatal);

        add(kolomKiri(form), BorderLayout.WEST);
        add(panelTabel(
            kolomCari, tabel,
            Susun.kiriKanan(
                labelRingkasan,
                Susun.mendatar(10, tombolSaldo, tombolUbah, tombolHapus)
            )
        ), BorderLayout.CENTER);

        siapkanAksi();
        setTombolBawaan(tombolSimpan);
    }

    private void siapkanAksi() {

        PengamatTeks.pasang(kolomCari, this::saring);

        tombolSimpan.addActionListener(event -> simpanNasabah());
        tombolBatal.addActionListener(event -> bersihkanForm());
        tombolSaldo.addActionListener(event -> lihatSaldo());
        tombolUbah.addActionListener(event -> ubahNasabah());
        tombolHapus.addActionListener(event -> hapusNasabah());

        tabel.saatDipilih(this::aturTombol);
        tabel.saatDibuka(this::lihatSaldo);
        tabel.saatDihapus(this::hapusNasabah);
        aturTombol();
    }

    // Tombol hanya aktif ketika ada baris yang dipilih
    private void aturTombol() {
        boolean adaPilihan = tabel.ambilTerpilih() != null;
        tombolSaldo.setEnabled(adaPilihan);
        tombolUbah.setEnabled(adaPilihan);
        tombolHapus.setEnabled(adaPilihan);
    }

    @Override
    void muatData() {
        tabel.isi(bank.ambilNasabah());
        perbaruiRingkasan();
    }

    private void saring() {
        tabel.saring(nasabah -> cocok(
            nasabah.getNama() + " " + nasabah.getNoHp() + " " + nasabah.getAlamat(),
            kolomCari.getText()
        ));
        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {

        List<Nasabah> tampil = tabel.ambilTampil();
        long saldo = tampil.stream().mapToLong(bank::hitungSaldo).sum();

        labelRingkasan.setText(
            tampil.size() + " nasabah, total saldo " + FormatData.rupiah(saldo)
        );
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    private void simpanNasabah() {
        coba(form, () -> {

            String nama = kolomNama.getText();
            String noHp = kolomNoHp.getText();
            String alamat = areaAlamat.getText();

            if (sedangDiubah == null) {
                Nasabah nasabah = bank.tambahNasabah(nama, noHp, alamat);
                jendela.beriTahu("Data " + nasabah.getNama() + " disimpan.");
            } else {
                bank.ubahNasabah(sedangDiubah, nama, noHp, alamat);
                jendela.beriTahu("Data " + sedangDiubah.getNama() + " diubah.");
            }

            bersihkanForm();
            muatData();
        });
    }

    private void ubahNasabah() {

        sedangDiubah = tabel.ambilTerpilih();

        form.aturJudul("Ubah nasabah");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        kolomNama.setText(sedangDiubah.getNama());
        kolomNoHp.setText(sedangDiubah.getNoHp());
        areaAlamat.setText(sedangDiubah.getAlamat());

        form.aturPesan("");
        kolomNama.requestFocusInWindow();
    }

    private void hapusNasabah() {

        Nasabah nasabah = tabel.ambilTerpilih();

        boolean setuju = jendela.konfirmasi(
            "Hapus nasabah " + nasabah.getNama() + "?",
            "Nasabah yang sudah memiliki setoran, penarikan, atau jadwal "
                + "penjemputan tidak dapat dihapus.",
            "Hapus"
        );

        if (setuju && coba(null, () -> bank.hapusNasabah(nasabah))) {
            jendela.beriTahu("Nasabah " + nasabah.getNama() + " dihapus.");

            if (nasabah == sedangDiubah) {
                bersihkanForm();
            }

            muatData();
        }
    }

    private void lihatSaldo() {
        jendela.bukaSaldo(tabel.ambilTerpilih());
    }

    private void bersihkanForm() {

        sedangDiubah = null;

        form.aturJudul("Tambah nasabah");
        tombolSimpan.setText("Simpan nasabah");
        tombolBatal.setText("Bersihkan");

        kolomNama.setText("");
        kolomNoHp.setText("");
        areaAlamat.setText("");

        form.aturPesan("");
    }
}
