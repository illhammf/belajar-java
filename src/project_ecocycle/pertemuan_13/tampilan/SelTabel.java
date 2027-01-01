package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.TableCellRenderer;

import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.IkonKategori;
import project_ecocycle.pertemuan_13.gaya.Lencana;
import project_ecocycle.pertemuan_13.model.KategoriSampah;

// Menggambar isi sel. JTable memakai satu objek ini berulang kali untuk
// semua baris, sehingga yang diganti hanya teks dan warnanya.
class SelTabel<T> extends JPanel implements TableCellRenderer {

    private final Kolom<T> kolom;
    private final JLabel labelIsi;
    private final JLabel labelKeterangan = Gaya.label("", Font.PLAIN, 12, Gaya.redup);

    SelTabel(Kolom<T> kolom) {

        this.kolom = kolom;
        this.labelIsi = kolom.lencana ? new Lencana() : Gaya.label("");

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        // glue di atas dan bawah membuat teksnya berada di tengah
        add(Box.createVerticalGlue());
        tambah(labelIsi);

        if (kolom.keterangan != null) {
            tambah(labelKeterangan);
        }

        add(Box.createVerticalGlue());
    }

    private void tambah(JLabel label) {

        label.setAlignmentX(LEFT_ALIGNMENT);

        // Label biasa selebar selnya, sedangkan Lencana selebar tulisannya
        if (!(label instanceof Lencana)) {
            label.setHorizontalAlignment(
                kolom.rataKanan ? SwingConstants.RIGHT : SwingConstants.LEFT);
            label.setMaximumSize(new Dimension(Short.MAX_VALUE, 24));
        }

        add(label);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Component getTableCellRendererComponent(
            JTable tabel, Object nilai, boolean terpilih, boolean fokus,
            int baris, int posisiKolom) {

        T objek = (T) nilai;  // Setiap sel menyimpan objek barisnya

        setBackground(terpilih ? Gaya.pilih : Gaya.permukaan);

        if (labelIsi instanceof Lencana lencana) {
            lencana.tampilkan(kolom.isi.apply(objek));
        } else {
            labelIsi.setText(kolom.isi.apply(objek));
        }

        if (kolom.keterangan != null) {
            labelKeterangan.setText(kolom.keterangan.apply(objek));
        }

        if (kolom.kategori != null) {
            KategoriSampah kategori = kolom.kategori.apply(objek);
            JLabel tempat = kolom.keterangan == null ? labelIsi : labelKeterangan;
            tempat.setIcon(new IkonKategori(kategori));
            tempat.setIconTextGap(7);
        }

        invalidate();  // BoxLayout menghitung ulang ukuran untuk isi yang baru
        return this;
    }
}
