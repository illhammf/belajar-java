package project_ecocycle.pertemuan_13.gaya;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.Icon;

import project_ecocycle.pertemuan_13.model.KategoriSampah;

// Kotak kecil berwarna di samping nama kategori. Nama kategorinya tetap
// ditulis, sehingga pengguna tidak bergantung pada warna saja.
public record IkonKategori(KategoriSampah kategori) implements Icon {

    private static final int UKURAN = 11;

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(Gaya.warnaKategori(kategori));
        kuas.fillRoundRect(x, y, UKURAN, UKURAN, 5, 5);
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
