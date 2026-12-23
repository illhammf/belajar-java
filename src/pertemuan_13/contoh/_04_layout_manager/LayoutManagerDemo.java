package pertemuan_13.contoh._04_layout_manager;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class LayoutManagerDemo {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Membuat jendela utama
            JFrame frame = new JFrame("Demo Layout Manager");

            frame.setSize(700, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // Container utama menggunakan BorderLayout
            frame.setLayout(new BorderLayout(10, 10));
            /*
            Parameter yang digunakan:
            - FlowLayout.CENTER: komponen disejajarkan ke tengah.
            - 10: jarak horizontal antarkomponen.
            - 10: jarak vertikal antarkomponen.
            */

            // =====================================
            // 1. FLOW LAYOUT
            // =====================================

            JPanel panelFlow = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
            );

            panelFlow.setBorder(
                BorderFactory.createTitledBorder("1. FlowLayout")
            );

            panelFlow.add(new JButton("Tambah"));
            panelFlow.add(new JButton("Edit"));
            panelFlow.add(new JButton("Hapus"));
            panelFlow.add(new JButton("Cari"));

            // =====================================
            // 2. GRID LAYOUT
            // =====================================

            JPanel panelGrid = new JPanel(
                new GridLayout(2, 3, 10, 10)
            );
            /*
            Artinya:
            - 2 baris.
            - 3 kolom.
            - Jarak horizontal 10 piksel.
            - Jarak vertikal 10 piksel.
            Setiap komponen akan menempati sel dengan ukuran yang sama.
            */

            panelGrid.setBorder(
                BorderFactory.createTitledBorder("2. GridLayout")
            );

            panelGrid.add(new JButton("Kertas"));
            panelGrid.add(new JButton("Plastik"));
            panelGrid.add(new JButton("Botol PET"));
            panelGrid.add(new JButton("Logam"));
            panelGrid.add(new JButton("Kaca"));
            panelGrid.add(new JButton("Lainnya"));

            // =====================================
            // 3. BORDER LAYOUT
            // =====================================

            JPanel panelBorder = new JPanel(
                new BorderLayout(5, 5)
            );

            panelBorder.setBorder(
                BorderFactory.createTitledBorder("3. BorderLayout")
            );

            JLabel north = new JLabel(
                "NORTH - Header Aplikasi",
                SwingConstants.CENTER
            );

            JLabel south = new JLabel(
                "SOUTH - Footer Aplikasi",
                SwingConstants.CENTER
            );

            JButton west = new JButton("WEST");
            JButton east = new JButton("EAST");

            JLabel center = new JLabel(
                "CENTER - Konten Utama",
                SwingConstants.CENTER
            );

            panelBorder.add(north, BorderLayout.NORTH);
            panelBorder.add(south, BorderLayout.SOUTH);
            panelBorder.add(west, BorderLayout.WEST);
            panelBorder.add(east, BorderLayout.EAST);
            panelBorder.add(center, BorderLayout.CENTER);

            // =====================================
            // MENYUSUN SEMUA PANEL
            // =====================================

            JLabel title = new JLabel(
                "DEMONSTRASI JAVA SWING LAYOUT MANAGER",
                SwingConstants.CENTER
            );

            title.setBorder(
                BorderFactory.createEmptyBorder(12, 5, 12, 5)
            );

            JPanel content = new JPanel(
                new GridLayout(3, 1, 10, 10)
            );

            content.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 15, 15)
            );

            content.add(panelFlow);
            content.add(panelGrid);
            content.add(panelBorder);

            frame.add(title, BorderLayout.NORTH);
            frame.add(content, BorderLayout.CENTER);

            // Menampilkan jendela
            frame.setVisible(true);
        });
    }
}
