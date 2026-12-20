package pertemuan_13.contoh._02_joptionpane;

import javax.swing.JOptionPane; // Library untuk membuat dialog input dan pesan

public class JOptionPaneDemo {

    public static void main(String[] args) {

        // 1. Menampilkan dialog informasi
        JOptionPane.showMessageDialog(
            null,
            "Selamat datang di pembelajaran Java Swing!",
            "Informasi",
            JOptionPane.INFORMATION_MESSAGE
        );

        // 2. Meminta input nama pengguna
        String nama = JOptionPane.showInputDialog(
            null,
            "Masukkan nama Anda:",
            "Input Nama",
            JOptionPane.QUESTION_MESSAGE
        );

        // Memeriksa apakah pengguna membatalkan input
        if (nama == null) {
            JOptionPane.showMessageDialog(
                null,
                "Input dibatalkan oleh pengguna.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        // Memeriksa input kosong
        if (nama.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                null,
                "Nama tidak boleh kosong!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // 3. Menampilkan pesan berdasarkan nama pengguna
        JOptionPane.showMessageDialog(
            null,
            "Halo, " + nama + "!\nSelamat belajar Java Swing.",
            "Salam",
            JOptionPane.INFORMATION_MESSAGE
        );

        // 4. Meminta konfirmasi pengguna
        int pilihan = JOptionPane.showConfirmDialog(
            null,
            "Apakah Anda ingin mengakhiri program?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        // 5. Memeriksa pilihan pengguna
        if (pilihan == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                null,
                "Program berhasil diakhiri. Terima kasih!",
                "Selesai",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else if (pilihan == JOptionPane.NO_OPTION) {

            JOptionPane.showMessageDialog(
                null,
                "Anda memilih untuk tetap melanjutkan.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                null,
                "Dialog konfirmasi ditutup.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
