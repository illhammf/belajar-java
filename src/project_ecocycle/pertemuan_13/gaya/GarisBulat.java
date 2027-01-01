package project_ecocycle.pertemuan_13.gaya;

import java.awt.BasicStroke;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.KeyboardFocusManager;
import java.awt.geom.RoundRectangle2D;

import javax.swing.SwingUtilities;
import javax.swing.border.AbstractBorder;

// Garis tepi bersudut bulat untuk kolom isian. Warnanya hijau ketika kolom
// tersebut sedang dipakai mengetik.
class GarisBulat extends AbstractBorder {

    static final int RADIUS = 5;

    private final transient Insets jarak;

    GarisBulat(Insets jarak) {
        this.jarak = jarak;
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.set(jarak.top, jarak.left, jarak.bottom, jarak.right);
        return insets;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int lebar, int tinggi) {

        Component fokus = KeyboardFocusManager.getCurrentKeyboardFocusManager()
            .getPermanentFocusOwner();
        boolean dipakai = fokus != null && SwingUtilities.isDescendingFrom(fokus, c);

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(dipakai ? Gaya.hijau : Gaya.garis);
        kuas.setStroke(new BasicStroke(1f));
        kuas.draw(new RoundRectangle2D.Double(
            x + 0.5, y + 0.5, lebar - 1, tinggi - 1, RADIUS * 2, RADIUS * 2
        ));
        kuas.dispose();
    }
}
