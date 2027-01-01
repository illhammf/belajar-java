package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.gaya.Gaya;

// Satu baris pada PanelDaftar: ikon, judul dengan rincian, lalu nilai
class BarisDaftar extends JPanel {

    // rincian dan nilai boleh null jika barisnya hanya berisi satu teks
    BarisDaftar(Icon ikon, String judul, String rincian, String nilai) {

        super(new BorderLayout(12, 0));
        setOpaque(false);

        if (ikon != null) {
            add(new JLabel(ikon), BorderLayout.WEST);
        }

        if (rincian == null) {
            add(Gaya.label(judul), BorderLayout.CENTER);
        } else {
            add(Susun.tegak(
                2, Gaya.label(judul, Font.BOLD, 13, Gaya.teks), Gaya.labelRedup(rincian)
            ), BorderLayout.CENTER);
        }

        if (nilai != null) {
            add(Gaya.label(nilai), BorderLayout.EAST);
        }
    }
}
