package pertemuan_13.contoh._01_hello_swing;

import javax.swing.JFrame; // Library untuk membuat jendela aplikasi
import javax.swing.JLabel; // Library untuk membuat komponen label
import javax.swing.SwingConstants; // Library untuk mengatur posisi teks pada label

public class HelloSwing {

    public static void main(String[] args) {

        // Membuat jendela aplikasi
        JFrame frame = new JFrame();

        // Mengatur judul jendela
        frame.setTitle("Belajar Java Swing");

        // Mengatur ukuran jendela
        frame.setSize(500, 300);

        // Mengatur operasi ketika tombol close ditekan
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat komponen label
        JLabel label = new JLabel(
            "Hello, Java Swing!",
            SwingConstants.CENTER
        );

        // Menambahkan label ke dalam frame
        frame.add(label);

        // Menempatkan jendela di tengah layar
        frame.setLocationRelativeTo(null);

        // Menampilkan jendela
        frame.setVisible(true);
    }
}
