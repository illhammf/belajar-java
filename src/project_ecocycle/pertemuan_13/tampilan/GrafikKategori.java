package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.util.Map;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.IkonKategori;
import project_ecocycle.pertemuan_13.model.KategoriSampah;
import project_ecocycle.pertemuan_13.model.Ringkasan;

// Perbandingan berat setiap kategori sebagai batang mendatar.
// Dipakai pada halaman Beranda dan Laporan.
class GrafikKategori extends JPanel {

    GrafikKategori(int jarak) {
        super(new GridLayout(0, 1, 0, jarak));  // 0 baris berarti sebanyak isinya
        setOpaque(false);
    }

    void isi(Map<KategoriSampah, Ringkasan> data) {

        // Batang terpanjang mewakili kategori yang paling berat
        double terberat = data.values().stream()
            .mapToDouble(Ringkasan::totalBerat).max().orElse(0);

        removeAll();

        for (Map.Entry<KategoriSampah, Ringkasan> item : data.entrySet()) {
            double berat = item.getValue().totalBerat();

            add(buatBaris(
                item.getKey(), item.getValue(), terberat == 0 ? 0 : berat / terberat
            ));
        }

        revalidate();
        repaint();
    }

    private JPanel buatBaris(KategoriSampah kategori, Ringkasan data, double proporsi) {

        JLabel nama = Gaya.label(kategori.toString());
        nama.setIcon(new IkonKategori(kategori));
        nama.setIconTextGap(8);

        JLabel berat = Gaya.label(
            FormatData.berat(data.totalBerat()), Font.BOLD, 13, Gaya.teks);

        JPanel baris = Susun.tegak(
            6, Susun.kiriKanan(nama, berat),
            new Batang(proporsi, Gaya.warnaKategori(kategori))
        );
        baris.setToolTipText(
            kategori + ": " + data.jumlahSetoran() + " setoran, "
            + FormatData.berat(data.totalBerat()) + ", "
            + FormatData.rupiah(data.totalNilai())
        );
        return baris;
    }

    private static class Batang extends JComponent {

        private final double proporsi;
        private final Color warna;

        Batang(double proporsi, Color warna) {
            this.proporsi = proporsi;
            this.warna = warna;
            setPreferredSize(new Dimension(80, 14));
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D kuas = Gaya.haluskan(g);
            kuas.setColor(Gaya.latar);
            kuas.fillRect(0, 0, getWidth(), getHeight());

            // Digambar mulai dari x = -8 agar hanya ujung kanannya yang bulat
            int panjang = (int) Math.round(getWidth() * proporsi);

            if (panjang > 0) {
                kuas.setColor(warna);
                kuas.fillRoundRect(-8, 0, panjang + 8, getHeight(), 8, 8);
            }

            kuas.dispose();
        }
    }
}
