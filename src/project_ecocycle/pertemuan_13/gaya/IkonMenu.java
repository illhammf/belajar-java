package project_ecocycle.pertemuan_13.gaya;

import java.awt.BasicStroke;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;

import javax.swing.Icon;

// Gambar untuk setiap menu, dibuat langsung dengan Graphics2D sehingga tidak
// membutuhkan file gambar. Setiap konstanta menggambar dirinya sendiri
// melalui method gambar() yang di-override (polymorphism pada enum).
public enum IkonMenu implements Icon {

    BERANDA {
        @Override
        void gambar(Graphics2D kuas) {
            kuas.fillRect(2, 2, 7, 9);
            kuas.fillRect(11, 2, 7, 5);
            kuas.fillRect(2, 13, 7, 5);
            kuas.fillRect(11, 9, 7, 9);
        }
    },

    SETORAN {
        @Override
        void gambar(Graphics2D kuas) {
            kuas.drawRoundRect(3, 3, 14, 14, 4, 4);
            kuas.drawLine(10, 7, 10, 13);
            kuas.drawLine(7, 10, 13, 10);
        }
    },

    ANTREAN {
        @Override
        void gambar(Graphics2D kuas) {
            kuas.drawArc(3, 3, 14, 14, 100, 130);
            kuas.drawArc(3, 3, 14, 14, 280, 130);
            kuas.fillPolygon(new int[] {9, 9, 14}, new int[] {0, 7, 3}, 3);
            kuas.fillPolygon(new int[] {11, 11, 6}, new int[] {13, 20, 17}, 3);
        }
    },

    PENJEMPUTAN {
        @Override
        void gambar(Graphics2D kuas) {
            kuas.fillRect(1, 4, 11, 10);

            Path2D kabin = new Path2D.Double();
            kabin.moveTo(13, 7);
            kabin.lineTo(16.5, 7);
            kabin.lineTo(19, 10.5);
            kabin.lineTo(19, 14);
            kabin.lineTo(13, 14);
            kabin.closePath();
            kuas.fill(kabin);

            kuas.fillOval(3, 12, 5, 5);
            kuas.fillOval(13, 12, 5, 5);
        }
    },

    NASABAH {
        @Override
        void gambar(Graphics2D kuas) {
            kuas.fillOval(4, 3, 7, 7);
            kuas.fillArc(0, 11, 15, 14, 0, 180);
            kuas.drawArc(11, 4, 5, 5, 250, 220);
            kuas.drawArc(10, 12, 9, 11, 0, 85);
        }
    },

    SALDO {
        @Override
        void gambar(Graphics2D kuas) {
            kuas.drawRoundRect(2, 4, 15, 13, 4, 4);
            kuas.drawLine(2, 7, 17, 7);
            kuas.fillRoundRect(12, 9, 7, 5, 3, 3);
        }
    },

    HARGA {
        @Override
        void gambar(Graphics2D kuas) {
            Path2D label = new Path2D.Double();
            label.moveTo(3, 3);
            label.lineTo(10, 3);
            label.lineTo(18, 11);
            label.lineTo(11, 18);
            label.lineTo(3, 10);
            label.closePath();
            kuas.draw(label);
            kuas.fillOval(5, 5, 3, 3);
        }
    },

    LAPORAN {
        @Override
        void gambar(Graphics2D kuas) {
            kuas.fillRect(3, 10, 4, 8);
            kuas.fillRect(8, 3, 4, 15);
            kuas.fillRect(13, 7, 4, 11);
        }
    };

    private static final int UKURAN = 20;

    abstract void gambar(Graphics2D kuas);

    // Warnanya mengikuti warna teks komponen yang memakai ikon ini
    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D kuas = Gaya.haluskan(g);
        kuas.translate(x, y);
        kuas.setColor(c.getForeground());
        kuas.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        gambar(kuas);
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
