package project_ecocycle.pertemuan_13;

import javax.swing.SwingUtilities;

import project_ecocycle.pertemuan_13.data.BankSampah;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.tampilan.JendelaUtama;

// ==========================================
// ECOCYCLE - PERTEMUAN 13 (JAVA SWING)
// ==========================================

public class EcoCycle {

    public static void main(String[] args) {

        // Semua komponen Swing harus dibuat dan diubah di Event Dispatch Thread,
        // yaitu thread yang menggambar tampilan dan menjalankan event.
        SwingUtilities.invokeLater(() -> {
            Gaya.pasang(false);  // false berarti mode terang
            Gaya.pantauFokus();

            new JendelaUtama(new BankSampah()).setVisible(true);
        });
    }
}
