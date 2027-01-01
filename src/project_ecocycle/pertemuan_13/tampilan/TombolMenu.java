package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.BorderFactory;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;

import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.IkonMenu;

// Tombol pada menu samping. JToggleButton memiliki keadaan terpilih, sehingga
// menu dari halaman yang sedang dibuka dapat diberi tanda.
class TombolMenu extends JToggleButton {

    TombolMenu(String nama, IkonMenu ikon) {
        super(nama, ikon);
        setHorizontalAlignment(SwingConstants.LEFT);
        setIconTextGap(12);
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        setContentAreaFilled(false);
        setFocusPainted(false);
        setForeground(Gaya.MENU_TEKS);
        Gaya.kursorTangan(this);

        // Dipanggil setiap kali menu dipilih atau dilepas
        addItemListener(event -> {
            setFont(Gaya.huruf(isSelected() ? Font.BOLD : Font.PLAIN, 13));
            setForeground(isSelected() ? Color.WHITE : Gaya.MENU_TEKS);
        });
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D kuas = Gaya.haluskan(g);

        // Angka keempat adalah kepekatan warna: 0 tembus pandang, 255 penuh
        if (isSelected()) {
            kuas.setColor(new Color(255, 255, 255, 43));
            kuas.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        } else if (getModel().isRollover()) {
            kuas.setColor(new Color(255, 255, 255, 20));
            kuas.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        }

        // Garis tepi menunjukkan menu yang aktif ketika memakai tombol Tab
        if (isFocusOwner()) {
            kuas.setColor(new Color(0xB7, 0xF2, 0xBC, 150));
            kuas.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
        }

        kuas.dispose();
        super.paintComponent(g);  // Menggambar ikon dan tulisannya
    }
}
