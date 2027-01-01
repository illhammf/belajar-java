package project_ecocycle.pertemuan_13.gaya;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicScrollBarUI;

// Scroll bar tipis tanpa tombol panah
public class GulirUI extends BasicScrollBarUI {

    private static final int TEBAL = 10;

    public static ComponentUI createUI(JComponent komponen) {
        return new GulirUI();
    }

    @Override
    protected void installDefaults() {
        super.installDefaults();
        scrollbar.setOpaque(false);
    }

    @Override
    public Dimension getPreferredSize(JComponent komponen) {
        return new Dimension(TEBAL, TEBAL);
    }

    @Override
    protected void paintTrack(Graphics g, JComponent komponen, Rectangle batas) {
        // Jalurnya sengaja tidak digambar
    }

    @Override
    protected void paintThumb(Graphics g, JComponent komponen, Rectangle batas) {
        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(Gaya.campur(
            Gaya.redup, Gaya.latar, isDragging || isThumbRollover() ? 0.25 : 0.5
        ));
        kuas.fillRoundRect(
            batas.x + 2, batas.y + 2, batas.width - 4, batas.height - 4, 6, 6
        );
        kuas.dispose();
    }

    @Override
    protected JButton createDecreaseButton(int arah) {
        return tombolKosong();
    }

    @Override
    protected JButton createIncreaseButton(int arah) {
        return tombolKosong();
    }

    private JButton tombolKosong() {
        JButton tombol = new JButton();
        tombol.setPreferredSize(new Dimension(0, 0));
        tombol.setMinimumSize(new Dimension(0, 0));
        tombol.setMaximumSize(new Dimension(0, 0));
        return tombol;
    }
}
