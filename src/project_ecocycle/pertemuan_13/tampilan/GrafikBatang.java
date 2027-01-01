package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;

// Grafik nilai setoran per bulan yang digambar sendiri dengan Graphics2D.
// Swing tidak menyediakan komponen grafik, tetapi paintComponent() dapat
// di-override untuk menggambar bentuk apa pun.
class GrafikBatang extends JPanel {

    private static final int LEBAR_BATANG = 24;
    private static final int RUANG_KIRI = 50;
    private static final int RUANG_ATAS = 22;
    private static final int RUANG_BAWAH = 24;

    private transient List<Map.Entry<YearMonth, Long>> data = List.of();
    private int disorot = -1;  // Bulan yang ditunjuk kursor, -1 berarti tidak ada

    GrafikBatang() {

        setOpaque(false);
        setFont(Gaya.huruf(Font.PLAIN, 12));
        setPreferredSize(new Dimension(300, 230));

        // MouseAdapter juga memuat method milik MouseMotionListener
        MouseAdapter pengamat = new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent event) {
                sorot(cariBulan(event.getX()));
            }

            @Override
            public void mouseExited(MouseEvent event) {
                sorot(-1);
            }
        };
        addMouseListener(pengamat);
        addMouseMotionListener(pengamat);
    }

    void isi(Map<YearMonth, Long> nilaiPerBulan) {
        data = new ArrayList<>(nilaiPerBulan.entrySet());
        disorot = -1;
        repaint();
    }

    private void sorot(int posisi) {
        if (posisi != disorot) {
            disorot = posisi;
            repaint();  // Meminta Swing memanggil paintComponent() lagi
        }
    }

    // Seluruh kolom bulan dapat ditunjuk, bukan hanya batangnya
    private int cariBulan(int x) {

        if (data.isEmpty() || x < RUANG_KIRI || x >= getWidth()) {
            return -1;
        }

        return (int) ((x - RUANG_KIRI) / lebarKolom());
    }

    private double lebarKolom() {
        return (getWidth() - RUANG_KIRI) / (double) data.size();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setFont(getFont());

        long tertinggi = data.stream().mapToLong(Map.Entry::getValue).max().orElse(0);
        long jarakGaris = hitungJarakGaris(tertinggi);

        // Batas atas dibulatkan ke garis berikutnya agar batang tidak terpotong
        long batas = Math.max(1, (tertinggi + jarakGaris - 1) / jarakGaris) * jarakGaris;

        gambarGaris(kuas, jarakGaris, batas);

        for (int i = 0; i < data.size(); i++) {
            gambarBulan(kuas, i, batas);
        }

        if (tertinggi == 0) {
            kuas.setColor(Gaya.redup);
            tulisDiTengah(
                kuas, "Grafik terisi setelah ada setoran.",
                (getWidth() + RUANG_KIRI) / 2, getHeight() / 2
            );
        }

        kuas.dispose();
    }

    private void gambarGaris(Graphics2D kuas, long jarakGaris, long batas) {

        FontMetrics ukuran = kuas.getFontMetrics();

        for (long nilai = 0; nilai <= batas; nilai += jarakGaris) {
            int y = ubahKeY(nilai, batas);
            String label = singkat(nilai);

            kuas.setColor(Gaya.garis);
            kuas.drawLine(RUANG_KIRI, y, getWidth(), y);

            kuas.setColor(Gaya.redup);
            kuas.drawString(
                label, RUANG_KIRI - 10 - ukuran.stringWidth(label), y + 4
            );
        }
    }

    private void gambarBulan(Graphics2D kuas, int posisi, long batas) {

        long nilai = data.get(posisi).getValue();
        int tengah = (int) (RUANG_KIRI + lebarKolom() * (posisi + 0.5));
        int alas = ubahKeY(0, batas);
        int puncak = ubahKeY(nilai, batas);
        boolean bulanIni = posisi == data.size() - 1;

        if (nilai > 0) {
            kuas.setColor(posisi == disorot ? Gaya.hijauTeks : Gaya.hijau);

            // Sudut bawah disembunyikan dengan membatasi area gambar
            Graphics2D kuasBatang = (Graphics2D) kuas.create();
            kuasBatang.clipRect(0, 0, getWidth(), alas);
            kuasBatang.fillRoundRect(
                tengah - LEBAR_BATANG / 2, puncak,
                LEBAR_BATANG, alas - puncak + 8, 8, 8
            );
            kuasBatang.dispose();
        }

        // Nilai ditulis pada bulan yang ditunjuk. Jika tidak ada, bulan ini.
        if (nilai > 0 && (posisi == disorot || disorot < 0 && bulanIni)) {
            kuas.setColor(Gaya.teks);
            kuas.setFont(Gaya.huruf(Font.BOLD, 12));
            tulisDiTengah(kuas, FormatData.rupiah(nilai), tengah, puncak - 7);
            kuas.setFont(getFont());
        }

        kuas.setColor(Gaya.redup);
        tulisDiTengah(
            kuas, FormatData.bulan(data.get(posisi).getKey()), tengah, getHeight() - 5
        );
    }

    private void tulisDiTengah(Graphics2D kuas, String teks, int tengah, int y) {

        int lebar = kuas.getFontMetrics().stringWidth(teks);

        // Teks digeser jika melewati tepi kanan grafik
        int x = Math.min(tengah - lebar / 2, getWidth() - lebar);
        kuas.drawString(teks, x, y);
    }

    // Titik y = 0 berada di atas, sehingga nilai besar justru memiliki y kecil
    private int ubahKeY(long nilai, long batas) {
        int tinggi = getHeight() - RUANG_ATAS - RUANG_BAWAH;
        return RUANG_ATAS + (int) Math.round(tinggi * (1 - nilai / (double) batas));
    }

    // Jarak yang mudah dibaca: 1, 2, atau 5 dikali 10, 100, 1.000, dan
    // seterusnya, dengan paling banyak lima garis.
    private static long hitungJarakGaris(long tertinggi) {

        long kelipatan = 1_000;

        while (true) {
            for (long angka : new long[] {1, 2, 5}) {
                if (angka * kelipatan * 5 >= tertinggi) {
                    return angka * kelipatan;
                }
            }

            kelipatan *= 10;
        }
    }

    // 50000 ditulis 50 rb agar tidak memakan tempat. Garis grafik selalu
    // kelipatan bulat, sehingga pembagiannya tidak menyisakan desimal.
    private static String singkat(long nilai) {

        if (nilai >= 1_000_000_000) {
            return nilai / 1_000_000_000 + " M";
        } else if (nilai >= 1_000_000) {
            return nilai / 1_000_000 + " jt";
        }

        return nilai >= 1_000 ? nilai / 1_000 + " rb" : String.valueOf(nilai);
    }
}
