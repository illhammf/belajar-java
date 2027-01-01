package project_ecocycle.pertemuan_13.gaya;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicSpinnerUI;

// Cara menggambar semua JSpinner
public class PutarUI extends BasicSpinnerUI {

    public static ComponentUI createUI(JComponent komponen) {
        return new PutarUI();
    }

    @Override
    protected void installDefaults() {
        super.installDefaults();
        spinner.setOpaque(false);
        spinner.setBorder(new GarisBulat(new Insets(8, 11, 8, 3)));
    }

    @Override
    public void paint(Graphics g, JComponent komponen) {
        Gaya.isiBulat(g, komponen, Gaya.permukaan, GarisBulat.RADIUS);
        super.paint(g, komponen);
    }

    @Override
    protected Component createNextButton() {
        JButton tombol = new TombolPanah(false, 12);
        tombol.setName("Spinner.nextButton");
        installNextButtonListeners(tombol);
        return tombol;
    }

    @Override
    protected Component createPreviousButton() {
        JButton tombol = new TombolPanah(true, 12);
        tombol.setName("Spinner.previousButton");
        installPreviousButtonListeners(tombol);
        return tombol;
    }
}
