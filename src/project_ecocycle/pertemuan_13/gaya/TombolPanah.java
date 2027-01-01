package project_ecocycle.pertemuan_13.gaya;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.BorderFactory;
import javax.swing.JButton;

// Tombol kecil bergambar segitiga untuk JComboBox dan JSpinner
class TombolPanah extends JButton {

    private final boolean keBawah;
    private final int tinggi;

    TombolPanah(boolean keBawah, int tinggi) {
        this.keBawah = keBawah;
        this.tinggi = tinggi;
        setFocusable(false);
        setBorder(BorderFactory.createEmptyBorder());
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(22, tinggi);
    }

    // super.paint() sengaja tidak dipanggil, karena yang dibutuhkan hanya panah
    @Override
    public void paint(Graphics g) {

        int x = getWidth() / 2;
        int y = getHeight() / 2 + (keBawah ? 2 : -2);
        int arah = keBawah ? -4 : 4;

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(isEnabled() && getModel().isRollover() ? Gaya.teks : Gaya.redup);
        kuas.fillPolygon(
            new int[] {x - 4, x + 4, x}, new int[] {y + arah, y + arah, y}, 3
        );
        kuas.dispose();
    }
}
