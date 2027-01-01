package project_ecocycle.pertemuan_13.gaya;

import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.Icon;

// Nomor urut di dalam lingkaran, dipakai pada halaman Antrean
public record IkonNomor(int nomor) implements Icon {

    private static final int UKURAN = 26;

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        String teks = String.valueOf(nomor);

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(Gaya.pilih);
        kuas.fillOval(x, y, UKURAN, UKURAN);
        kuas.setColor(Gaya.teks);
        kuas.setFont(Gaya.huruf(Font.BOLD, teks.length() > 2 ? 11 : 13));
        kuas.drawString(
            teks,
            x + (UKURAN - kuas.getFontMetrics().stringWidth(teks)) / 2f,
            y + 18f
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
