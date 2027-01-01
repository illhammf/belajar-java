package project_ecocycle.pertemuan_13.gaya;

import java.awt.Graphics;
import java.awt.Insets;

import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicTextFieldUI;

// Cara menggambar semua JTextField: sudutnya bulat dan memiliki teks petunjuk
public class KolomUI extends BasicTextFieldUI {

    public static ComponentUI createUI(JComponent komponen) {
        return new KolomUI();
    }

    @Override
    protected void installDefaults() {
        super.installDefaults();
        getComponent().setOpaque(false);
        getComponent().setBorder(new GarisBulat(new Insets(8, 11, 8, 11)));
    }

    @Override
    protected void paintSafely(Graphics g) {
        Gaya.isiBulat(g, getComponent(), Gaya.permukaan, GarisBulat.RADIUS);
        Gaya.gambarPetunjuk(g, getComponent());
        super.paintSafely(g);
    }
}
