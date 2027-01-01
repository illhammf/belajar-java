package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.PanelBulat;
import project_ecocycle.pertemuan_13.model.JenisSampah;
import project_ecocycle.pertemuan_13.model.KategoriSampah;
import project_ecocycle.pertemuan_13.model.Nasabah;
import project_ecocycle.pertemuan_13.model.SetoranSampah;

// Mencatat, mencari, mengubah, dan menghapus setoran
class HalamanSetoran extends Halaman {

    private static final String SEMUA_KATEGORI = "Semua kategori";
    private static final String SEMUA_STATUS = "Semua status";

    // Panel timbangan
    private final JLabel labelBerat = Gaya.labelAngka("0,00", 42, Gaya.TIMBANGAN_ANGKA);
    private final JLabel labelHarga = Gaya.label("", Font.PLAIN, 13, Gaya.TIMBANGAN_REDUP);
    private final JLabel labelNilai = Gaya.labelAngka("Rp0", 21, Color.WHITE);

    // Form
    private final PanelForm form = new PanelForm("Catat setoran");
    private final JComboBox<Nasabah> comboNasabah =
        Gaya.denganPetunjuk(new JComboBox<>(), "Pilih nasabah");
    private final Map<KategoriSampah, JRadioButton> pilihanKategori =
        new EnumMap<>(KategoriSampah.class);
    private final JComboBox<JenisSampah> comboJenis =
        Gaya.denganPetunjuk(new JComboBox<>(), "Pilih jenis sampah");
    private final JTextField kolomBerat =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: 2,5");
    private final JTextField kolomHarga =
        Gaya.denganPetunjuk(new JTextField(), "Sesuai katalog");
    private final JButton tombolSimpan = Gaya.tombolUtama("Simpan setoran");
    private final JButton tombolBatal = new JButton("Bersihkan");

    // Tabel
    private final JTextField kolomCari =
        Gaya.denganPetunjuk(new JTextField(), "Cari nasabah atau jenis sampah");
    private final JComboBox<String> comboKategori = new JComboBox<>();
    private final JComboBox<String> comboStatus = new JComboBox<>(
        new String[] {SEMUA_STATUS, "Menunggu", "Selesai"}
    );
    private final JLabel labelRingkasan = Gaya.label("");
    private final JButton tombolUbah = new JButton("Ubah");
    private final JButton tombolHapus = Gaya.tombolBahaya("Hapus");

    private final Tabel<SetoranSampah> tabel = new Tabel<>(
        "Tidak ada setoran untuk ditampilkan.",
        List.of(
            new Kolom<SetoranSampah>("Nasabah", 160, s -> s.getNasabah().getNama())
                .barisKedua(s -> FormatData.waktu(s.getTanggal())),
            new Kolom<SetoranSampah>("Sampah", 180, s -> s.getJenis().getNama())
                .barisKedua(s -> s.getKategori().toString())
                .denganWarna(SetoranSampah::getKategori),
            new Kolom<SetoranSampah>("Berat", 80, s -> FormatData.berat(s.getBerat()))
                .angka(SetoranSampah::getBerat),
            new Kolom<SetoranSampah>(
                "Nilai", 92, s -> FormatData.rupiah(s.hitungNilaiSetoran()))
                .angka(SetoranSampah::hitungNilaiSetoran),
            new Kolom<>("Status", 106, SetoranSampah::getStatus)
                .sebagaiLencana()
        )
    );

    private transient SetoranSampah sedangDiubah;  // null berarti mode tambah

    HalamanSetoran(JendelaUtama jendela) {

        super(jendela, "Setoran", "Timbang, catat, dan cari setoran nasabah");

        siapkanForm();
        siapkanTabel();

        add(kolomKiri(buatTimbangan(), form), BorderLayout.WEST);

        JPanel penyaring =
            Susun.kiriKanan(kolomCari, Susun.mendatar(10, comboKategori, comboStatus));
        JPanel bawah =
            Susun.kiriKanan(labelRingkasan, Susun.mendatar(10, tombolUbah, tombolHapus));
        add(panelTabel(penyaring, tabel, bawah), BorderLayout.CENTER);

        setTombolBawaan(tombolSimpan);
        bersihkanForm();
    }

    // ==========================================
    // PERSIAPAN
    // ==========================================

    // Timbangan: nilainya berubah langsung ketika berat diketik
    private JPanel buatTimbangan() {

        JPanel panel = PanelBulat.timbangan(new BorderLayout(0, 2));
        panel.add(Susun.mendatar(
            8, labelBerat, Gaya.labelAngka("kg", 20, Gaya.TIMBANGAN_ANGKA)
        ), BorderLayout.NORTH);
        panel.add(Susun.kiriKanan(labelHarga, labelNilai), BorderLayout.SOUTH);
        return panel;
    }

    private void siapkanForm() {

        form.tambah("Nasabah", comboNasabah);
        form.tambahBebas(Susun.tegak(
            6, Gaya.labelRedup("Kategori"), buatPilihanKategori()));
        form.tambah("Jenis sampah", comboJenis);
        form.tambahBerdampingan(
            "Berat (kg)", kolomBerat, "Harga per kg (Rp)", kolomHarga);
        form.tambahTombol(tombolSimpan, tombolBatal);

        // Memilih jenis otomatis mengisi harga dari katalog
        comboJenis.addActionListener(event -> {
            JenisSampah jenis = ambilPilihan(comboJenis);

            if (jenis != null) {
                kolomHarga.setText(String.valueOf(jenis.getHargaPerKg()));
            }
        });

        // KeyListener menolak huruf, DocumentListener menghitung ulang timbangan
        kolomBerat.addKeyListener(new HanyaAngka());
        kolomHarga.addKeyListener(new HanyaAngka());
        PengamatTeks.pasang(kolomBerat, this::perbaruiTimbangan);
        PengamatTeks.pasang(kolomHarga, this::perbaruiTimbangan);

        tombolSimpan.addActionListener(event -> simpanSetoran());
        tombolBatal.addActionListener(event -> bersihkanForm());
    }

    // ButtonGroup memastikan hanya satu kategori yang dapat dipilih
    private JPanel buatPilihanKategori() {

        ButtonGroup grup = new ButtonGroup();

        for (KategoriSampah kategori : KategoriSampah.values()) {
            JRadioButton pilihan = new JRadioButton(kategori.toString());
            pilihan.setOpaque(false);
            pilihan.setIconTextGap(7);
            pilihan.addActionListener(event -> gantiKategori());

            grup.add(pilihan);
            pilihanKategori.put(kategori, pilihan);
        }

        pilihanKategori.get(KategoriSampah.KERTAS).setSelected(true);

        return Susun.mendatar(14, pilihanKategori.values().toArray(new JRadioButton[0]));
    }

    private void siapkanTabel() {

        comboKategori.addItem(SEMUA_KATEGORI);
        for (KategoriSampah kategori : KategoriSampah.values()) {
            comboKategori.addItem(kategori.toString());
        }

        PengamatTeks.pasang(kolomCari, this::saring);
        comboKategori.addActionListener(event -> saring());
        comboStatus.addActionListener(event -> saring());

        tabel.saatDipilih(this::aturTombol);
        tabel.saatDibuka(this::tampilkanRincian);
        tabel.saatDihapus(this::hapusSetoran);

        tombolUbah.addActionListener(event -> ubahSetoran());
        tombolHapus.addActionListener(event -> hapusSetoran());
        aturTombol();
    }

    // Setoran yang sudah selesai dikunci, jadi tombolnya dinonaktifkan
    private void aturTombol() {
        SetoranSampah setoran = tabel.ambilTerpilih();
        boolean dapatDiubah = setoran != null && setoran.isMenunggu();
        tombolUbah.setEnabled(dapatDiubah);
        tombolHapus.setEnabled(dapatDiubah);
    }

    // ==========================================
    // MEMUAT DAN MENYARING DATA
    // ==========================================

    @Override
    void muatData() {
        isiPilihan(comboNasabah, bank.ambilNasabah(), ambilPilihan(comboNasabah));
        isiPilihanJenis(ambilPilihan(comboJenis));
        tabel.isi(bank.ambilSetoran());
        perbaruiRingkasan();
    }

    private KategoriSampah ambilKategori() {

        for (Map.Entry<KategoriSampah, JRadioButton> item : pilihanKategori.entrySet()) {
            if (item.getValue().isSelected()) {
                return item.getKey();
            }
        }

        throw new IllegalStateException("Selalu ada satu kategori yang terpilih.");
    }

    private void gantiKategori() {
        form.aturPesan("");
        isiPilihanJenis(null);
    }

    // Jenis nonaktif disembunyikan, kecuali yang dipakai setoran yang diubah
    private void isiPilihanJenis(JenisSampah dipilih) {

        JenisSampah jenisLama = sedangDiubah == null ? null : sedangDiubah.getJenis();

        List<JenisSampah> pilihan = bank.ambilKatalog().stream()
            .filter(jenis -> jenis.getKategori() == ambilKategori())
            .filter(jenis -> jenis.isAktif() || jenis == jenisLama)
            .toList();

        isiPilihan(comboJenis, pilihan, dipilih);

        if (ambilPilihan(comboJenis) == null) {
            kolomHarga.setText("");
        }
    }

    private void saring() {

        Object kategori = comboKategori.getSelectedItem();
        Object status = comboStatus.getSelectedItem();

        tabel.saring(setoran ->
            cocok(
                setoran.getNasabah().getNama() + " " + setoran.getJenis().getNama(),
                kolomCari.getText()
            )
            && (kategori.equals(SEMUA_KATEGORI)
                || kategori.equals(setoran.getKategori().toString()))
            && (status.equals(SEMUA_STATUS) || status.equals(setoran.getStatus()))
        );

        perbaruiRingkasan();
    }

    // Dihitung dari baris yang sedang tampil
    private void perbaruiRingkasan() {

        double berat = 0;
        long nilai = 0;
        List<SetoranSampah> tampil = tabel.ambilTampil();

        for (SetoranSampah setoran : tampil) {
            berat += setoran.getBerat();
            nilai += setoran.hitungNilaiSetoran();
        }

        labelRingkasan.setText(
            tampil.size() + " setoran, " + FormatData.berat(berat)
            + ", " + FormatData.rupiah(nilai)
        );
    }

    // ==========================================
    // PANEL TIMBANGAN
    // ==========================================

    private void perbaruiTimbangan() {

        double berat = 0;
        long harga = 0;

        // Ketika angkanya belum lengkap diketik, timbangan menampilkan nol.
        // Pesan kesalahannya baru ditampilkan ketika tombol simpan diklik.
        try {
            berat = FormatData.bacaBerat(kolomBerat.getText());
        } catch (IllegalArgumentException e) {
            // Dibiarkan nol
        }

        try {
            harga = FormatData.bacaRupiah(kolomHarga.getText(), "Harga per kg");
        } catch (IllegalArgumentException e) {
            // Dibiarkan nol
        }

        labelBerat.setText(FormatData.beratTimbangan(berat));
        labelHarga.setText("x " + FormatData.rupiah(harga) + " per kg");
        labelNilai.setText(FormatData.rupiah(SetoranSampah.hitungNilai(berat, harga)));
    }

    // ==========================================
    // SIMPAN, UBAH, HAPUS
    // ==========================================

    private void simpanSetoran() {
        if (sedangDiubah == null) {
            coba(form, this::tambahSetoran);
        } else {
            coba(form, this::simpanPerubahan);
        }
    }

    private void tambahSetoran() {

        Nasabah nasabah = ambilPilihan(comboNasabah);
        JenisSampah jenis = ambilPilihan(comboJenis);
        pastikanDipilih(nasabah, jenis);

        SetoranSampah setoran =
            bank.tambahSetoran(nasabah, jenis, bacaBerat(), bacaHarga());
        selesaiMenyimpan(setoran, " disimpan.");
    }

    private void simpanPerubahan() {

        JenisSampah jenis = ambilPilihan(comboJenis);
        pastikanDipilih(sedangDiubah.getNasabah(), jenis);

        SetoranSampah setoran = sedangDiubah;
        bank.ubahSetoran(setoran, jenis, bacaBerat(), bacaHarga());
        selesaiMenyimpan(setoran, " diubah.");
    }

    // Diperiksa lebih dulu agar pesannya sesuai urutan isian di form
    private void pastikanDipilih(Nasabah nasabah, JenisSampah jenis) {
        if (nasabah == null) {
            throw new IllegalArgumentException("Pilih nasabah terlebih dahulu.");
        }

        if (jenis == null) {
            throw new IllegalArgumentException("Pilih jenis sampah terlebih dahulu.");
        }
    }

    private double bacaBerat() {
        return FormatData.bacaBerat(kolomBerat.getText());
    }

    private long bacaHarga() {
        return FormatData.bacaRupiah(kolomHarga.getText(), "Harga per kg");
    }

    private void selesaiMenyimpan(SetoranSampah setoran, String akhiran) {
        jendela.beriTahu(
            "Setoran " + setoran.getNasabah().getNama() + " senilai "
            + FormatData.rupiah(setoran.hitungNilaiSetoran()) + akhiran
        );
        bersihkanForm();
        muatData();
    }

    private void ubahSetoran() {

        SetoranSampah setoran = tabel.ambilTerpilih();
        sedangDiubah = setoran;

        form.aturJudul("Ubah setoran");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        // Pemilik dan kategori setoran tidak boleh diganti
        comboNasabah.setSelectedItem(setoran.getNasabah());
        comboNasabah.setEnabled(false);
        pilihanKategori.get(setoran.getKategori()).setSelected(true);
        pilihanKategori.values().forEach(pilihan -> pilihan.setEnabled(false));

        isiPilihanJenis(setoran.getJenis());
        kolomBerat.setText(FormatData.beratUntukForm(setoran.getBerat()));
        kolomHarga.setText(String.valueOf(setoran.getHargaPerKg()));

        form.aturPesan("");
        kolomBerat.requestFocusInWindow();
        kolomBerat.selectAll();
    }

    private void hapusSetoran() {

        SetoranSampah setoran = tabel.ambilTerpilih();

        // Tombol Delete di keyboard tidak ikut nonaktif seperti tombol Hapus
        if (setoran == null || !setoran.isMenunggu()) {
            return;
        }

        boolean setuju = jendela.konfirmasi(
            "Hapus setoran " + setoran.getNasabah().getNama() + "?",
            setoran.getJenis().getNama() + " seberat "
                + FormatData.berat(setoran.getBerat()) + " senilai "
                + FormatData.rupiah(setoran.hitungNilaiSetoran())
                + " akan dihapus dan saldo nasabah berkurang.",
            "Hapus"
        );

        if (setuju && coba(null, () -> bank.hapusSetoran(setoran))) {
            jendela.beriTahu("Setoran " + setoran.getNasabah().getNama() + " dihapus.");

            // Jika setoran yang dihapus sedang dibuka di form, tutup formnya
            if (setoran == sedangDiubah) {
                bersihkanForm();
            }

            muatData();
        }
    }

    private void bersihkanForm() {

        sedangDiubah = null;

        form.aturJudul("Catat setoran");
        tombolSimpan.setText("Simpan setoran");
        tombolBatal.setText("Bersihkan");

        comboNasabah.setEnabled(true);
        comboNasabah.setSelectedItem(null);
        pilihanKategori.values().forEach(pilihan -> pilihan.setEnabled(true));
        isiPilihanJenis(null);
        kolomBerat.setText("");

        form.aturPesan("");
        perbaruiTimbangan();
    }

    // ==========================================
    // RINCIAN
    // ==========================================

    // Tampil ketika baris tabel diklik dua kali
    private void tampilkanRincian() {

        SetoranSampah setoran = tabel.ambilTerpilih();

        JPanel data = Gaya.panelPolos(new GridLayout(0, 2, 24, 6));
        tambahRincian(data, "Nasabah", setoran.getNasabah().getNama());
        tambahRincian(data, "Waktu", FormatData.waktu(setoran.getTanggal()));
        tambahRincian(data, "Kategori", setoran.getKategori().toString());
        tambahRincian(data, "Jenis", setoran.getJenis().getNama());
        tambahRincian(data, "Berat", FormatData.berat(setoran.getBerat()));
        tambahRincian(data, "Harga per kg", FormatData.rupiah(setoran.getHargaPerKg()));
        tambahRincian(data, "Nilai", FormatData.rupiah(setoran.hitungNilaiSetoran()));
        tambahRincian(data, "Status", setoran.getStatus());

        jendela.tampilkanRincian("Rincian setoran", data);
    }

    private static void tambahRincian(JPanel panel, String nama, String isi) {
        panel.add(Gaya.labelRedup(nama));
        panel.add(Gaya.label(isi));
    }
}
