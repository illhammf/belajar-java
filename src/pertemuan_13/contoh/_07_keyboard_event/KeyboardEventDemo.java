package pertemuan_13.contoh._07_keyboard_event;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyAdapter; // digunakan untuk menangani event keyboard tanpa harus mengimplementasikan semua method KeyListener.
import java.awt.event.KeyEvent; // digunakan untuk mendapatkan informasi tombol yang ditekan.
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class KeyboardEventDemo {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Membuat jendela utama
            JFrame frame = new JFrame("Demo Keyboard Event");

            frame.setSize(600, 450);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout(10, 10));

            // Membuat judul
            JLabel labelJudul = new JLabel(
                "DEMONSTRASI KEYBOARD EVENT",
                SwingConstants.CENTER
            );

            labelJudul.setFont(
                new Font("Arial", Font.BOLD, 18)
            );

            labelJudul.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 10, 10)
            );

            // Membuat label informasi
            JLabel labelStatus = new JLabel(
                "Status: Tekan tombol keyboard!",
                SwingConstants.CENTER
            );

            JLabel labelKoordinat = new JLabel(
                "Posisi: X = 250, Y = 150",
                SwingConstants.CENTER
            );

            // Membuat panel permainan
            JPanel panelArea = new JPanel() {
                // Panel dibuat dengan posisi awal karakter pada koordinat X = 250 dan Y = 150.
                private int x = 250;
                private int y = 150;
                private final int ukuran = 40;

                {
                    setBackground(new Color(235, 245, 235));
                    setFocusable(true);

                    setBorder(
                        BorderFactory.createLineBorder(
                            Color.GREEN,
                            2
                        )
                    );

                    // Memasang KeyListener menggunakan KeyAdapter
                    addKeyListener(new KeyAdapter() {

                        @Override
                        public void keyPressed(KeyEvent event) {

                            int kodeTombol = event.getKeyCode();

                            switch (kodeTombol) {

                                case KeyEvent.VK_UP:
                                    y -= 10;
                                    break;

                                case KeyEvent.VK_DOWN:
                                    y += 10;
                                    break;

                                case KeyEvent.VK_LEFT:
                                    x -= 10;
                                    break;

                                case KeyEvent.VK_RIGHT:
                                    x += 10;
                                    break;

                                case KeyEvent.VK_Q:
                                    System.exit(0);
                                    break;
                            }

                            // Membatasi posisi karakter
                            x = Math.max(
                                0,
                                Math.min(x, getWidth() - ukuran)
                            );

                            y = Math.max(
                                0,
                                Math.min(y, getHeight() - ukuran)
                            );

                            labelStatus.setText(
                                "Tombol ditekan: "
                                + KeyEvent.getKeyText(kodeTombol)
                            );

                            perbaruiKoordinat();
                            repaint();
                        }

                        @Override
                        public void keyReleased(KeyEvent event) {

                            labelStatus.setText(
                                "Tombol dilepaskan: "
                                + KeyEvent.getKeyText(
                                    event.getKeyCode()
                                )
                            );
                        }

                        @Override
                        public void keyTyped(KeyEvent event) {

                            labelStatus.setText(
                                "Karakter diketik: "
                                + event.getKeyChar()
                            );
                        }

                        private void perbaruiKoordinat() {

                            labelKoordinat.setText(
                                "Posisi: X = " + x
                                + ", Y = " + y
                            );
                        }
                    });

                    // Klik panel untuk mengaktifkan fokus keyboard
                    addMouseListener(new MouseAdapter() {

                        @Override
                        public void mouseClicked(MouseEvent event) {
                            requestFocusInWindow();
                        }
                    });
                }

                // Menggambar karakter
                @Override
                protected void paintComponent(Graphics g) {

                    super.paintComponent(g);

                    g.setColor(Color.GREEN);

                    g.fillOval(x, y, ukuran, ukuran);

                    g.setColor(Color.BLACK);

                    g.setFont(new Font("Arial", Font.BOLD, 12));

                    g.drawString(
                        "E",
                        x + 15,
                        y + 25
                    );
                }
            };

            // Membuat petunjuk
            JLabel labelPetunjuk = new JLabel(
                "Gunakan tombol panah untuk bergerak | Q untuk keluar",
                SwingConstants.CENTER
            );

            labelPetunjuk.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 10, 5)
            );

            // Menyusun komponen
            JPanel panelInformasi = new JPanel(
                new BorderLayout(5, 5)
            );

            panelInformasi.add(labelStatus, BorderLayout.NORTH);
            panelInformasi.add(labelKoordinat, BorderLayout.CENTER);
            panelInformasi.add(labelPetunjuk, BorderLayout.SOUTH);

            frame.add(labelJudul, BorderLayout.NORTH);
            frame.add(panelArea, BorderLayout.CENTER);
            frame.add(panelInformasi, BorderLayout.SOUTH);

            // Menampilkan jendela
            frame.setVisible(true);

            // Memberikan fokus keyboard ke panel
            SwingUtilities.invokeLater(
                panelArea::requestFocusInWindow
            );
        });
    }
}
