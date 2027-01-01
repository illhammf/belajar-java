package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.text.JTextComponent;

import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.gaya.PanelBulat;

// Form di sisi kiri halaman: judul, pasangan label dan isian, pesan
// kesalahan, lalu tombol.
class PanelForm extends PanelBulat {

    private static final int JARAK = 12;
    private static final int LEBAR_ISI = 290;

    private final JLabel labelJudul = Gaya.label("", Font.BOLD, 15, Gaya.teks);
    private final TeksPanjang labelPesan = new TeksPanjang("", LEBAR_ISI, Gaya.bahaya);

    PanelForm(String judul) {
        super(new GridBagLayout(), Gaya.permukaan, 6, 18, 18);
        aturJudul(judul);
        aturPesan("");
        tambahBebas(labelJudul);
    }

    void aturJudul(String judul) {
        labelJudul.setText(judul);
    }

    // Pesan kosong disembunyikan agar tidak menyisakan ruang di form
    void aturPesan(String pesan) {
        labelPesan.setText(pesan);
        labelPesan.setVisible(!pesan.isEmpty());
    }

    void tambah(String label, JComponent isian) {
        tambahBebas(pasangkan(label, isian));
    }

    // GridLayout membagi lebarnya menjadi dua bagian yang sama besar
    void tambahBerdampingan(String labelKiri, JComponent kiri,
                            String labelKanan, JComponent kanan) {

        JPanel baris = Gaya.panelPolos(new GridLayout(1, 2, JARAK, 0));
        baris.add(pasangkan(labelKiri, kiri));
        baris.add(pasangkan(labelKanan, kanan));
        tambahBebas(baris);
    }

    void tambahBebas(JComponent komponen) {
        Susun.tambahKeBawah(this, komponen, JARAK);
    }

    // Selalu dipanggil terakhir, karena pesan dan tombol berada paling bawah
    void tambahTombol(JButton... daftarTombol) {
        tambahBebas(labelPesan);
        tambahBebas(Susun.mendatar(10, daftarTombol));
    }

    private JPanel pasangkan(String nama, JComponent isian) {

        JLabel label = Gaya.labelRedup(nama);
        label.setLabelFor(isian);  // Dibacakan oleh aplikasi pembaca layar
        hapusPesanSaatDiisi(isian);

        // JTextArea memerlukan JScrollPane agar isinya dapat digulir
        JComponent tampil =
            isian instanceof JTextArea area ? Gaya.bungkusArea(area) : isian;

        return Susun.tegak(6, label, tampil);
    }

    // Pesan kesalahan hilang begitu isiannya mulai diperbaiki
    private void hapusPesanSaatDiisi(JComponent isian) {

        if (isian instanceof JTextComponent kolom) {
            PengamatTeks.pasang(kolom, () -> aturPesan(""));
        } else if (isian instanceof JComboBox<?> pilihan) {
            pilihan.addActionListener(event -> aturPesan(""));
        } else if (isian instanceof KolomWaktu waktu) {
            PengamatTeks.pasang(waktu.ambilKolom(), () -> aturPesan(""));
        }
    }
}
