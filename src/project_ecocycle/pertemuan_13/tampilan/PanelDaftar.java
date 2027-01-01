package project_ecocycle.pertemuan_13.tampilan;

import java.awt.GridBagLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import project_ecocycle.pertemuan_13.gaya.Gaya;

// Daftar ringkas dengan garis pemisah. Dipakai jika datanya hanya untuk
// dibaca, sehingga tidak memerlukan JTable.
class PanelDaftar extends JPanel {

    PanelDaftar() {
        super(new GridBagLayout());
        setOpaque(false);
    }

    void isi(List<BarisDaftar> daftarBaris, String pesanKosong) {

        removeAll();

        for (BarisDaftar baris : daftarBaris) {
            int garis = getComponentCount() == 0 ? 0 : 1;  // Baris pertama tanpa garis

            baris.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(garis, 0, 0, 0, Gaya.garis),
                BorderFactory.createEmptyBorder(9, 0, 9, 0)
            ));
            Susun.tambahKeBawah(this, baris, 0);
        }

        if (daftarBaris.isEmpty()) {
            Susun.tambahKeBawah(this, Gaya.labelRedup(pesanKosong), 0);
        }

        // Wajib dipanggil setelah isi panel yang sudah tampil diganti
        revalidate();
        repaint();
    }
}
