package project_ecocycle.pertemuan_13.gaya;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.Icon;

// Segitiga kecil di judul kolom tabel yang sedang diurutkan
record IkonUrut(boolean naik) implements Icon {

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        int alas = naik ? y + 6 : y + 1;
        int puncak = naik ? y + 1 : y + 6;

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(Gaya.hijauTeks);
        kuas.fillPolygon(
            new int[] {x, x + 8, x + 4}, new int[] {alas, alas, puncak}, 3
        );
        kuas.dispose();
    }

    @Override
    public int getIconWidth() {
        return 8;
    }

    @Override
    public int getIconHeight() {
        return 7;
    }
}
