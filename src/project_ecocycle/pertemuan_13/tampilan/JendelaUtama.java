package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.EnumMap;
import java.util.Map;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

import project_ecocycle.pertemuan_13.data.BankSampah;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.IkonMenu;
import project_ecocycle.pertemuan_13.model.Nasabah;

// Jendela aplikasi: menu di kiri, halaman di tengah, dan baris status di bawah.
// Setiap halaman dikenali dari ikon menunya, misalnya IkonMenu.SETORAN.
public class JendelaUtama extends JFrame {

    private static final String STATUS_BIASA =
        "Data hanya tersimpan selama aplikasi terbuka.";

    private final transient BankSampah bank;

    private final Map<IkonMenu, Halaman> daftarHalaman = new EnumMap<>(IkonMenu.class);
    private final Map<IkonMenu, TombolMenu> daftarMenu = new EnumMap<>(IkonMenu.class);
    private IkonMenu halamanAktif = IkonMenu.BERANDA;

    private CardLayout susunanHalaman;
    private JPanel tempatHalaman;
    private JPanel barisStatus;
    private JLabel labelStatus;

    // javax.swing.Timer menjalankan aksinya di thread yang sama dengan tampilan
    private final Timer pewaktuStatus =
        new Timer(5000, event -> aturStatus(STATUS_BIASA, false));

    public JendelaUtama(BankSampah bank) {

        super("EcoCycle - Bank Sampah");
        this.bank = bank;

        pewaktuStatus.setRepeats(false);

        setIconImage(Gaya.ikonAplikasi());
        setMinimumSize(new Dimension(1120, 660));
        aturUkuran();
        aturTombolTutup();
        pasangPintasan();
        susunTampilan();
    }

    // Ukuran disesuaikan jika layarnya lebih kecil dari 1280 x 800
    private void aturUkuran() {

        Rectangle layar = GraphicsEnvironment.getLocalGraphicsEnvironment()
            .getMaximumWindowBounds();

        setSize(Math.min(1280, layar.width), Math.min(800, layar.height));
        setLocationRelativeTo(null);
    }

    // Dipanggil ketika aplikasi dibuka dan setiap kali tema diganti
    private void susunTampilan() {

        susunanHalaman = new CardLayout();
        tempatHalaman = new JPanel(susunanHalaman);
        daftarHalaman.clear();
        daftarMenu.clear();

        tambahHalaman(IkonMenu.BERANDA, new HalamanBeranda(this));
        tambahHalaman(IkonMenu.SETORAN, new HalamanSetoran(this));
        tambahHalaman(IkonMenu.ANTREAN, new HalamanAntrean(this));
        tambahHalaman(IkonMenu.PENJEMPUTAN, new HalamanPenjemputan(this));
        tambahHalaman(IkonMenu.NASABAH, new HalamanNasabah(this));
        tambahHalaman(IkonMenu.SALDO, new HalamanSaldo(this));
        tambahHalaman(IkonMenu.HARGA, new HalamanHarga(this));
        tambahHalaman(IkonMenu.LAPORAN, new HalamanLaporan(this));

        JPanel isi = new JPanel(new BorderLayout());
        isi.add(buatMenu(), BorderLayout.WEST);
        isi.add(tempatHalaman, BorderLayout.CENTER);
        isi.add(buatBarisStatus(), BorderLayout.SOUTH);

        setContentPane(isi);
        revalidate();
        buka(halamanAktif);
    }

    private void tambahHalaman(IkonMenu kunci, Halaman halaman) {

        TombolMenu menu = new TombolMenu(halaman.getJudul(), kunci);
        menu.addActionListener(event -> buka(kunci));

        daftarMenu.put(kunci, menu);
        daftarHalaman.put(kunci, halaman);
        tempatHalaman.add(halaman, kunci.name());
    }

    // ==========================================
    // BAGIAN JENDELA
    // ==========================================

    private JPanel buatMenu() {

        JPanel daftar = Susun.tegak(
            2,
            daftarMenu.get(IkonMenu.BERANDA),
            judulMenu("Setiap hari"),
            daftarMenu.get(IkonMenu.SETORAN),
            daftarMenu.get(IkonMenu.ANTREAN),
            daftarMenu.get(IkonMenu.PENJEMPUTAN),
            judulMenu("Nasabah"),
            daftarMenu.get(IkonMenu.NASABAH),
            daftarMenu.get(IkonMenu.SALDO),
            judulMenu("Pengelolaan"),
            daftarMenu.get(IkonMenu.HARGA),
            daftarMenu.get(IkonMenu.LAPORAN)
        );

        // ButtonGroup memastikan hanya satu menu yang terpilih
        ButtonGroup grup = new ButtonGroup();
        daftarMenu.values().forEach(grup::add);

        JPanel merek = Susun.tegak(
            0,
            Gaya.label("EcoCycle", Font.BOLD, 22, Color.WHITE),
            Gaya.label("Bank sampah", Font.PLAIN, 13, Gaya.MENU_REDUP)
        );
        merek.setBorder(BorderFactory.createEmptyBorder(0, 10, 12, 10));

        JCheckBox pilihanGelap = new JCheckBox("Mode gelap", Gaya.isGelap());
        pilihanGelap.setOpaque(false);
        pilihanGelap.setIconTextGap(8);
        pilihanGelap.setForeground(Color.WHITE);
        pilihanGelap.setBorder(BorderFactory.createEmptyBorder(8, 10, 4, 10));
        pilihanGelap.addActionListener(event -> ubahTema(pilihanGelap.isSelected()));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Gaya.menu);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 10, 10, 10));
        panel.setPreferredSize(new Dimension(212, 0));
        panel.add(Susun.tegak(0, merek, daftar), BorderLayout.NORTH);
        panel.add(pilihanGelap, BorderLayout.SOUTH);
        return panel;
    }

    private JLabel judulMenu(String judul) {
        JLabel label = Gaya.label(judul, Font.PLAIN, 12, Gaya.MENU_REDUP);
        label.setBorder(BorderFactory.createEmptyBorder(8, 12, 2, 12));
        return label;
    }

    private JPanel buatBarisStatus() {

        labelStatus = Gaya.label("");

        barisStatus = new JPanel(new BorderLayout());
        barisStatus.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, Gaya.garis),
            BorderFactory.createEmptyBorder(7, 28, 7, 28)
        ));
        barisStatus.add(labelStatus, BorderLayout.CENTER);
        barisStatus.add(Gaya.labelRedup("Tekan F1 untuk bantuan"), BorderLayout.EAST);

        aturStatus(STATUS_BIASA, false);
        return barisStatus;
    }

    // ==========================================
    // PERPINDAHAN HALAMAN
    // ==========================================

    void buka(IkonMenu kunci) {

        Halaman halaman = daftarHalaman.get(kunci);
        halamanAktif = kunci;

        daftarMenu.get(kunci).setSelected(true);
        susunanHalaman.show(tempatHalaman, kunci.name());
        getRootPane().setDefaultButton(halaman.getTombolBawaan());
        halaman.muatData();
    }

    // Membuka halaman Saldo dengan nasabah yang sudah terpilih
    void bukaSaldo(Nasabah nasabah) {
        HalamanSaldo halaman = (HalamanSaldo) daftarHalaman.get(IkonMenu.SALDO);
        halaman.pilihNasabah(nasabah);
        buka(IkonMenu.SALDO);
    }

    BankSampah getBank() {
        return bank;
    }

    // Semua komponen dibuat ulang dengan warna yang baru. Datanya tetap aman
    // karena berada di BankSampah, tetapi isian form yang belum disimpan kosong.
    private void ubahTema(boolean gelap) {
        Gaya.pasang(gelap);
        susunTampilan();
    }

    // ==========================================
    // KEYBOARD
    // ==========================================

    // KeyListener pada JFrame tidak berjalan ketika kursor berada di dalam
    // JTextField. Key Bindings tetap berjalan di mana pun fokusnya berada.
    private void pasangPintasan() {

        for (IkonMenu kunci : IkonMenu.values()) {
            pasangPintasan("ctrl " + (kunci.ordinal() + 1), () -> buka(kunci));
        }

        pasangPintasan("F1", this::tampilkanBantuan);
        pasangPintasan("F2", () -> buka(IkonMenu.SETORAN));
    }

    private void pasangPintasan(String tombol, Runnable aksi) {

        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke(tombol), tombol);

        getRootPane().getActionMap().put(tombol, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                aksi.run();
            }
        });
    }

    // ==========================================
    // PESAN DAN DIALOG
    // ==========================================

    // Pesan singkat setelah data berhasil disimpan. Hilang dengan sendirinya,
    // sehingga petugas tidak perlu menutup dialog setiap kali mencatat.
    void beriTahu(String pesan) {
        aturStatus(pesan, true);
        pewaktuStatus.restart();
    }

    private void aturStatus(String pesan, boolean penting) {
        labelStatus.setText(pesan);
        labelStatus.setFont(Gaya.huruf(penting ? Font.BOLD : Font.PLAIN, 13));
        labelStatus.setForeground(penting ? Gaya.hijauTeks : Gaya.redup);
        barisStatus.setBackground(penting ? Gaya.pilih : Gaya.latar);
    }

    void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(
            this, isiDialog("Permintaan tidak dapat diproses", pesan),
            "EcoCycle", JOptionPane.ERROR_MESSAGE
        );
    }

    void tampilkanRincian(String judul, JComponent isi) {
        JOptionPane.showMessageDialog(
            this, Susun.tegak(14, Gaya.judulBagian(judul), isi),
            "EcoCycle", JOptionPane.INFORMATION_MESSAGE
        );
    }

    // true jika pengguna menekan tombol tindakan. Pilihan awalnya Batal, agar
    // data tidak terhapus karena tombol Enter tertekan.
    boolean konfirmasi(String judul, String isi, String namaTindakan) {

        Object[] tombol = {namaTindakan, "Batal"};

        int pilihan = JOptionPane.showOptionDialog(
            this, isiDialog(judul, isi), "EcoCycle",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
            null, tombol, tombol[1]
        );

        return pilihan == 0;
    }

    private JPanel isiDialog(String judul, String isi) {
        TeksPanjang teksJudul = new TeksPanjang(judul, 400, Gaya.teks);
        teksJudul.setFont(Gaya.huruf(Font.BOLD, 15));
        return Susun.tegak(8, teksJudul, new TeksPanjang(isi, 400, Gaya.teks));
    }

    private void tampilkanBantuan() {

        JPanel daftar = Gaya.panelPolos(new GridLayout(0, 2, 24, 8));

        for (IkonMenu kunci : IkonMenu.values()) {
            tambahBantuan(
                daftar, "Ctrl + " + (kunci.ordinal() + 1),
                daftarHalaman.get(kunci).getJudul()
            );
        }

        tambahBantuan(daftar, "F2", "Catat setoran");
        tambahBantuan(daftar, "Enter", "Simpan form, atau buka baris tabel");
        tambahBantuan(daftar, "Delete", "Hapus baris tabel yang dipilih");

        tampilkanRincian("Tombol pintasan", daftar);
    }

    private static void tambahBantuan(JPanel daftar, String tombol, String kegunaan) {
        daftar.add(Gaya.label(tombol, Font.BOLD, 13, Gaya.teks));
        daftar.add(Gaya.label(kegunaan));
    }

    // ==========================================
    // MENUTUP APLIKASI
    // ==========================================

    // DO_NOTHING_ON_CLOSE membuat keputusan menutup jendela ada di tangan kita
    private void aturTombolTutup() {

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                tutup();
            }
        });
    }

    private void tutup() {

        boolean setuju = !bank.adaNasabah() || konfirmasi(
            "Tutup EcoCycle?",
            "Data belum disimpan ke database, sehingga seluruh catatan hilang "
                + "setelah aplikasi ditutup. Setoran dapat disimpan dulu melalui "
                + "tombol Ekspor CSV di halaman Laporan.",
            "Tutup aplikasi"
        );

        if (setuju) {
            pewaktuStatus.stop();
            dispose();  // Program selesai setelah jendela terakhir ditutup
        }
    }
}
