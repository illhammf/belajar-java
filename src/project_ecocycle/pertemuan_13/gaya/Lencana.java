package project_ecocycle.pertemuan_13.gaya;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.JLabel;

// Label status dengan latar berwarna, misalnya Menunggu atau Selesai
public class Lencana extends JLabel {

    private Color latar = Gaya.latar;

    public Lencana() {
        setFont(Gaya.huruf(Font.PLAIN, 12));
        setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
    }

    public void tampilkan(String status) {

        setText(status);

        switch (status) {
            case "Menunggu", "Dijadwalkan" -> {
                latar = Gaya.waspada;
                setForeground(Gaya.waspadaTeks);
            }
            case "Selesai", "Diterima" -> {
                latar = Gaya.pilih;
                setForeground(Gaya.hijauTeks);
            }
            default -> {
                latar = Gaya.latar;
                setForeground(Gaya.redup);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Gaya.isiBulat(g, this, latar, 4);
        super.paintComponent(g);
    }
}
