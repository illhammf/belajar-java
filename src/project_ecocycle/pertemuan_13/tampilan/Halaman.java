package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import project_ecocycle.pertemuan_13.data.BankSampah;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.PanelBulat;

// Induk semua halaman. Judul, jarak tepi, dan cara menangani kesalahan cukup
// ditulis satu kali di sini, lalu diwariskan ke setiap halaman.
abstract class Halaman extends JPanel {

    private static final int LEBAR_KIRI = 330;

    protected final JendelaUtama jendela;
    protected final transient BankSampah bank;

    private final String judul;
    private JButton tombolBawaan;

    protected Halaman(JendelaUtama jendela, String judul, String keterangan) {

        super(new BorderLayout(18, 16));
        this.jendela = jendela;
        this.bank = jendela.getBank();
        this.judul = judul;

        setBorder(BorderFactory.createEmptyBorder(18, 28, 22, 28));
        add(Susun.tegak(
            2, Gaya.label(judul, Font.BOLD, 23, Gaya.teks), Gaya.labelRedup(keterangan)
        ), BorderLayout.NORTH);
    }

    // Dipanggil setiap kali halaman dibuka, sehingga datanya selalu terbaru.
    // abstract berarti setiap halaman wajib menulis isinya sendiri.
    abstract void muatData();

    String getJudul() {
        return judul;
    }

    // Tombol yang ikut tertekan ketika Enter ditekan di dalam form
    JButton getTombolBawaan() {
        return tombolBawaan;
    }

    protected void setTombolBawaan(JButton tombol) {
        this.tombolBawaan = tombol;
    }

    // ==========================================
    // MENYUSUN HALAMAN
    // ==========================================

    // Kolom kiri lebarnya tetap dan dapat digulir pada layar yang pendek
    protected JScrollPane kolomKiri(JComponent... isi) {
        JScrollPane gulir = Gaya.gulirHalaman(Susun.tegak(14, isi), Gaya.latar);
        gulir.setPreferredSize(new Dimension(LEBAR_KIRI, 0));
        return gulir;
    }

    // Panel berisi baris penyaring di atas, tabel di tengah, dan tombol di bawah.
    // BorderLayout memberikan semua sisa ruang kepada bagian CENTER.
    protected JPanel panelTabel(JComponent atas, Tabel<?> tabel, JComponent bawah) {

        JPanel panel = PanelBulat.isi(new BorderLayout(0, 12));
        panel.add(atas, BorderLayout.NORTH);
        panel.add(tabel.denganGulir(), BorderLayout.CENTER);

        if (bawah != null) {
            panel.add(bawah, BorderLayout.SOUTH);
        }

        return panel;
    }

    // ==========================================
    // MENJALANKAN PERINTAH
    // ==========================================

    // BankSampah menolak data yang melanggar aturan dengan melempar exception.
    // Pesannya ditampilkan di form, atau di dialog jika form-nya null.
    // Hasilnya true jika perintahnya berhasil.
    protected boolean coba(PanelForm form, Runnable perintah) {

        try {
            perintah.run();
            return true;

        } catch (IllegalArgumentException e) {
            if (form != null) {
                form.aturPesan(e.getMessage());
            } else {
                jendela.tampilkanKesalahan(e.getMessage());
            }

            return false;
        }
    }

    // Mengganti isi JComboBox tanpa menjalankan ActionListener-nya.
    // Pilihan sebelumnya dipertahankan jika masih ada di daftar yang baru.
    protected static <E> void isiPilihan(JComboBox<E> combo, List<E> data, E dipilih) {

        DefaultComboBoxModel<E> model = new DefaultComboBoxModel<>();
        model.addAll(data);
        model.setSelectedItem(data.contains(dipilih) ? dipilih : null);
        combo.setModel(model);
    }

    // getSelectedItem() menghasilkan Object, sehingga jenisnya dikembalikan
    // dengan mengambil isi model pada posisi yang dipilih.
    protected static <E> E ambilPilihan(JComboBox<E> combo) {
        int posisi = combo.getSelectedIndex();
        return posisi < 0 ? null : combo.getItemAt(posisi);
    }

    // Pencarian tidak membedakan huruf besar dan kecil
    protected static boolean cocok(String teks, String dicari) {
        return teks.toLowerCase().contains(dicari.trim().toLowerCase());
    }
}
