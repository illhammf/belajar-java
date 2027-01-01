package project_ecocycle.pertemuan_13.gaya;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Rectangle;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicComboBoxRenderer;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;

// Cara menggambar semua JComboBox
public class PilihanUI extends BasicComboBoxUI {

    public static ComponentUI createUI(JComponent komponen) {
        return new PilihanUI();
    }

    @Override
    protected void installDefaults() {
        super.installDefaults();
        comboBox.setOpaque(false);
        comboBox.setBorder(new GarisBulat(new Insets(6, 6, 6, 4)));
        comboBox.setMaximumRowCount(9);
    }

    @Override
    protected JButton createArrowButton() {
        return new TombolPanah(true, 24);
    }

    @Override
    public void paint(Graphics g, JComponent komponen) {
        Gaya.isiBulat(g, komponen, Gaya.permukaan, GarisBulat.RADIUS);
        super.paint(g, komponen);
    }

    // Latarnya sudah digambar oleh paint(), sehingga bagian ini dikosongkan
    @Override
    public void paintCurrentValueBackground(Graphics g, Rectangle batas, boolean fokus) {
    }

    // false membuat nilai yang terpilih tidak diberi latar hijau saat fokus
    @Override
    public void paintCurrentValue(Graphics g, Rectangle batas, boolean fokus) {
        super.paintCurrentValue(g, batas, false);
    }

    @Override
    protected ComboPopup createPopup() {
        BasicComboPopup daftar = (BasicComboPopup) super.createPopup();
        daftar.setBorder(BorderFactory.createLineBorder(Gaya.garis));
        return daftar;
    }

    @Override
    protected ListCellRenderer<Object> createRenderer() {
        return new SelPilihan();
    }

    // Menggambar setiap pilihan. Jika belum ada yang dipilih, teks petunjuk
    // seperti "Pilih nasabah" ditampilkan.
    private class SelPilihan extends BasicComboBoxRenderer.UIResource {

        SelPilihan() {
            Gaya.tanpaHtml(this);
        }

        @Override
        public Component getListCellRendererComponent(
                JList<?> daftar, Object nilai, int posisi,
                boolean terpilih, boolean fokus) {

            super.getListCellRendererComponent(daftar, nilai, posisi, terpilih, fokus);

            boolean diDaftar = posisi >= 0;
            setBorder(BorderFactory.createEmptyBorder(
                diDaftar ? 6 : 2, diDaftar ? 11 : 5, diDaftar ? 6 : 2, 5
            ));

            if (nilai == null
                    && comboBox.getClientProperty(Gaya.PETUNJUK) instanceof String teks) {
                setText(teks);
            }

            return this;
        }
    }
}
