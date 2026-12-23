package pertemuan_13.contoh._05_event_handling;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class EventHandlingDemo implements ActionListener {

    private JFrame frame;
    private JTextField fieldNama;
    private JButton buttonTampilkan;
    private JButton buttonReset;

    public EventHandlingDemo() {

        // Membuat jendela utama
        frame = new JFrame("Demo Event Handling");

        frame.setSize(450, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        // Membuat komponen
        JLabel labelNama = new JLabel("Nama Nasabah:");

        fieldNama = new JTextField(20);

        buttonTampilkan = new JButton("Tampilkan");
        buttonReset = new JButton("Reset");

        // Memasang ActionListener pada komponen
        buttonTampilkan.addActionListener(this);
        buttonReset.addActionListener(this);
        fieldNama.addActionListener(this);

        // Menambahkan komponen ke jendela
        frame.add(labelNama);
        frame.add(fieldNama);
        frame.add(buttonTampilkan);
        frame.add(buttonReset);

        // Menampilkan jendela
        frame.setVisible(true);
    }

    // Menangani ActionEvent
    @Override
    public void actionPerformed(ActionEvent event) {

        // Memeriksa sumber event
        if (event.getSource() == buttonTampilkan
                || event.getSource() == fieldNama) {

            String nama = fieldNama.getText().trim();

            if (nama.isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Nama tidak boleh kosong!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                    frame,
                    "Halo, " + nama + "!\nSelamat datang di EcoCycle.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

        } else if (event.getSource() == buttonReset) {

            fieldNama.setText("");

            JOptionPane.showMessageDialog(
                frame,
                "Form berhasil dikosongkan.",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new EventHandlingDemo();
        });
    }
}
