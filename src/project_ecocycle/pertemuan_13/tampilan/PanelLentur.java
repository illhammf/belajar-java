package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.JPanel;

// Panel yang lebarnya ditentukan sepenuhnya oleh Layout Manager.
// Tanpa panel ini, nama nasabah yang panjang dapat melebarkan kolomnya.
class PanelLentur extends JPanel {

    PanelLentur(Component isi) {
        super(new BorderLayout());
        setOpaque(false);
        add(isi, BorderLayout.CENTER);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(0, super.getPreferredSize().height);
    }

    @Override
    public Dimension getMinimumSize() {
        return getPreferredSize();
    }
}
