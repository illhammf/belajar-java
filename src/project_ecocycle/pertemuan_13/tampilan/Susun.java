package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.Box;
import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.gaya.Gaya;

// Tiga susunan yang sering dipakai. Dengan method ini, setiap halaman tidak
// perlu mengulang pengaturan Layout Manager yang sama.
final class Susun {

    private Susun() {
        // Hanya berisi method static, tidak perlu dibuat objeknya
    }

    // GridBagLayout: dari atas ke bawah, lebarnya mengikuti panel.
    // Komponen yang disembunyikan tidak menyisakan ruang kosong.
    static JPanel tegak(int jarak, Component... daftarKomponen) {

        JPanel panel = Gaya.panelPolos(new GridBagLayout());

        for (Component komponen : daftarKomponen) {
            tambahKeBawah(panel, komponen, jarak);
        }

        return panel;
    }

    // Menambahkan satu komponen di baris berikutnya
    static void tambahKeBawah(JPanel panel, Component komponen, int jarak) {

        GridBagConstraints aturan = new GridBagConstraints();
        aturan.gridx = 0;
        aturan.weightx = 1;
        aturan.fill = GridBagConstraints.HORIZONTAL;
        aturan.insets = new Insets(panel.getComponentCount() == 0 ? 0 : jarak, 0, 0, 0);

        panel.add(komponen, aturan);
    }

    // FlowLayout: berurutan dari kiri, tulisannya sejajar di garis yang sama
    static JPanel mendatar(int jarak, Component... daftarKomponen) {

        FlowLayout susunan = new FlowLayout(FlowLayout.LEFT, 0, 0);
        susunan.setAlignOnBaseline(true);

        // Tinggi minimum dari FlowLayout keliru ketika tulisannya disejajarkan.
        // Karena itu, ukuran minimumnya disamakan dengan ukuran biasanya.
        JPanel panel = new JPanel(susunan) {
            @Override
            public Dimension getMinimumSize() {
                return getPreferredSize();
            }
        };
        panel.setOpaque(false);

        for (Component komponen : daftarKomponen) {
            if (panel.getComponentCount() > 0) {
                panel.add(Box.createHorizontalStrut(jarak));
            }

            panel.add(komponen);
        }

        return panel;
    }

    // BorderLayout: yang kiri mengisi sisa ruang, yang kanan seperlunya
    static JPanel kiriKanan(Component kiri, Component kanan) {
        JPanel panel = Gaya.panelPolos(new BorderLayout(12, 0));
        panel.add(kiri, BorderLayout.CENTER);
        panel.add(kanan, BorderLayout.EAST);
        return panel;
    }
}
