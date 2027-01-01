package project_ecocycle.pertemuan_13.gaya;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.geom.RoundRectangle2D;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

// Panel bersudut bulat. Panel putih memuat isi biasa, sedangkan panel gelap
// meniru layar timbangan digital yang menjadi ciri khas EcoCycle.
public class PanelBulat extends JPanel {

    private final Color warna;
    private final int radius;

    protected PanelBulat(LayoutManager susunan, Color warna, int radius,
                         int tepi, int samping) {
        super(susunan);
        this.warna = warna;
        this.radius = radius;
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(tepi, samping, tepi, samping));
    }

    public static PanelBulat isi(LayoutManager susunan) {
        return new PanelBulat(susunan, Gaya.permukaan, 6, 18, 18);
    }

    public static PanelBulat timbangan(LayoutManager susunan) {
        return new PanelBulat(susunan, Gaya.TIMBANGAN, 10, 18, 22);
    }

    public static PanelBulat peringatan(LayoutManager susunan) {
        return new PanelBulat(susunan, Gaya.waspada, 6, 10, 18);
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D kuas = Gaya.haluskan(g);
        RoundRectangle2D bentuk = new RoundRectangle2D.Double(
            0.5, 0.5, getWidth() - 1, getHeight() - 1, radius * 2, radius * 2
        );
        kuas.setColor(warna);
        kuas.fill(bentuk);

        // Di mode gelap, garis memisahkan panel timbangan dari latar yang gelap
        if (warna == Gaya.permukaan || warna == Gaya.TIMBANGAN && Gaya.isGelap()) {
            kuas.setColor(Gaya.garis);
            kuas.draw(bentuk);
        }

        kuas.dispose();
    }
}
