package project_ecocycle.pertemuan_13.gaya;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.RoundRectangle2D;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicButtonUI;

// Cara menggambar semua JButton. Di Swing, setiap komponen menyerahkan
// urusan gambar kepada objek UI, sehingga tampilannya dapat diganti tanpa
// mengubah kode yang memakai tombol tersebut.
public class TombolUI extends BasicButtonUI {

    private static final int BULAT = 10;

    // Dipanggil Swing setiap kali JButton dibuat
    public static ComponentUI createUI(JComponent komponen) {
        return new TombolUI();
    }

    @Override
    protected void installDefaults(AbstractButton tombol) {
        super.installDefaults(tombol);
        tombol.setOpaque(false);
        tombol.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        tombol.setRolloverEnabled(true);
        Gaya.kursorTangan(tombol);
    }

    @Override
    public void paint(Graphics g, JComponent komponen) {

        AbstractButton tombol = (AbstractButton) komponen;
        ButtonModel keadaan = tombol.getModel();

        Color warna = warnaLatar(tombol);

        if (!keadaan.isEnabled()) {
            warna = Gaya.permukaan;
        } else if (keadaan.isArmed()) {
            warna = Gaya.campur(warna, Gaya.teks, 0.22);
        } else if (keadaan.isRollover()) {
            warna = Gaya.campur(warna, Gaya.teks, 0.1);
        }

        Graphics2D kuas = Gaya.haluskan(g);
        RoundRectangle2D bentuk = new RoundRectangle2D.Double(
            0.5, 0.5, tombol.getWidth() - 1, tombol.getHeight() - 1, BULAT, BULAT
        );
        kuas.setColor(warna);
        kuas.fill(bentuk);

        if (!keadaan.isEnabled() || jenis(tombol).isEmpty() || jenis(tombol).equals("bahaya")) {
            kuas.setColor(Gaya.garis);
            kuas.draw(bentuk);
        }

        // Tombol yang dipilih dengan keyboard diberi garis tambahan
        if (tombol.isFocusOwner()) {
            kuas.setColor(Gaya.campur(warnaTeks(tombol), warna, 0.35));
            kuas.draw(new RoundRectangle2D.Double(
                2.5, 2.5, tombol.getWidth() - 5, tombol.getHeight() - 5, 7, 7
            ));
        }

        kuas.dispose();
        super.paint(g, komponen);
    }

    @Override
    protected void paintText(Graphics g, AbstractButton tombol, Rectangle kotak, String isi) {

        Graphics2D kuas = Gaya.haluskan(g);
        kuas.setColor(warnaTeks(tombol));
        kuas.setFont(tombol.getFont());
        kuas.drawString(isi, kotak.x, kotak.y + kuas.getFontMetrics().getAscent());
        kuas.dispose();
    }

    // Huruf tombol utama lebih tebal. Diatur di sini karena jenis tombol baru
    // ditempelkan setelah tombolnya dibuat.
    @Override
    public Dimension getPreferredSize(JComponent komponen) {

        boolean tebal = jenis(komponen).equals("utama") || jenis(komponen).equals("terang");

        if (tebal && !komponen.getFont().isBold()) {
            komponen.setFont(komponen.getFont().deriveFont(Font.BOLD));
        }

        return super.getPreferredSize(komponen);
    }

    private static String jenis(JComponent tombol) {
        return tombol.getClientProperty(Gaya.JENIS_TOMBOL) instanceof String jenis
            ? jenis : "";
    }

    private static Color warnaLatar(JComponent tombol) {
        return switch (jenis(tombol)) {
            case "utama" -> Gaya.hijau;
            case "terang" -> Gaya.TIMBANGAN_ANGKA;
            default -> Gaya.permukaan;
        };
    }

    private static Color warnaTeks(AbstractButton tombol) {

        if (!tombol.isEnabled()) {
            return Gaya.campur(Gaya.redup, Gaya.permukaan, 0.45);
        }

        return switch (jenis(tombol)) {
            case "utama" -> Color.WHITE;
            case "terang" -> Gaya.TIMBANGAN;
            case "bahaya" -> Gaya.bahaya;
            default -> Gaya.teks;
        };
    }
}
