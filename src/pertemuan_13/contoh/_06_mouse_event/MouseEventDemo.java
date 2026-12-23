package pertemuan_13.contoh._06_mouse_event;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent; // menyimpan informasi mengenai interaksi mouse.
import java.awt.event.MouseListener; // menangani klik, tekan, lepas, masuk, dan keluar.
import java.awt.event.MouseMotionListener; // menangani pergerakan dan drag mouse.

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class MouseEventDemo implements MouseListener, MouseMotionListener { // Class mengimplementasikan dua interface sekaligus.

    private JFrame frame;
    private JPanel panelArea;
    private JLabel labelStatus;
    private JLabel labelKoordinat;

    public MouseEventDemo() {

        // Membuat jendela utama
        frame = new JFrame("Demo Mouse Event");

        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Membuat judul
        JLabel labelJudul = new JLabel(
            "DEMONSTRASI MOUSE EVENT",
            SwingConstants.CENTER
        );

        labelJudul.setFont(new Font("Arial", Font.BOLD, 18));
        labelJudul.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 10, 10)
        );

        // Membuat area interaksi mouse
        panelArea = new JPanel(new BorderLayout());

        panelArea.setBackground(new Color(220, 240, 220));

        panelArea.setBorder(
            BorderFactory.createLineBorder(Color.GREEN, 2)
        );

        JLabel labelPetunjuk = new JLabel(
            "Gerakkan dan klik mouse pada area ini!",
            SwingConstants.CENTER
        );

        labelPetunjuk.setFont(new Font("Arial", Font.BOLD, 16));

        panelArea.add(labelPetunjuk, BorderLayout.CENTER);

        // Membuat label status
        labelStatus = new JLabel(
            "Status: Menunggu interaksi mouse...",
            SwingConstants.CENTER
        );

        labelKoordinat = new JLabel(
            "Koordinat: -",
            SwingConstants.CENTER
        );

        // Mendaftarkan MouseListener
        panelArea.addMouseListener(this);

        // Mendaftarkan MouseMotionListener
        panelArea.addMouseMotionListener(this);

        // Menyusun komponen
        frame.add(labelJudul, BorderLayout.NORTH);
        frame.add(panelArea, BorderLayout.CENTER);

        JPanel panelInformasi = new JPanel(
            new BorderLayout(5, 5)
        );

        panelInformasi.add(labelStatus, BorderLayout.CENTER);
        panelInformasi.add(labelKoordinat, BorderLayout.SOUTH);

        panelInformasi.setBorder(
            BorderFactory.createEmptyBorder(5, 10, 15, 10)
        );

        frame.add(panelInformasi, BorderLayout.SOUTH);

        // Menampilkan jendela
        frame.setVisible(true);
    }

    // Ketika mouse diklik
    @Override
    public void mouseClicked(MouseEvent event) {

        labelStatus.setText(
            "Status: Mouse berhasil diklik!"
        );

        panelArea.setBackground(new Color(255, 230, 180));
    }

    // Ketika tombol mouse ditekan
    @Override
    public void mousePressed(MouseEvent event) {

        labelStatus.setText(
            "Status: Tombol mouse sedang ditekan."
        );
    }

    // Ketika tombol mouse dilepaskan
    @Override
    public void mouseReleased(MouseEvent event) {

        labelStatus.setText(
            "Status: Tombol mouse dilepaskan."
        );
    }

    // Ketika pointer memasuki area panel
    @Override
    public void mouseEntered(MouseEvent event) {

        labelStatus.setText(
            "Status: Pointer memasuki area panel."
        );

        panelArea.setBackground(new Color(180, 230, 255));
    }

    // Ketika pointer meninggalkan area panel
    @Override
    public void mouseExited(MouseEvent event) {

        labelStatus.setText(
            "Status: Pointer meninggalkan area panel."
        );

        panelArea.setBackground(new Color(220, 240, 220));
        labelKoordinat.setText("Koordinat: -");
    }

    // Ketika pointer mouse bergerak
    @Override
    public void mouseMoved(MouseEvent event) {

        labelStatus.setText(
            "Status: Pointer mouse sedang bergerak."
        );

        labelKoordinat.setText(
            "Koordinat: X = " + event.getX()
            + ", Y = " + event.getY()
        );
    }

    // Ketika mouse digerakkan sambil menekan tombol
    @Override
    public void mouseDragged(MouseEvent event) {

        labelStatus.setText(
            "Status: Mouse sedang di-drag."
        );

        labelKoordinat.setText(
            "Koordinat: X = " + event.getX()
            + ", Y = " + event.getY()
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MouseEventDemo();
        });
    }
}
