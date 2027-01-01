package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.data.EksporCsv;
import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.PanelBulat;
import project_ecocycle.pertemuan_13.model.KategoriSampah;
import project_ecocycle.pertemuan_13.model.Nasabah;
import project_ecocycle.pertemuan_13.model.Ringkasan;
import project_ecocycle.pertemuan_13.model.SetoranSampah;

// Ringkasan setoran pada periode yang dipilih
class HalamanLaporan extends Halaman {

    private static final String BULAN_INI = "Bulan ini";
    private static final String TIGA_BULAN = "3 bulan terakhir";
    private static final String ENAM_BULAN = "6 bulan terakhir";
    private static final String TAHUN_INI = "Tahun ini";

    private final JComboBox<String> comboPeriode = new JComboBox<>(
        new String[] {BULAN_INI, TIGA_BULAN, ENAM_BULAN, TAHUN_INI}
    );
    private final KolomWaktu pilihDari = KolomWaktu.tanggal();
    private final KolomWaktu pilihSampai = KolomWaktu.tanggal();
    private final JButton tombolTampilkan = new JButton("Tampilkan");
    private final JButton tombolEkspor = Gaya.tombolUtama("Ekspor CSV");

    private final JLabel labelBerat = Gaya.labelAngka("0,00", 42, Gaya.TIMBANGAN_ANGKA);
    private final JLabel labelNilai = Gaya.labelAngka("Rp0", 21, Color.WHITE);
    private final JLabel labelJumlah = labelTimbangan("");
    private final GrafikKategori grafikKategori = new GrafikKategori(12);

    // Setiap baris tabel adalah satu pasangan key dan value dari Map
    private final Tabel<Map.Entry<KategoriSampah, Ringkasan>> tabelKategori =
        new Tabel<>("", buatKolom(
            new Kolom<Map.Entry<KategoriSampah, Ringkasan>>(
                "Kategori", 120, baris -> baris.getKey().toString())
                .denganWarna(Map.Entry::getKey)
        ));
    private final Tabel<Map.Entry<Nasabah, Ringkasan>> tabelNasabah =
        new Tabel<>("Tidak ada setoran pada periode ini.", buatKolom(
            new Kolom<>("Nasabah", 120, baris -> baris.getKey().getNama())
        ));

    HalamanLaporan(JendelaUtama jendela) {

        super(jendela, "Laporan", "Ringkasan setoran menurut kategori dan nasabah");

        JPanel penyaring = Susun.kiriKanan(
            Susun.mendatar(
                10, comboPeriode, pilihDari, Gaya.label("sampai"), pilihSampai,
                tombolTampilkan
            ),
            Susun.mendatar(0, tombolEkspor)
        );

        JPanel ringkasan = Gaya.panelPolos(new BorderLayout(18, 0));
        ringkasan.add(buatTimbangan(), BorderLayout.WEST);
        ringkasan.add(buatPanel("Berat menurut kategori",
            grafikKategori, BorderLayout.NORTH), BorderLayout.CENTER);

        JPanel rincian = Gaya.panelPolos(new GridLayout(1, 2, 18, 0));
        rincian.add(buatPanel("Rincian kategori",
            tabelKategori.denganGulir(), BorderLayout.CENTER));
        rincian.add(buatPanel("Nasabah dengan setoran terberat",
            tabelNasabah.denganGulir(), BorderLayout.CENTER));

        JPanel isi = Gaya.panelPolos(new BorderLayout(0, 16));
        isi.add(Susun.tegak(16, penyaring, ringkasan), BorderLayout.NORTH);
        isi.add(rincian, BorderLayout.CENTER);
        add(isi, BorderLayout.CENTER);

        comboPeriode.setSelectedItem(ENAM_BULAN);
        isiTanggal();

        comboPeriode.addActionListener(event -> {
            isiTanggal();
            muatData();
        });
        tombolTampilkan.addActionListener(event -> muatData());
        tombolEkspor.addActionListener(event -> eksporCsv());
        setTombolBawaan(tombolTampilkan);
    }

    // Kolom pertama berbeda, sedangkan tiga kolom berikutnya sama untuk kedua
    // tabel. Dengan generic K, method ini dapat dipakai oleh keduanya.
    private static <K> List<Kolom<Map.Entry<K, Ringkasan>>> buatKolom(
            Kolom<Map.Entry<K, Ringkasan>> pertama) {

        return List.of(
            pertama,
            new Kolom<Map.Entry<K, Ringkasan>>(
                "Setoran", 76, b -> String.valueOf(b.getValue().jumlahSetoran()))
                .angka(b -> b.getValue().jumlahSetoran()),
            new Kolom<Map.Entry<K, Ringkasan>>(
                "Berat", 92, b -> FormatData.berat(b.getValue().totalBerat()))
                .angka(b -> b.getValue().totalBerat()),
            new Kolom<Map.Entry<K, Ringkasan>>(
                "Nilai", 96, b -> FormatData.rupiah(b.getValue().totalNilai()))
                .angka(b -> b.getValue().totalNilai())
        );
    }

    private JPanel buatTimbangan() {

        JPanel panel = PanelBulat.timbangan(new BorderLayout());
        panel.add(Susun.tegak(
            2,
            labelTimbangan("Terkumpul pada periode ini"),
            Susun.mendatar(
                8, labelBerat, Gaya.labelAngka("kg", 20, Gaya.TIMBANGAN_ANGKA)),
            labelNilai, labelJumlah
        ), BorderLayout.CENTER);
        panel.setPreferredSize(new Dimension(320, panel.getPreferredSize().height));
        return panel;
    }

    private static JLabel labelTimbangan(String isi) {
        return Gaya.label(isi, Font.PLAIN, 13, Gaya.TIMBANGAN_REDUP);
    }

    // posisi NORTH berarti setinggi isinya, CENTER berarti mengisi sisa ruang
    private static JPanel buatPanel(String judul, Component isi, String posisi) {

        JPanel tempatIsi = Gaya.panelPolos(new BorderLayout());
        tempatIsi.add(isi, posisi);

        JPanel panel = PanelBulat.isi(new BorderLayout(0, 12));
        panel.add(Gaya.judulBagian(judul), BorderLayout.NORTH);
        panel.add(tempatIsi, BorderLayout.CENTER);
        return panel;
    }

    // ==========================================
    // MEMUAT DATA
    // ==========================================

    // Mengisi kedua tanggal berdasarkan pilihan periode
    private void isiTanggal() {

        LocalDate hariIni = LocalDate.now();
        LocalDate awalBulan = hariIni.withDayOfMonth(1);

        LocalDate dari = switch (ambilPilihan(comboPeriode)) {
            case BULAN_INI -> awalBulan;
            case TIGA_BULAN -> awalBulan.minusMonths(2);
            case ENAM_BULAN -> awalBulan.minusMonths(5);
            default -> hariIni.withDayOfYear(1);
        };

        pilihDari.atur(dari.atStartOfDay());
        pilihSampai.atur(hariIni.atStartOfDay());
    }

    @Override
    void muatData() {
        coba(null, () -> {

            LocalDate dari = pilihDari.ambil().toLocalDate();
            LocalDate sampai = pilihSampai.ambil().toLocalDate();

            Map<KategoriSampah, Ringkasan> perKategori =
                bank.ringkasPerKategori(dari, sampai);

            // entrySet() mengubah isi Map menjadi daftar yang dapat diurutkan
            List<Map.Entry<Nasabah, Ringkasan>> perNasabah =
                new ArrayList<>(bank.ringkasPerNasabah(dari, sampai).entrySet());
            perNasabah.sort(Comparator.comparing(
                (Map.Entry<Nasabah, Ringkasan> baris) -> baris.getValue().totalBerat()
            ).reversed());

            Ringkasan total = perKategori.values().stream()
                .reduce(Ringkasan.KOSONG, Ringkasan::tambah);

            labelBerat.setText(FormatData.beratTimbangan(total.totalBerat()));
            labelNilai.setText(FormatData.rupiah(total.totalNilai()));
            labelJumlah.setText(
                total.jumlahSetoran() + " setoran dari " + perNasabah.size() + " nasabah"
            );

            grafikKategori.isi(perKategori);
            tabelKategori.isi(new ArrayList<>(perKategori.entrySet()));
            tabelNasabah.isi(perNasabah);
        });
    }

    // ==========================================
    // EKSPOR
    // ==========================================

    private void eksporCsv() {
        coba(null, () -> {

            LocalDate dari = pilihDari.ambil().toLocalDate();
            LocalDate sampai = pilihSampai.ambil().toLocalDate();
            List<SetoranSampah> data = bank.ambilPeriode(dari, sampai);

            File tujuan = pilihTujuan("setoran-" + dari + "-sampai-" + sampai + ".csv");

            if (tujuan != null) {
                tulisCsv(tujuan, data);
            }
        });
    }

    // FileDialog membuka jendela penyimpanan milik Windows, termasuk
    // pertanyaan jika nama filenya sudah dipakai.
    private File pilihTujuan(String namaFile) {

        FileDialog pemilih =
            new FileDialog(jendela, "Simpan laporan setoran", FileDialog.SAVE);
        pemilih.setFile(namaFile);
        pemilih.setVisible(true);  // Berhenti di sini sampai dialognya ditutup

        // null berarti pengguna menekan tombol Batal
        return pemilih.getFile() == null
            ? null : new File(pemilih.getDirectory(), pemilih.getFile());
    }

    void tulisCsv(File tujuan, List<SetoranSampah> data) {
        try {
            EksporCsv.tulis(tujuan.toPath(), data);
            jendela.beriTahu(
                data.size() + " setoran disimpan ke " + tujuan.getName() + "."
            );
        } catch (IOException e) {
            jendela.tampilkanKesalahan(
                "File tidak dapat ditulis. Pastikan filenya tidak sedang dibuka "
                + "di Excel, lalu coba lagi."
            );
        }
    }
}
