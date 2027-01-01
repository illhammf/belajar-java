package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.IkonKategori;
import project_ecocycle.pertemuan_13.gaya.IkonMenu;
import project_ecocycle.pertemuan_13.gaya.IkonNomor;
import project_ecocycle.pertemuan_13.gaya.PanelBulat;
import project_ecocycle.pertemuan_13.model.SetoranSampah;

// Memproses setoran menurut urutan masuknya (Queue, FIFO)
class HalamanAntrean extends Halaman {

    private static final String ADA_ANTREAN = "ada";
    private static final String KOSONG = "kosong";

    // CardLayout menampilkan salah satu: giliran terdepan atau pesan kosong
    private final CardLayout susunanKiri = new CardLayout();
    private final JPanel panelKiri = Gaya.panelPolos(susunanKiri);

    private final JLabel labelNasabah = Gaya.label("", Font.BOLD, 23, Gaya.teks);
    private final JLabel labelBerat = Gaya.label("", Font.BOLD, 23, Gaya.teks);
    private final JLabel labelKategori = Gaya.label("");
    private final JLabel labelRincian = Gaya.label("");
    private final JLabel labelWaktu = Gaya.labelRedup("");
    private final PanelDaftar daftarLangkah = new PanelDaftar();
    private final JButton tombolProses = Gaya.tombolUtama("Tandai selesai diproses");

    private final JLabel labelJumlah = Gaya.labelRedup("");
    private final PanelDaftar daftarAntrean = new PanelDaftar();
    private final JButton tombolProsesSemua = new JButton("Proses semua");

    HalamanAntrean(JendelaUtama jendela) {

        super(jendela, "Antrean daur ulang",
            "Setoran diproses menurut urutan masuknya");

        panelKiri.setPreferredSize(new Dimension(450, 0));
        panelKiri.add(keAtas(buatPanelGiliran()), ADA_ANTREAN);
        panelKiri.add(keAtas(buatPanelKosong()), KOSONG);

        add(panelKiri, BorderLayout.WEST);
        add(buatPanelBerikutnya(), BorderLayout.CENTER);

        tombolProses.addActionListener(event -> prosesTerdepan());
        tombolProsesSemua.addActionListener(event -> prosesSemua());
        setTombolBawaan(tombolProses);
    }

    // BorderLayout.NORTH menjaga tinggi panel tetap seperlunya
    private static JPanel keAtas(JPanel isi) {
        JPanel panel = Gaya.panelPolos(new BorderLayout());
        panel.add(isi, BorderLayout.NORTH);
        return panel;
    }

    private JPanel buatPanelGiliran() {

        labelKategori.setIconTextGap(8);

        JPanel panel = PanelBulat.isi(new BorderLayout());
        panel.add(Susun.tegak(
            16,
            Gaya.judulBagian("Giliran sekarang"),
            Susun.kiriKanan(labelNasabah, labelBerat),
            Susun.tegak(4, labelKategori, labelRincian, labelWaktu),
            Susun.tegak(4, Gaya.labelRedup("Langkah daur ulang"), daftarLangkah),
            Susun.mendatar(0, tombolProses)
        ), BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelKosong() {

        JButton tombol = new JButton("Catat setoran");
        tombol.addActionListener(event -> jendela.buka(IkonMenu.SETORAN));

        JPanel panel = PanelBulat.isi(new BorderLayout());
        panel.add(Susun.tegak(
            12,
            Gaya.judulBagian("Antrean kosong"),
            new TeksPanjang(
                "Semua setoran sudah diproses. Setoran baru otomatis masuk ke "
                    + "antrean ini.", 410, Gaya.teks),
            Susun.mendatar(0, tombol)
        ), BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelBerikutnya() {

        JPanel panel = PanelBulat.isi(new BorderLayout(0, 12));
        panel.add(Susun.kiriKanan(
            Susun.tegak(2, Gaya.judulBagian("Berikutnya"), labelJumlah),
            Susun.mendatar(0, tombolProsesSemua)
        ), BorderLayout.NORTH);

        panel.add(
            Gaya.gulirHalaman(daftarAntrean, Gaya.permukaan), BorderLayout.CENTER);
        return panel;
    }

    // ==========================================
    // MENGISI DATA
    // ==========================================

    @Override
    void muatData() {

        List<SetoranSampah> antrean = bank.ambilAntrean();

        susunanKiri.show(panelKiri, antrean.isEmpty() ? KOSONG : ADA_ANTREAN);
        tombolProsesSemua.setEnabled(!antrean.isEmpty());

        if (!antrean.isEmpty()) {
            tampilkanGiliran(antrean.get(0));
        }

        tampilkanSisanya(antrean);
    }

    private void tampilkanGiliran(SetoranSampah setoran) {

        labelNasabah.setText(setoran.getNasabah().getNama());
        labelBerat.setText(FormatData.berat(setoran.getBerat()));
        labelKategori.setText(setoran.getKategori().toString());
        labelKategori.setIcon(new IkonKategori(setoran.getKategori()));
        labelRincian.setText(setoran.getRincian());
        labelWaktu.setText("Masuk " + FormatData.waktu(setoran.getTanggal()));

        // Polymorphism: method yang sama menghasilkan langkah berbeda sesuai
        // class objeknya (SetoranKertas, SetoranPlastik, atau SetoranBotolPET).
        List<BarisDaftar> langkah = new ArrayList<>();

        for (String isi : setoran.prosesDaurUlang()) {
            langkah.add(new BarisDaftar(
                new IkonNomor(langkah.size() + 1), isi, null, null));
        }

        daftarLangkah.isi(langkah, "");
    }

    // Dimulai dari posisi 1, karena yang terdepan sudah tampil di panel kiri
    private void tampilkanSisanya(List<SetoranSampah> antrean) {

        List<BarisDaftar> hasil = new ArrayList<>();

        for (int i = 1; i < antrean.size(); i++) {
            SetoranSampah setoran = antrean.get(i);

            hasil.add(new BarisDaftar(
                new IkonNomor(i + 1),
                setoran.getNasabah().getNama(),
                setoran.getKategori() + ", " + setoran.getJenis().getNama(),
                FormatData.berat(setoran.getBerat())
            ));
        }

        labelJumlah.setText(
            hasil.isEmpty() ? "Tidak ada setoran lain yang menunggu."
                            : hasil.size() + " setoran menunggu setelahnya."
        );
        daftarAntrean.isi(hasil, "");
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    private void prosesTerdepan() {
        coba(null, () -> {
            SetoranSampah setoran = bank.prosesTerdepan();
            jendela.beriTahu(
                "Setoran " + setoran.getNasabah().getNama() + " selesai diproses."
            );
            muatData();
        });
    }

    private void prosesSemua() {

        boolean setuju = jendela.konfirmasi(
            "Proses " + bank.ambilAntrean().size() + " setoran sekaligus?",
            "Setoran yang sudah diproses dikunci, sehingga berat dan harganya "
                + "tidak dapat diubah lagi.",
            "Proses semua"
        );

        if (setuju) {
            jendela.beriTahu(bank.prosesSemua() + " setoran selesai diproses.");
            muatData();
        }
    }
}
