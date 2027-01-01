package project_ecocycle.pertemuan_13.gaya;

import java.awt.Graphics;

import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicTextAreaUI;

// Menambahkan teks petunjuk pada JTextArea
public class AreaUI extends BasicTextAreaUI {

    public static ComponentUI createUI(JComponent komponen) {
        return new AreaUI();
    }

    @Override
    protected void paintSafely(Graphics g) {
        super.paintSafely(g);
        Gaya.gambarPetunjuk(g, getComponent());
    }
}
