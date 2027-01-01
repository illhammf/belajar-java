package project_ecocycle.pertemuan_13.gaya;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.AbstractButton;
import javax.swing.Icon;

// Gambar kotak centang untuk JCheckBox dan lingkaran untuk JRadioButton
class IkonPilihan implements Icon {

    private static final int UKURAN = 18;

    private final boolean bulat;

    IkonPilihan(boolean bulat) {
        this.bulat = bulat;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        AbstractButton tombol = (AbstractButton) c;
        boolean aktif = tombol.isEnabled();
        boolean terpilih = tombol.isSelected();
        int sudut = bulat ? UKURAN : 6;

        Color warna = aktif ? Gaya.hijau : Gaya.campur(Gaya.redup, Gaya.permukaan, 0.4);

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.translate(x, y);
        kuas.setColor(terpilih ? warna : Gaya.permukaan);
        kuas.fillRoundRect(0, 0, UKURAN, UKURAN, sudut, sudut);
        kuas.setColor(terpilih || tombol.isFocusOwner() || tombol.getModel().isRollover()
            ? warna : Gaya.campur(Gaya.garis, Gaya.redup, 0.5));
        kuas.drawRoundRect(0, 0, UKURAN - 1, UKURAN - 1, sudut, sudut);

        if (terpilih && bulat) {
            kuas.setColor(Color.WHITE);
            kuas.fillOval(6, 6, 6, 6);
        } else if (terpilih) {
            kuas.setColor(Color.WHITE);
            kuas.setStroke(new BasicStroke(
                2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND
            ));
            kuas.drawPolyline(new int[] {4, 8, 14}, new int[] {9, 13, 5}, 3);
        }

        // Pilihan yang sedang fokus diberi garis luar agar mudah terlihat
        if (tombol.isFocusOwner()) {
            kuas.setColor(Gaya.campur(Gaya.hijau, Gaya.permukaan, 0.5));
            kuas.setStroke(new BasicStroke(1f));
            kuas.drawRoundRect(-2, -2, UKURAN + 3, UKURAN + 3, sudut + 4, sudut + 4);
        }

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
