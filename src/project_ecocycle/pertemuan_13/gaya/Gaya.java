package project_ecocycle.pertemuan_13.gaya;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Insets;
import java.awt.KeyboardFocusManager;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.JTextComponent;

import project_ecocycle.pertemuan_13.model.KategoriSampah;

// Pusat warna, huruf, dan gaya semua komponen. Perannya mirip file CSS:
// halaman cukup membuat komponen Swing biasa, lalu tampilannya mengikuti
// pengaturan di class ini. Package gaya boleh dipelajari paling akhir.
public final class Gaya {

    // Nama client property, yaitu catatan kecil yang ditempelkan ke komponen
    static final String JENIS_TOMBOL = "ecocycle.tombol";
    static final String PETUNJUK = "ecocycle.petunjuk";

    // ==========================================
    // WARNA
    // ==========================================

    public static Color hijau;
    public static Color hijauTeks;
    public static Color menu;
    public static Color latar;
    public static Color permukaan;
    public static Color teks;
    public static Color redup;
    public static Color garis;
    public static Color pilih;
    public static Color bahaya;
    public static Color waspada;
    public static Color waspadaTeks;

    private static Color kertas;
    private static Color plastik;
    private static Color botolPet;

    // Warna menu samping dan panel timbangan, sama pada kedua mode
    public static final Color MENU_TEKS = new Color(0xDDEBE0);
    public static final Color MENU_REDUP = new Color(0xA5C0AC);
    public static final Color TIMBANGAN = new Color(0x0F2418);
    public static final Color TIMBANGAN_ANGKA = new Color(0xB7F2BC);
    public static final Color TIMBANGAN_REDUP = new Color(0xA9C4AF);

    private static boolean gelap;

    private Gaya() {
        // Hanya berisi method static, tidak perlu dibuat objeknya
    }

    private static void aturWarna(boolean modeGelap) {

        gelap = modeGelap;
        hijau = pilihWarna(0x2E7D32, 0x3E9644);
        hijauTeks = pilihWarna(0x256B2A, 0x8FD694);
        menu = pilihWarna(0x17402A, 0x0D1F15);
        latar = pilihWarna(0xEDF2EC, 0x131C16);
        permukaan = pilihWarna(0xFFFFFF, 0x1B2A20);
        teks = pilihWarna(0x18271C, 0xE6EFE6);
        redup = pilihWarna(0x566558, 0xA3B3A5);
        garis = pilihWarna(0xD2DDD2, 0x34463A);
        pilih = pilihWarna(0xDCEBDD, 0x284231);
        bahaya = pilihWarna(0xB3261E, 0xFF9087);
        waspada = pilihWarna(0xFFF3D6, 0x3D3113);
        waspadaTeks = pilihWarna(0x6B4700, 0xFFDE9C);

        kertas = pilihWarna(0xB0702F, 0xC4833F);
        plastik = pilihWarna(0x2A6FC9, 0x4C8DE8);
        botolPet = pilihWarna(0x0E9384, 0x1FA594);
    }

    private static Color pilihWarna(int terang, int gelapnya) {
        return new Color(gelap ? gelapnya : terang);
    }

    public static boolean isGelap() {
        return gelap;
    }

    // Warna setiap kategori mengikuti materialnya: kardus, plastik, dan botol
    public static Color warnaKategori(KategoriSampah kategori) {
        return switch (kategori) {
            case KERTAS -> kertas;
            case PLASTIK -> plastik;
            case BOTOL_PET -> botolPet;
        };
    }

    // ==========================================
    // HURUF
    // ==========================================

    public static Font huruf(int gaya, int ukuran) {
        return new Font("Segoe UI", gaya, ukuran);
    }

    // Lebar setiap angka Consolas sama, sehingga tampilan timbangan tidak
    // bergeser ketika berat sedang diketik.
    public static Font hurufAngka(int ukuran) {
        return new Font("Consolas", Font.PLAIN, ukuran);
    }

    // ==========================================
    // MEMASANG GAYA
    // ==========================================

    // UIManager menyimpan nilai bawaan semua komponen Swing. Method ini harus
    // dipanggil sebelum komponen dibuat.
    public static void pasang(boolean modeGelap) {

        aturWarna(modeGelap);

        FontUIResource huruf = new FontUIResource(huruf(Font.PLAIN, 13));

        for (Object kunci : new ArrayList<>(UIManager.getLookAndFeelDefaults().keySet())) {
            if (kunci.toString().endsWith(".font")) {
                UIManager.put(kunci, huruf);
            }
        }

        // Class penggambar buatan sendiri untuk beberapa komponen
        UIManager.put("ButtonUI", TombolUI.class.getName());
        UIManager.put("ComboBoxUI", PilihanUI.class.getName());
        UIManager.put("ScrollBarUI", GulirUI.class.getName());
        UIManager.put("SpinnerUI", PutarUI.class.getName());
        UIManager.put("TextFieldUI", KolomUI.class.getName());
        UIManager.put("TextAreaUI", AreaUI.class.getName());

        UIManager.put("CheckBox.icon", new IkonPilihan(false));
        UIManager.put("RadioButton.icon", new IkonPilihan(true));
        UIManager.put("Table.ascendingSortIcon", new IkonUrut(true));
        UIManager.put("Table.descendingSortIcon", new IkonUrut(false));

        // Ikon JOptionPane
        UIManager.put("OptionPane.questionIcon", new IkonDialog("?", hijau));
        UIManager.put("OptionPane.informationIcon", new IkonDialog("i", hijau));
        UIManager.put("OptionPane.warningIcon", new IkonDialog("!", bahaya));
        UIManager.put("OptionPane.errorIcon", new IkonDialog("!", bahaya));
        UIManager.put("OptionPane.border", BorderFactory.createEmptyBorder(20, 20, 16, 20));

        warnai(latar, "Panel.background", "OptionPane.background", "Viewport.background");
        warnai(permukaan, "Table.background", "List.background", "TextField.background",
            "TextArea.background", "FormattedTextField.background",
            "ComboBox.background", "ComboBox.disabledBackground", "ToolTip.background",
            "ScrollPane.background");
        warnai(teks, "Label.foreground", "CheckBox.foreground", "RadioButton.foreground",
            "Table.foreground", "List.foreground", "TextField.foreground",
            "TextArea.foreground", "FormattedTextField.foreground",
            "ComboBox.foreground", "ToolTip.foreground", "Button.foreground",
            "OptionPane.messageForeground", "TextField.caretForeground",
            "TextArea.caretForeground", "FormattedTextField.caretForeground",
            "Table.selectionForeground", "List.selectionForeground",
            "ComboBox.selectionForeground", "TextField.selectionForeground",
            "TextArea.selectionForeground", "FormattedTextField.selectionForeground");
        warnai(pilih, "Table.selectionBackground", "List.selectionBackground",
            "ComboBox.selectionBackground", "TextField.selectionBackground",
            "TextArea.selectionBackground", "FormattedTextField.selectionBackground");
        warnai(redup, "ComboBox.disabledForeground", "CheckBox.disabledText",
            "RadioButton.disabledText");
        warnai(garis, "Table.gridColor");

        // Garis fokus bawaan CheckBox diganti dengan garis milik IkonPilihan
        UIManager.put("CheckBox.focus", new Color(0, 0, 0, 0));
        UIManager.put("RadioButton.focus", new Color(0, 0, 0, 0));

        UIManager.put("ToolTip.border", BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(garis),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        UIManager.put("ScrollPane.border", BorderFactory.createEmptyBorder());
        UIManager.put("FormattedTextField.border", BorderFactory.createEmptyBorder());
        UIManager.put("Spinner.editorBorderPainted", false);
        UIManager.put("Table.focusCellHighlightBorder", BorderFactory.createEmptyBorder());
    }

    // Warna dari UIManager harus berupa UIResource agar dianggap nilai bawaan
    private static void warnai(Color warna, String... kunci) {
        for (String nama : kunci) {
            UIManager.put(nama, new ColorUIResource(warna));
        }
    }

    // Garis tepi kolom isian berubah hijau ketika sedang dipakai. Cukup
    // dipanggil satu kali, karena berlaku untuk seluruh aplikasi.
    public static void pantauFokus() {
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addPropertyChangeListener(
            "permanentFocusOwner", event -> {
                gambarUlang(event.getOldValue());
                gambarUlang(event.getNewValue());
            }
        );
    }

    // Komponen luar ikut digambar ulang, karena garisnya bisa saja milik
    // JSpinner atau JScrollPane yang membungkus kolom isiannya.
    private static void gambarUlang(Object objek) {
        Component komponen = objek instanceof Component c ? c : null;

        for (int i = 0; i < 4 && komponen != null; i++) {
            komponen.repaint();
            komponen = komponen.getParent();
        }
    }

    // ==========================================
    // MEMBUAT KOMPONEN
    // ==========================================

    public static JLabel label(String isi) {
        return label(isi, Font.PLAIN, 13, teks);
    }

    public static JLabel labelRedup(String isi) {
        return label(isi, Font.PLAIN, 13, redup);
    }

    public static JLabel judulBagian(String isi) {
        return label(isi, Font.BOLD, 15, teks);
    }

    public static JLabel label(String isi, int gaya, int ukuran, Color warna) {

        JLabel label = new JLabel();
        tanpaHtml(label);
        label.setText(isi);
        label.setFont(huruf(gaya, ukuran));
        label.setForeground(warna);
        return label;
    }

    public static JLabel labelAngka(String isi, int ukuran, Color warna) {
        JLabel label = label(isi, Font.PLAIN, ukuran, warna);
        label.setFont(hurufAngka(ukuran));
        return label;
    }

    // JLabel menganggap teks berawalan <html> sebagai halaman web. Fitur itu
    // dimatikan agar nama nasabah selalu tampil apa adanya.
    public static void tanpaHtml(JComponent komponen) {
        komponen.putClientProperty("html.disable", Boolean.TRUE);
    }

    public static JButton tombolUtama(String isi) {
        return tombol(isi, "utama");
    }

    public static JButton tombolBahaya(String isi) {
        return tombol(isi, "bahaya");
    }

    // Hijau muda, dipakai di atas panel timbangan yang gelap
    public static JButton tombolTerang(String isi) {
        return tombol(isi, "terang");
    }

    private static JButton tombol(String isi, String jenis) {
        JButton tombol = new JButton(isi);
        tombol.putClientProperty(JENIS_TOMBOL, jenis);
        return tombol;
    }

    // Swing tidak memiliki teks petunjuk seperti promptText di JavaFX,
    // jadi teksnya digambar sendiri oleh KolomUI, AreaUI, dan PilihanUI.
    public static <K extends JComponent> K denganPetunjuk(K komponen, String petunjuk) {
        komponen.putClientProperty(PETUNJUK, petunjuk);
        return komponen;
    }

    // Panel tembus pandang, dipakai untuk menyusun komponen di atas panel lain
    public static JPanel panelPolos(LayoutManager susunan) {
        JPanel panel = new JPanel(susunan);
        panel.setOpaque(false);
        return panel;
    }

    // JTextArea tidak memiliki scroll sendiri, jadi dibungkus JScrollPane
    public static JScrollPane bungkusArea(JTextArea area) {

        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setOpaque(false);

        // Tombol Tab berpindah ke isian berikutnya, bukan menambah spasi
        area.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, null);
        area.setFocusTraversalKeys(KeyboardFocusManager.BACKWARD_TRAVERSAL_KEYS, null);

        JScrollPane gulir = new JScrollPane(area) {
            @Override
            protected void paintComponent(Graphics g) {
                isiBulat(g, this, permukaan, GarisBulat.RADIUS);
            }
        };
        gulir.setOpaque(false);
        gulir.getViewport().setOpaque(false);
        gulir.setBorder(new GarisBulat(new Insets(7, 11, 7, 6)));
        return gulir;
    }

    public static JScrollPane gulirHalaman(JComponent isi, Color warnaLatar) {

        // Lebar isi mengikuti jendela, sehingga hanya dapat digulir ke bawah
        JPanel pembungkus = new PanelGulir();
        pembungkus.setBackground(warnaLatar);
        pembungkus.add(isi, BorderLayout.NORTH);

        JScrollPane gulir = new JScrollPane(
            pembungkus,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        gulir.setBorder(BorderFactory.createEmptyBorder());
        gulir.setBackground(warnaLatar);
        gulir.getViewport().setBackground(warnaLatar);
        return gulir;
    }

    public static void kursorTangan(JComponent komponen) {
        komponen.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // ==========================================
    // MENGGAMBAR
    // ==========================================

    // Salinan Graphics yang tepinya halus. Setelah selesai, panggil dispose().
    public static Graphics2D haluskan(Graphics g) {

        Graphics2D kuas = (Graphics2D) g.create();
        kuas.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        kuas.setRenderingHint(
            RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

        // Pengaturan huruf mengikuti Windows agar sama tajamnya dengan JLabel
        Object hurufLayar =
            Toolkit.getDefaultToolkit().getDesktopProperty("awt.font.desktophints");

        if (hurufLayar instanceof Map<?, ?> pengaturan) {
            kuas.addRenderingHints(pengaturan);
        }

        return kuas;
    }

    // Mengisi seluruh komponen dengan kotak bersudut bulat
    static void isiBulat(Graphics g, JComponent komponen, Color warna, int radius) {
        Graphics2D kuas = haluskan(g);
        kuas.setColor(warna);
        kuas.fillRoundRect(
            0, 0, komponen.getWidth(), komponen.getHeight(), radius * 2, radius * 2
        );
        kuas.dispose();
    }

    // Ikon jendela di taskbar: panah daur ulang di atas kotak hijau
    public static Image ikonAplikasi() {

        BufferedImage gambar = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
        Graphics2D kuas = haluskan(gambar.getGraphics());
        kuas.setColor(new Color(0x2E7D32));
        kuas.fillRoundRect(0, 0, 64, 64, 18, 18);
        kuas.setColor(Color.WHITE);
        kuas.translate(9, 9);
        kuas.scale(2.3, 2.3);
        kuas.setStroke(new BasicStroke(2f));
        IkonMenu.ANTREAN.gambar(kuas);
        kuas.dispose();
        return gambar;
    }

    // Dipanggil oleh KolomUI dan AreaUI ketika kolomnya masih kosong
    static void gambarPetunjuk(Graphics g, JTextComponent kolom) {

        if (kolom.getDocument().getLength() > 0
                || !(kolom.getClientProperty(PETUNJUK) instanceof String petunjuk)) {
            return;
        }

        Insets tepi = kolom.getInsets();
        Graphics2D kuas = haluskan(g);
        kuas.setColor(redup);
        kuas.setFont(kolom.getFont());

        int y = kolom instanceof JTextArea
            ? tepi.top + kuas.getFontMetrics().getAscent()
            : (kolom.getHeight() - kuas.getFontMetrics().getHeight()) / 2
                + kuas.getFontMetrics().getAscent();

        kuas.drawString(petunjuk, tepi.left, y);
        kuas.dispose();
    }

    // Warna di antara dua warna. bagian 0 berarti warna a, 1 berarti warna b.
    static Color campur(Color a, Color b, double bagian) {
        return new Color(
            (int) Math.round(a.getRed() + (b.getRed() - a.getRed()) * bagian),
            (int) Math.round(a.getGreen() + (b.getGreen() - a.getGreen()) * bagian),
            (int) Math.round(a.getBlue() + (b.getBlue() - a.getBlue()) * bagian)
        );
    }
}
