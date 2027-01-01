package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.Comparator;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.PanelBulat;
import project_ecocycle.pertemuan_13.model.Nasabah;
import project_ecocycle.pertemuan_13.model.TransaksiSaldo;

// Melihat riwayat saldo dan mencatat penarikan
class HalamanSaldo extends Halaman {

    private final JComboBox<Nasabah> comboNasabah =
        Gaya.denganPetunjuk(new JComboBox<>(), "Pilih nasabah");
    private final JLabel labelSaldo = Gaya.labelAngka("Rp0", 36, Gaya.TIMBANGAN_ANGKA);
    private final JLabel labelMasuk = labelTimbangan("Rp0");
    private final JLabel labelKeluar = labelTimbangan("Rp0");

    private final PanelForm form = new PanelForm("Tarik saldo");
    private final JTextField kolomJumlah =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: 50.000");
    private final JTextField kolomKeterangan =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: Ditarik tunai");
    private final JButton tombolTarik = Gaya.tombolUtama("Tarik saldo");

    private final JLabel labelRiwayat = Gaya.judulBagian("Riwayat saldo");
    private final Tabel<TransaksiSaldo> tabel = new Tabel<>(
        "Belum ada transaksi untuk ditampilkan.",
        List.of(
            new Kolom<TransaksiSaldo>(
                "Tanggal", 110, t -> FormatData.tanggal(t.tanggal().toLocalDate()))
                .barisKedua(t -> "pukul " + FormatData.jam(t.tanggal()))
                .urutkan(Comparator.comparing(TransaksiSaldo::tanggal))
                .tetap(),
            new Kolom<>("Keterangan", 200, TransaksiSaldo::keterangan),
            new Kolom<TransaksiSaldo>("Masuk", 96, t -> kosongJikaNol(t.masuk()))
                .angka(TransaksiSaldo::masuk),
            new Kolom<TransaksiSaldo>("Keluar", 96, t -> kosongJikaNol(t.keluar()))
                .angka(TransaksiSaldo::keluar),
            new Kolom<TransaksiSaldo>(
                "Saldo", 100, t -> FormatData.rupiah(t.saldoBerjalan()))
                .angka(TransaksiSaldo::saldoBerjalan)
        )
    );

    HalamanSaldo(JendelaUtama jendela) {

        super(jendela, "Saldo", "Riwayat uang masuk dan penarikan nasabah");

        form.tambah("Jumlah (Rp)", kolomJumlah);
        form.tambah("Keterangan (boleh kosong)", kolomKeterangan);
        form.tambahTombol(tombolTarik);

        add(kolomKiri(
            Susun.tegak(6, Gaya.labelRedup("Nasabah"), comboNasabah),
            buatTimbangan(), form
        ), BorderLayout.WEST);
        add(panelTabel(labelRiwayat, tabel, null), BorderLayout.CENTER);

        kolomJumlah.addKeyListener(new HanyaAngka());
        comboNasabah.addActionListener(event -> {
            form.aturPesan("");
            tampilkanSaldo();
        });
        tombolTarik.addActionListener(event -> tarikSaldo());
        setTombolBawaan(tombolTarik);
    }

    private JPanel buatTimbangan() {

        JPanel panel = PanelBulat.timbangan(new BorderLayout());
        panel.add(Susun.tegak(
            3,
            labelTimbangan("Saldo saat ini"),
            labelSaldo,
            Susun.kiriKanan(labelTimbangan("Total setoran"), labelMasuk),
            Susun.kiriKanan(labelTimbangan("Sudah ditarik"), labelKeluar)
        ), BorderLayout.CENTER);
        return panel;
    }

    private static JLabel labelTimbangan(String isi) {
        return Gaya.label(isi, Font.PLAIN, 13, Gaya.TIMBANGAN_REDUP);
    }

    private static String kosongJikaNol(long nilai) {
        return nilai == 0 ? "" : FormatData.rupiah(nilai);
    }

    // ==========================================
    // MEMUAT DATA
    // ==========================================

    // Dipanggil dari halaman Nasabah melalui tombol Lihat saldo
    void pilihNasabah(Nasabah nasabah) {
        isiPilihan(comboNasabah, bank.ambilNasabah(), nasabah);
        form.aturPesan("");
    }

    @Override
    void muatData() {
        isiPilihan(comboNasabah, bank.ambilNasabah(), ambilPilihan(comboNasabah));
        tampilkanSaldo();
    }

    private void tampilkanSaldo() {

        Nasabah nasabah = ambilPilihan(comboNasabah);

        if (nasabah == null) {
            labelRiwayat.setText("Riwayat saldo");
            labelSaldo.setText("Rp0");
            labelMasuk.setText("Rp0");
            labelKeluar.setText("Rp0");
            tabel.isi(List.of());
            return;
        }

        labelRiwayat.setText("Riwayat saldo " + nasabah.getNama());
        labelSaldo.setText(FormatData.rupiah(bank.hitungSaldo(nasabah)));
        labelMasuk.setText(FormatData.rupiah(bank.hitungTotalSetoran(nasabah)));
        labelKeluar.setText(FormatData.rupiah(bank.hitungTotalPenarikan(nasabah)));
        tabel.isi(bank.ambilRiwayatSaldo(nasabah));
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    private void tarikSaldo() {
        coba(form, () -> {

            Nasabah nasabah = ambilPilihan(comboNasabah);

            if (nasabah == null) {
                throw new IllegalArgumentException("Pilih nasabah terlebih dahulu.");
            }

            long jumlah =
                FormatData.bacaRupiah(kolomJumlah.getText(), "Jumlah penarikan");

            // Penarikan tidak dapat dibatalkan, jadi jumlahnya ditanyakan ulang
            boolean setuju = jendela.konfirmasi(
                "Tarik " + FormatData.rupiah(jumlah) + " dari saldo "
                    + nasabah.getNama() + "?",
                "Penarikan yang sudah dicatat tidak dapat diubah atau dihapus.",
                "Tarik saldo"
            );

            if (!setuju) {
                return;
            }

            bank.tarikSaldo(nasabah, jumlah, kolomKeterangan.getText());
            jendela.beriTahu(
                "Penarikan " + FormatData.rupiah(jumlah) + " untuk "
                + nasabah.getNama() + " dicatat."
            );
            kolomJumlah.setText("");
            kolomKeterangan.setText("");
            tampilkanSaldo();
        });
    }
}
