package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JTextArea;
import javax.swing.text.View;

// Teks yang otomatis turun ke baris berikutnya. JLabel tidak dapat
// melakukannya, sehingga dipakai JTextArea yang dikunci.
class TeksPanjang extends JTextArea {

    private final int lebarAwal;

    TeksPanjang(String isi, int lebarAwal, Color warna) {
        super(isi);
        this.lebarAwal = lebarAwal;
        setLineWrap(true);
        setWrapStyleWord(true);
        setEditable(false);
        setFocusable(false);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder());
        setForeground(warna);
    }

    // Tinggi dihitung dari banyaknya baris pada lebar yang sebenarnya
    @Override
    public Dimension getPreferredSize() {
        View isi = getUI().getRootView(this);
        isi.setSize(getWidth() > 0 ? getWidth() : lebarAwal, Integer.MAX_VALUE);
        return new Dimension(
            lebarAwal, (int) Math.ceil(isi.getPreferredSpan(View.Y_AXIS))
        );
    }

    @Override
    public Dimension getMinimumSize() {
        return getPreferredSize();
    }

    // Jika lebarnya berubah, jumlah barisnya bisa berubah. Karena itu
    // susunannya dihitung ulang.
    @Override
    public void setBounds(int x, int y, int lebar, int tinggi) {
        boolean berubah = lebar != getWidth();
        super.setBounds(x, y, lebar, tinggi);

        if (berubah) {
            revalidate();
        }
    }
}
