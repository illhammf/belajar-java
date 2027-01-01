package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.model.JenisSampah;
import project_ecocycle.pertemuan_13.model.KategoriSampah;

// Katalog jenis sampah beserta harganya
class HalamanHarga extends Halaman {

    private static final String SEMUA = "Semua kategori";

    private final PanelForm form = new PanelForm("Tambah jenis sampah");
    private final JComboBox<KategoriSampah> comboKategori =
        new JComboBox<>(KategoriSampah.values());
    private final JTextField kolomNama =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: Kardus");
    private final JTextField kolomHarga =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: 2.000");
    private final JCheckBox pilihanAktif =
        new JCheckBox("Diterima untuk setoran baru", true);
    private final JButton tombolSimpan = Gaya.tombolUtama("Simpan jenis");
    private final JButton tombolBatal = new JButton("Bersihkan");

    private final JTextField kolomCari =
        Gaya.denganPetunjuk(new JTextField(), "Cari jenis sampah");
    private final JComboBox<String> comboSaring = new JComboBox<>();
    private final JLabel labelRingkasan = Gaya.label("");
    private final JButton tombolUbah = new JButton("Ubah");
    private final JButton tombolHapus = Gaya.tombolBahaya("Hapus");

    private final Tabel<JenisSampah> tabel = new Tabel<>(
        "Tidak ada jenis sampah yang cocok.",
        List.of(
            new Kolom<JenisSampah>("Kategori", 116, j -> j.getKategori().toString())
                .denganWarna(JenisSampah::getKategori)
                .tetap(),
            new Kolom<>("Jenis", 240, JenisSampah::getNama),
            new Kolom<JenisSampah>(
                "Harga per kg", 120, j -> FormatData.rupiah(j.getHargaPerKg()))
                .angka(JenisSampah::getHargaPerKg),
            new Kolom<JenisSampah>(
                "Status", 100, j -> j.isAktif() ? "Diterima" : "Nonaktif")
                .sebagaiLencana()
        )
    );

    private transient JenisSampah sedangDiubah;  // null berarti mode tambah

    HalamanHarga(JendelaUtama jendela) {

        super(jendela, "Harga sampah",
            "Jenis sampah yang diterima dan harga per kilogramnya");

        pilihanAktif.setOpaque(false);
        pilihanAktif.setIconTextGap(8);

        form.tambah("Kategori", comboKategori);
        form.tambah("Nama jenis", kolomNama);
        form.tambah("Harga per kg (Rp)", kolomHarga);
        form.tambahBebas(pilihanAktif);
        form.tambahBebas(new TeksPanjang(
            "Harga baru berlaku untuk setoran berikutnya. Setoran lama tetap "
                + "memakai harga saat dicatat.", 290, Gaya.redup
        ));
        form.tambahTombol(tombolSimpan, tombolBatal);

        add(kolomKiri(form), BorderLayout.WEST);
        add(panelTabel(
            Susun.kiriKanan(kolomCari, comboSaring),
            tabel,
            Susun.kiriKanan(labelRingkasan, Susun.mendatar(10, tombolUbah, tombolHapus))
        ), BorderLayout.CENTER);

        siapkanAksi();
        setTombolBawaan(tombolSimpan);
    }

    private void siapkanAksi() {

        comboSaring.addItem(SEMUA);
        for (KategoriSampah kategori : KategoriSampah.values()) {
            comboSaring.addItem(kategori.toString());
        }

        kolomHarga.addKeyListener(new HanyaAngka());
        PengamatTeks.pasang(kolomCari, this::saring);
        comboSaring.addActionListener(event -> saring());

        tombolSimpan.addActionListener(event -> simpanJenis());
        tombolBatal.addActionListener(event -> bersihkanForm());
        tombolUbah.addActionListener(event -> ubahJenis());
        tombolHapus.addActionListener(event -> hapusJenis());

        tabel.saatDipilih(this::aturTombol);
        tabel.saatDibuka(this::ubahJenis);
        tabel.saatDihapus(this::hapusJenis);
        aturTombol();
    }

    private void aturTombol() {
        boolean adaPilihan = tabel.ambilTerpilih() != null;
        tombolUbah.setEnabled(adaPilihan);
        tombolHapus.setEnabled(adaPilihan);
    }

    @Override
    void muatData() {
        tabel.isi(bank.ambilKatalog());
        perbaruiRingkasan();
    }

    private void saring() {
        Object kategori = comboSaring.getSelectedItem();
        tabel.saring(jenis ->
            cocok(jenis.getNama(), kolomCari.getText())
            && (kategori.equals(SEMUA)
                || kategori.equals(jenis.getKategori().toString()))
        );
        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {
        labelRingkasan.setText(tabel.getRowCount() + " jenis sampah");
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    private void simpanJenis() {
        coba(form, () -> {

            String nama = kolomNama.getText();
            long harga = FormatData.bacaRupiah(kolomHarga.getText(), "Harga per kg");
            boolean aktif = pilihanAktif.isSelected();

            if (sedangDiubah == null) {
                JenisSampah jenis = bank.tambahJenis(
                    ambilPilihan(comboKategori), nama, harga, aktif);
                jendela.beriTahu(jenis.getNama() + " ditambahkan.");
            } else {
                bank.ubahJenis(sedangDiubah, nama, harga, aktif);
                jendela.beriTahu(sedangDiubah.getNama() + " diubah.");
            }

            bersihkanForm();
            muatData();
        });
    }

    private void ubahJenis() {

        sedangDiubah = tabel.ambilTerpilih();

        form.aturJudul("Ubah jenis sampah");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        // Kategori menentukan class setorannya, sehingga tidak dapat diganti
        comboKategori.setSelectedItem(sedangDiubah.getKategori());
        comboKategori.setEnabled(false);
        kolomNama.setText(sedangDiubah.getNama());
        kolomHarga.setText(String.valueOf(sedangDiubah.getHargaPerKg()));
        pilihanAktif.setSelected(sedangDiubah.isAktif());

        form.aturPesan("");
        kolomHarga.requestFocusInWindow();
        kolomHarga.selectAll();
    }

    private void hapusJenis() {

        JenisSampah jenis = tabel.ambilTerpilih();

        boolean setuju = jendela.konfirmasi(
            "Hapus " + jenis.getNama() + " dari katalog?",
            "Jenis yang sudah dipakai pada setoran tidak dapat dihapus. "
                + "Jika sudah tidak diterima, nonaktifkan melalui tombol Ubah.",
            "Hapus"
        );

        if (setuju && coba(null, () -> bank.hapusJenis(jenis))) {
            jendela.beriTahu(jenis.getNama() + " dihapus dari katalog.");

            if (jenis == sedangDiubah) {
                bersihkanForm();
            }

            muatData();
        }
    }

    private void bersihkanForm() {

        sedangDiubah = null;

        form.aturJudul("Tambah jenis sampah");
        tombolSimpan.setText("Simpan jenis");
        tombolBatal.setText("Bersihkan");

        comboKategori.setEnabled(true);
        comboKategori.setSelectedItem(KategoriSampah.KERTAS);
        kolomNama.setText("");
        kolomHarga.setText("");
        pilihanAktif.setSelected(true);

        form.aturPesan("");
    }
}
