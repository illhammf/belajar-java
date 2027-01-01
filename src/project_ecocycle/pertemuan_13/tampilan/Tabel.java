package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.KeyboardFocusManager;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToolTip;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SortOrder;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableRowSorter;

import project_ecocycle.pertemuan_13.gaya.Gaya;

// JTable yang dipakai semua halaman. Setiap baris mewakili satu objek T,
// sehingga baris yang dipilih langsung menghasilkan objeknya.
// Pengurutan dan penyaringan dikerjakan oleh TableRowSorter.
class Tabel<T> extends JTable {

    private final transient List<Kolom<T>> daftarKolom;
    private final transient ModelTabel<T> model;
    private final transient PengurutTabel<T> pengurut;
    private final String pesanKosong;

    Tabel(String pesanKosong, List<Kolom<T>> daftarKolom) {
        this(pesanKosong, daftarKolom, new ModelTabel<>(daftarKolom));
    }

    private Tabel(String pesanKosong, List<Kolom<T>> daftarKolom, ModelTabel<T> model) {

        super(model);
        this.pesanKosong = pesanKosong;
        this.daftarKolom = daftarKolom;
        this.model = model;
        this.pengurut = new PengurutTabel<>(model);

        setRowSorter(pengurut);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setAutoResizeMode(AUTO_RESIZE_ALL_COLUMNS);
        setFillsViewportHeight(true);
        setShowVerticalLines(false);
        setIntercellSpacing(new Dimension(0, 1));

        siapkanKolom();
        siapkanJudul();
        siapkanKeyboard();
    }

    private void siapkanKolom() {

        boolean duaBaris = false;

        for (int i = 0; i < daftarKolom.size(); i++) {
            Kolom<T> pengaturan = daftarKolom.get(i);
            TableColumn kolom = getColumnModel().getColumn(i);

            kolom.setCellRenderer(new SelTabel<>(pengaturan));
            kolom.setPreferredWidth(pengaturan.lebar);
            kolom.setMinWidth(pengaturan.lebarTetap ? pengaturan.lebar : 80);

            if (pengaturan.lebarTetap) {
                kolom.setMaxWidth(pengaturan.lebar);
            }

            pengurut.setComparator(i, pengaturan.urutan);
            duaBaris = duaBaris || pengaturan.keterangan != null;
        }

        setRowHeight(duaBaris ? 50 : 38);
    }

    private void siapkanJudul() {
        getTableHeader().setReorderingAllowed(false);
        getTableHeader().setDefaultRenderer(new JudulKolom());
        getTableHeader().setPreferredSize(new Dimension(0, 34));
    }

    private void siapkanKeyboard() {

        // Tombol Tab keluar dari tabel, bukan berpindah antarsel
        setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, null);
        setFocusTraversalKeys(KeyboardFocusManager.BACKWARD_TRAVERSAL_KEYS, null);

        // F2 bawaan JTable dilepas karena dipakai untuk membuka halaman Setoran
        getInputMap(WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
            .put(KeyStroke.getKeyStroke("F2"), "none");
    }

    // JScrollPane menampilkan judul kolom sekaligus membuat tabel dapat digulir
    JScrollPane denganGulir() {

        JPanel sudut = new JPanel();
        sudut.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Gaya.garis));

        JScrollPane gulir = new JScrollPane(this);
        gulir.setBorder(BorderFactory.createLineBorder(Gaya.garis));
        gulir.setCorner(JScrollPane.UPPER_RIGHT_CORNER, sudut);
        gulir.setPreferredSize(new Dimension(300, 120));
        return gulir;
    }

    // ==========================================
    // DATA
    // ==========================================

    // Baris yang sedang dipilih tetap terpilih jika objeknya masih ada
    void isi(List<T> data) {
        T terpilih = ambilTerpilih();
        model.data = new ArrayList<>(data);
        model.fireTableDataChanged();
        pilih(terpilih);
    }

    // Predicate adalah fungsi yang menjawab apakah sebuah baris ditampilkan
    void saring(Predicate<T> syarat) {
        pengurut.setRowFilter(new RowFilter<>() {
            @Override
            public boolean include(Entry<? extends ModelTabel<T>, ? extends Integer> baris) {
                return syarat.test(model.data.get(baris.getIdentifier()));
            }
        });
    }

    // Objek yang sedang tampil setelah disaring dan diurutkan
    List<T> ambilTampil() {

        List<T> hasil = new ArrayList<>();

        for (int baris = 0; baris < getRowCount(); baris++) {
            hasil.add(ambil(baris));
        }

        return hasil;
    }

    T ambilTerpilih() {
        return getSelectedRow() < 0 ? null : ambil(getSelectedRow());
    }

    void pilih(T objek) {

        int posisi = model.data.indexOf(objek);
        int baris = posisi < 0 ? -1 : convertRowIndexToView(posisi);

        if (baris >= 0) {
            setRowSelectionInterval(baris, baris);
        }
    }

    // Nomor baris di layar berbeda dengan nomor di List ketika diurutkan
    private T ambil(int baris) {
        return model.data.get(convertRowIndexToModel(baris));
    }

    // ==========================================
    // EVENT
    // ==========================================

    void saatDipilih(Runnable aksi) {
        getSelectionModel().addListSelectionListener(event -> aksi.run());
    }

    // MouseListener dan KeyListener melalui class Adapter-nya.
    // Klik dua kali dan tombol Enter menjalankan aksi yang sama.
    void saatDibuka(Runnable aksi) {

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (event.getClickCount() == 2 && rowAtPoint(event.getPoint()) >= 0) {
                    aksi.run();
                }
            }
        });

        saatDitekan(KeyEvent.VK_ENTER, aksi);
    }

    void saatDihapus(Runnable aksi) {
        saatDitekan(KeyEvent.VK_DELETE, aksi);
    }

    private void saatDitekan(int tombol, Runnable aksi) {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                if (event.getKeyCode() == tombol && getSelectedRow() >= 0) {
                    event.consume();  // Aksi bawaan JTable tidak ikut berjalan
                    aksi.run();
                }
            }
        });
    }

    // ==========================================
    // TAMPILAN
    // ==========================================

    // Teks lengkap muncul hanya ketika tulisannya terpotong
    @Override
    public String getToolTipText(MouseEvent event) {

        int baris = rowAtPoint(event.getPoint());
        int kolom = columnAtPoint(event.getPoint());

        if (baris < 0 || kolom < 0) {
            return null;
        }

        int lebarIsi = prepareRenderer(getCellRenderer(baris, kolom), baris, kolom)
            .getPreferredSize().width;

        if (lebarIsi <= getCellRect(baris, kolom, false).width) {
            return null;
        }

        Kolom<T> pengaturan = daftarKolom.get(kolom);
        String teks = pengaturan.isi.apply(ambil(baris));

        return pengaturan.keterangan == null
            ? teks : teks + ", " + pengaturan.keterangan.apply(ambil(baris));
    }

    @Override
    public JToolTip createToolTip() {
        JToolTip petunjuk = super.createToolTip();
        Gaya.tanpaHtml(petunjuk);
        return petunjuk;
    }

    // Pesan di tengah tabel ketika tidak ada baris yang tampil
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        if (getRowCount() == 0) {
            Graphics2D kuas = Gaya.haluskan(g);
            kuas.setColor(Gaya.redup);
            kuas.setFont(getFont());
            int lebar = kuas.getFontMetrics().stringWidth(pesanKosong);
            kuas.drawString(
                pesanKosong, (getWidth() - lebar) / 2, Math.max(28, getHeight() / 2)
            );
            kuas.dispose();
        }
    }

    // ==========================================
    // CLASS PENDUKUNG
    // ==========================================

    // TableModel memberi tahu JTable jumlah baris dan isi setiap selnya
    private static class ModelTabel<T> extends AbstractTableModel {

        private final transient List<Kolom<T>> daftarKolom;
        private transient List<T> data = new ArrayList<>();

        ModelTabel(List<Kolom<T>> daftarKolom) {
            this.daftarKolom = daftarKolom;
        }

        @Override
        public int getRowCount() {
            return data.size();
        }

        @Override
        public int getColumnCount() {
            return daftarKolom.size();
        }

        @Override
        public String getColumnName(int kolom) {
            return daftarKolom.get(kolom).judul;
        }

        // Seluruh objek dikirim, lalu SelTabel memilih bagian yang ditampilkan
        @Override
        public Object getValueAt(int baris, int kolom) {
            return data.get(baris);
        }
    }

    // Klik pertama mengurutkan naik, klik kedua turun, klik ketiga kembali
    // ke urutan semula.
    private static class PengurutTabel<T> extends TableRowSorter<ModelTabel<T>> {

        PengurutTabel(ModelTabel<T> model) {
            super(model);
        }

        @Override
        public void toggleSortOrder(int kolom) {

            boolean sudahTurun = !getSortKeys().isEmpty()
                && getSortKeys().get(0).getColumn() == kolom
                && getSortKeys().get(0).getSortOrder() == SortOrder.DESCENDING;

            if (sudahTurun) {
                setSortKeys(null);
            } else {
                super.toggleSortOrder(kolom);
            }
        }
    }

    private class JudulKolom extends JLabel implements TableCellRenderer {

        JudulKolom() {
            setOpaque(true);
            setBackground(Gaya.latar);
            setForeground(Gaya.teks);
            setFont(Gaya.huruf(Font.BOLD, 13));
            setHorizontalTextPosition(SwingConstants.LEADING);
            setIconTextGap(6);
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Gaya.garis),
                BorderFactory.createEmptyBorder(0, 10, 0, 10)
            ));
        }

        @Override
        public Component getTableCellRendererComponent(
                JTable tabel, Object judul, boolean terpilih, boolean fokus,
                int baris, int kolom) {

            setText(judul.toString());
            setIcon(ikonUrutan(kolom));
            setHorizontalAlignment(
                daftarKolom.get(kolom).rataKanan
                    ? SwingConstants.RIGHT : SwingConstants.LEFT
            );
            return this;
        }

        private Icon ikonUrutan(int kolom) {

            if (pengurut.getSortKeys().isEmpty()
                    || pengurut.getSortKeys().get(0).getColumn() != kolom) {
                return null;
            }

            return UIManager.getIcon(
                pengurut.getSortKeys().get(0).getSortOrder() == SortOrder.ASCENDING
                    ? "Table.ascendingSortIcon" : "Table.descendingSortIcon"
            );
        }
    }
}
