package project_ecocycle.pertemuan_13.gaya;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.Icon;

// Lingkaran berisi satu huruf, dipakai sebagai ikon JOptionPane
record IkonDialog(String huruf, Color warna) implements Icon {

    private static final int UKURAN = 36;

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(Gaya.campur(Gaya.latar, warna, 0.18));
        kuas.fillOval(x, y, UKURAN, UKURAN);

        kuas.setColor(warna);
        kuas.setFont(Gaya.huruf(Font.BOLD, 20));
        kuas.drawString(
            huruf,
            x + (UKURAN - kuas.getFontMetrics().stringWidth(huruf)) / 2f,
            y + 25f
        );
        kuas.dispose();
    }

    @Override
    public int getIconWidth() {
        return UKURAN;
    }

    @Override
    public int getIconHeight() {
        return UKURAN;
    }
}
