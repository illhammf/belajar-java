package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.data.DataContoh;
import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.IkonKategori;
import project_ecocycle.pertemuan_13.gaya.IkonMenu;
import project_ecocycle.pertemuan_13.gaya.PanelBulat;
import project_ecocycle.pertemuan_13.model.KategoriSampah;
import project_ecocycle.pertemuan_13.model.Penjemputan;
import project_ecocycle.pertemuan_13.model.Ringkasan;
import project_ecocycle.pertemuan_13.model.SetoranSampah;

// Ringkasan kegiatan bank sampah
class HalamanBeranda extends Halaman {

    private static final int JUMLAH_BULAN = 6;
    private static final int JUMLAH_BARIS = 5;

    private final JLabel labelBerat = Gaya.labelAngka("0,00", 42, Gaya.TIMBANGAN_ANGKA);
    private final JLabel labelJumlah = labelTimbangan("");
    private final JLabel labelNilai = Gaya.labelAngka("", 21, Color.WHITE);
    private final JLabel labelSaldo = Gaya.labelAngka("", 21, Color.WHITE);
    private final JLabel labelMenunggu = Gaya.labelAngka("", 21, Color.WHITE);
    private final JLabel labelNasabah = Gaya.labelAngka("", 21, Color.WHITE);

    private final JPanel panelKosong = PanelBulat.isi(new BorderLayout(0, 12));
    private final JPanel panelPeringatan = PanelBulat.peringatan(new BorderLayout(12, 0));
    private final JLabel labelPeringatan =
        Gaya.label("", Font.PLAIN, 13, Gaya.waspadaTeks);

    private final GrafikBatang grafikBulanan = new GrafikBatang();
    private final GrafikKategori grafikKategori = new GrafikKategori(20);
    private final PanelDaftar daftarSetoran = new PanelDaftar();
    private final PanelDaftar daftarJadwal = new PanelDaftar();

    HalamanBeranda(JendelaUtama jendela) {

        super(jendela, "Beranda", "Kegiatan bank sampah sejauh ini");

        siapkanPanelKosong();
        siapkanPeringatan();

        JPanel isi = Gaya.panelPolos(new BorderLayout(0, 18));
        isi.setBorder(BorderFactory.createEmptyBorder(0, 0, 22, 14));
        isi.add(panelKosong, BorderLayout.NORTH);
        isi.add(Susun.tegak(
            18, buatTimbangan(), panelPeringatan, buatRincian()
        ), BorderLayout.CENTER);

        // Tepi kanan dipersempit agar scroll bar tidak menempel pada panel
        setBorder(BorderFactory.createEmptyBorder(18, 28, 0, 14));
        add(Gaya.gulirHalaman(isi, Gaya.latar), BorderLayout.CENTER);
    }

    // ==========================================
    // MENYUSUN TAMPILAN
    // ==========================================

    private void siapkanPanelKosong() {

        JButton tombol = Gaya.tombolUtama("Isi data contoh");
        tombol.addActionListener(event -> isiDataContoh());

        panelKosong.add(
            Gaya.judulBagian("Belum ada nasabah yang terdaftar"), BorderLayout.NORTH);
        panelKosong.add(new TeksPanjang(
            "Tambahkan nasabah pertama melalui menu Data nasabah. Untuk mencoba "
                + "aplikasinya dulu, gunakan data contoh.",
            600, Gaya.teks
        ), BorderLayout.CENTER);
        panelKosong.add(Susun.mendatar(0, tombol), BorderLayout.SOUTH);
    }

    private void siapkanPeringatan() {
        JButton tombol = new JButton("Lihat jadwal");
        tombol.addActionListener(event -> jendela.buka(IkonMenu.PENJEMPUTAN));
        panelPeringatan.add(labelPeringatan, BorderLayout.CENTER);
        panelPeringatan.add(tombol, BorderLayout.EAST);
    }

    // Panel timbangan: hasil bulan ini
    private JPanel buatTimbangan() {

        JPanel hasil = Susun.tegak(
            2,
            labelTimbangan("Terkumpul bulan ini"),
            Susun.mendatar(
                8, labelBerat, Gaya.labelAngka("kg", 20, Gaya.TIMBANGAN_ANGKA)),
            labelJumlah
        );

        // GridLayout membuat keempat angka memiliki ukuran kotak yang sama
        JPanel angka = Gaya.panelPolos(new GridLayout(2, 2, 24, 12));
        angka.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
        angka.add(Susun.tegak(2, labelTimbangan("Nilai bulan ini"), labelNilai));
        angka.add(Susun.tegak(2, labelTimbangan("Saldo semua nasabah"), labelSaldo));
        angka.add(Susun.tegak(2, labelTimbangan("Menunggu diproses"), labelMenunggu));
        angka.add(Susun.tegak(2, labelTimbangan("Nasabah terdaftar"), labelNasabah));

        JButton tombol = Gaya.tombolTerang("Catat setoran");
        tombol.addActionListener(event -> jendela.buka(IkonMenu.SETORAN));

        // GridBagLayout tanpa pengaturan menempatkan isinya tepat di tengah
        JPanel tempatTombol = Gaya.panelPolos(new GridBagLayout());
        tempatTombol.add(tombol);

        JPanel panel = PanelBulat.timbangan(new BorderLayout(12, 0));
        panel.add(hasil, BorderLayout.WEST);
        panel.add(angka, BorderLayout.CENTER);
        panel.add(tempatTombol, BorderLayout.EAST);
        return panel;
    }

    private static JLabel labelTimbangan(String isi) {
        return Gaya.label(isi, Font.PLAIN, 13, Gaya.TIMBANGAN_REDUP);
    }

    // Empat panel dalam dua kolom. Kolom kiri lebih lebar karena berisi grafik.
    private JPanel buatRincian() {

        JPanel panel = Gaya.panelPolos(new GridBagLayout());

        tambahPanel(panel, 0, 0, "Nilai setoran per bulan", null, grafikBulanan);
        tambahPanel(panel, 1, 0, "Berat menurut kategori",
            JUMLAH_BULAN + " bulan terakhir", grafikKategori);
        tambahPanel(panel, 0, 1, "Setoran terbaru", null, daftarSetoran);
        tambahPanel(panel, 1, 1, "Penjemputan berikutnya", null, daftarJadwal);

        return panel;
    }

    private void tambahPanel(JPanel induk, int kolom, int baris, String judul,
                             String keterangan, JComponent isi) {

        JPanel kepala = keterangan == null
            ? Susun.tegak(0, Gaya.judulBagian(judul))
            : Susun.tegak(0, Gaya.judulBagian(judul), Gaya.labelRedup(keterangan));

        JPanel panel = PanelBulat.isi(new BorderLayout());
        panel.add(Susun.tegak(12, kepala, isi), BorderLayout.NORTH);

        // weightx membagi lebar 60% untuk kolom pertama dan 40% untuk kedua
        GridBagConstraints aturan = new GridBagConstraints();
        aturan.gridx = kolom;
        aturan.gridy = baris;
        aturan.weightx = kolom == 0 ? 0.6 : 0.4;
        aturan.fill = GridBagConstraints.BOTH;
        aturan.insets = new Insets(baris == 0 ? 0 : 18, kolom == 0 ? 0 : 18, 0, 0);

        induk.add(new PanelLentur(panel), aturan);
    }

    // ==========================================
    // MENGISI DATA
    // ==========================================

    @Override
    void muatData() {

        LocalDate hariIni = LocalDate.now();
        LocalDate awalBulan = hariIni.withDayOfMonth(1);

        // reduce() menjumlahkan ringkasan ketiga kategori menjadi satu
        Ringkasan bulanIni = bank.ringkasPerKategori(awalBulan, hariIni).values()
            .stream().reduce(Ringkasan.KOSONG, Ringkasan::tambah);

        labelBerat.setText(FormatData.beratTimbangan(bulanIni.totalBerat()));
        labelJumlah.setText("dari " + bulanIni.jumlahSetoran() + " setoran");
        labelNilai.setText(FormatData.rupiah(bulanIni.totalNilai()));
        labelSaldo.setText(FormatData.rupiah(bank.hitungSaldoSemuaNasabah()));
        labelMenunggu.setText(bank.ambilAntrean().size() + " setoran");
        labelNasabah.setText(bank.ambilNasabah().size() + " orang");

        panelKosong.setVisible(!bank.adaNasabah());

        grafikBulanan.isi(bank.ringkasPerBulan(JUMLAH_BULAN));

        Map<KategoriSampah, Ringkasan> perKategori = bank.ringkasPerKategori(
            awalBulan.minusMonths(JUMLAH_BULAN - 1), hariIni
        );
        grafikKategori.isi(perKategori);

        isiSetoranTerbaru();
        isiJadwal();
    }

    private void isiSetoranTerbaru() {

        List<BarisDaftar> hasil = new ArrayList<>();

        for (SetoranSampah setoran : bank.ambilSetoran()) {
            if (hasil.size() == JUMLAH_BARIS) {
                break;
            }

            hasil.add(new BarisDaftar(
                new IkonKategori(setoran.getKategori()),
                setoran.getNasabah().getNama(),
                setoran.getJenis().getNama() + ", "
                    + FormatData.berat(setoran.getBerat()),
                FormatData.rupiah(setoran.hitungNilaiSetoran())
            ));
        }

        daftarSetoran.isi(hasil, "Belum ada setoran yang dicatat.");
    }

    private void isiJadwal() {

        List<BarisDaftar> hasil = new ArrayList<>();
        int terlambat = 0;
        int hariIni = 0;

        for (Penjemputan jadwal : bank.ambilPenjemputan()) {
            if (!jadwal.isDijadwalkan()) {
                continue;
            }

            if (jadwal.isTerlambat()) {
                terlambat++;
            } else if (jadwal.getJadwal().toLocalDate().equals(LocalDate.now())) {
                hariIni++;
            }

            if (hasil.size() < JUMLAH_BARIS) {
                hasil.add(new BarisDaftar(
                    null, jadwal.getNasabah().getNama(), jadwal.getAlamat(),
                    namaHari(jadwal) + ", " + FormatData.jam(jadwal.getJadwal())
                ));
            }
        }

        daftarJadwal.isi(hasil, "Tidak ada penjemputan yang dijadwalkan.");
        tampilkanPeringatan(terlambat, hariIni);
    }

    private void tampilkanPeringatan(int terlambat, int hariIni) {

        if (terlambat > 0) {
            labelPeringatan.setText(
                terlambat + " penjemputan sudah melewati jadwal dan belum diselesaikan."
            );
        } else {
            labelPeringatan.setText(hariIni + " penjemputan dijadwalkan hari ini.");
        }

        panelPeringatan.setVisible(terlambat + hariIni > 0);
    }

    private String namaHari(Penjemputan jadwal) {

        LocalDate tanggal = jadwal.getJadwal().toLocalDate();
        LocalDate hariIni = LocalDate.now();

        if (jadwal.isTerlambat()) {
            return "Terlambat";
        } else if (tanggal.equals(hariIni)) {
            return "Hari ini";
        } else if (tanggal.equals(hariIni.plusDays(1))) {
            return "Besok";
        }

        return FormatData.tanggal(tanggal);
    }

    // Tombol ini hanya tampil ketika belum ada nasabah sama sekali
    private void isiDataContoh() {
        DataContoh.isi(bank);
        jendela.beriTahu("Data contoh berhasil dimasukkan.");
        muatData();
    }
}
