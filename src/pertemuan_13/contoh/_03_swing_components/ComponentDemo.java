
package pertemuan_13.contoh._03_swing_components;

import java.awt.FlowLayout; // Library untuk mengatur layout komponen dalam panel (Flow untuk mengatur komponen secara horizontal)
import java.awt.GridLayout; // Library untuk mengatur layout komponen dalam panel (Grid untuk mengatur komponen dalam bentuk grid)

// Library Swing untuk membuat GUI
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ComponentDemo {

    public static void main(String[] args) {

        // Menjalankan GUI pada Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {

            // Membuat jendela utama
            JFrame frame = new JFrame("Demo Swing Components");

            frame.setSize(500, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            // Membuat panel utama
            JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));

            panel.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
            );

            // 1. JLabel dan JTextField
            JLabel labelNama = new JLabel("Nama Nasabah:");
            JTextField fieldNama = new JTextField();

            // 2. JLabel dan JComboBox
            JLabel labelJenis = new JLabel("Jenis Sampah:");

            String[] jenisSampah = {
                "Kertas",
                "Plastik",
                "Botol PET"
            };

            JComboBox<String> comboJenis =
                new JComboBox<>(jenisSampah);

            // 3. JRadioButton dan ButtonGroup
            JLabel labelStatus = new JLabel("Status Nasabah:");

            JRadioButton radioBaru =
                new JRadioButton("Nasabah Baru");

            JRadioButton radioLama =
                new JRadioButton("Nasabah Lama");

            ButtonGroup groupStatus = new ButtonGroup();

            groupStatus.add(radioBaru);
            groupStatus.add(radioLama);

            radioBaru.setSelected(true);

            JPanel panelRadio = new JPanel(new FlowLayout(FlowLayout.LEFT));

            panelRadio.add(radioBaru);
            panelRadio.add(radioLama);

            // 4. JCheckBox
            JLabel labelLayanan = new JLabel("Layanan Tambahan:");

            JCheckBox checkJemput =
                new JCheckBox("Layanan Penjemputan");

            JCheckBox checkNotifikasi =
                new JCheckBox("Notifikasi Setoran");

            JPanel panelCheck = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
            );

            panelCheck.add(checkJemput);
            panelCheck.add(checkNotifikasi);

            // 5. JTextArea
            JLabel labelAlamat = new JLabel("Alamat Nasabah:");

            JTextArea areaAlamat = new JTextArea(4, 20);
            areaAlamat.setLineWrap(true);
            areaAlamat.setWrapStyleWord(true);

            JScrollPane scrollAlamat =
                new JScrollPane(areaAlamat);

            // 6. JButton
            JButton buttonSimpan =
                new JButton("Simpan Data");

            JButton buttonReset =
                new JButton("Reset Form");

            JPanel panelButton = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
            );

            panelButton.add(buttonSimpan);
            panelButton.add(buttonReset);

            // Menambahkan seluruh komponen ke panel utama
            panel.add(labelNama);
            panel.add(fieldNama);

            panel.add(labelJenis);
            panel.add(comboJenis);

            panel.add(labelStatus);
            panel.add(panelRadio);

            panel.add(labelLayanan);
            panel.add(panelCheck);

            panel.add(labelAlamat);
            panel.add(scrollAlamat);

            panel.add(panelButton);

            // Menambahkan panel ke jendela
            frame.add(panel);

            // Menampilkan jendela
            frame.setVisible(true);
        });
    }
}
