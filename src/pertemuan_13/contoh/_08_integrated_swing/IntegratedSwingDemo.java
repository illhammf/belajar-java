package pertemuan_13.contoh._08_integrated_swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class IntegratedSwingDemo implements ActionListener {

    private JFrame frame;

    private JTextField fieldNim;
    private JTextField fieldNama;

    private JComboBox<String> comboProdi;

    private JRadioButton radioLaki;
    private JRadioButton radioPerempuan;

    private JCheckBox checkAktif;
    private JCheckBox checkOrganisasi;

    private JTextArea areaAlamat;

    private JButton buttonTambah;
    private JButton buttonReset;
    private JButton buttonHapus;

    private JTable tableMahasiswa;
    private DefaultTableModel tableModel;

    private JLabel labelStatus;

    public IntegratedSwingDemo() {

        // =====================================
        // 1. MEMBUAT JENDELA UTAMA
        // =====================================

        frame = new JFrame("Student Management GUI");

        frame.setSize(1000, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // =====================================
        // 2. HEADER APLIKASI
        // =====================================

        JLabel labelJudul = new JLabel(
            "STUDENT MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        labelJudul.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JPanel panelHeader = new JPanel(new BorderLayout());

        panelHeader.add(labelJudul, BorderLayout.CENTER);

        // =====================================
        // 3. FORM INPUT MAHASISWA
        // =====================================

        JPanel panelForm = new JPanel(
            new GridLayout(0, 1, 5, 5)
        );

        panelForm.setBorder(
            BorderFactory.createTitledBorder(
                "Form Data Mahasiswa"
            )
        );

        fieldNim = new JTextField();
        fieldNama = new JTextField();

        comboProdi = new JComboBox<>(
            new String[] {
                "Teknik Informatika",
                "Sistem Informasi",
                "Manajemen",
                "Akuntansi"
            }
        );

        radioLaki = new JRadioButton("Laki-laki");
        radioPerempuan = new JRadioButton("Perempuan");

        ButtonGroup groupGender = new ButtonGroup();

        groupGender.add(radioLaki);
        groupGender.add(radioPerempuan);

        radioLaki.setSelected(true);

        checkAktif = new JCheckBox("Mahasiswa Aktif", true);
        checkOrganisasi = new JCheckBox("Mengikuti Organisasi");

        areaAlamat = new JTextArea(3, 20);
        areaAlamat.setLineWrap(true);
        areaAlamat.setWrapStyleWord(true);

        JScrollPane scrollAlamat = new JScrollPane(areaAlamat);

        panelForm.add(new JLabel("NIM:"));
        panelForm.add(fieldNim);

        panelForm.add(new JLabel("Nama Mahasiswa:"));
        panelForm.add(fieldNama);

        panelForm.add(new JLabel("Program Studi:"));
        panelForm.add(comboProdi);

        panelForm.add(new JLabel("Jenis Kelamin:"));

        JPanel panelGender = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        panelGender.add(radioLaki);
        panelGender.add(radioPerempuan);

        panelForm.add(panelGender);

        panelForm.add(new JLabel("Status:"));

        JPanel panelStatus = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        panelStatus.add(checkAktif);
        panelStatus.add(checkOrganisasi);

        panelForm.add(panelStatus);

        panelForm.add(new JLabel("Alamat:"));
        panelForm.add(scrollAlamat);

        // =====================================
        // 4. TOMBOL AKSI
        // =====================================

        buttonTambah = new JButton("Tambah Data");
        buttonReset = new JButton("Reset Form");
        buttonHapus = new JButton("Hapus Data");

        JPanel panelButton = new JPanel(
            new FlowLayout(FlowLayout.CENTER)
        );

        panelButton.add(buttonTambah);
        panelButton.add(buttonReset);
        panelButton.add(buttonHapus);

        panelForm.add(panelButton);

        // Mendaftarkan ActionListener
        buttonTambah.addActionListener(this);
        buttonReset.addActionListener(this);
        buttonHapus.addActionListener(this);

        // =====================================
        // 5. TABEL DATA MAHASISWA
        // =====================================

        String[] kolom = {
            "NIM",
            "Nama",
            "Program Studi",
            "Jenis Kelamin",
            "Status",
            "Organisasi"
        };

        tableModel = new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableMahasiswa = new JTable(tableModel);

        tableMahasiswa.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTable = new JScrollPane(tableMahasiswa);

        JPanel panelTable = new JPanel(new BorderLayout());

        panelTable.setBorder(
            BorderFactory.createTitledBorder(
                "Daftar Mahasiswa"
            )
        );

        panelTable.add(scrollTable, BorderLayout.CENTER);

        // =====================================
        // 6. MOUSE EVENT
        // =====================================

        tableMahasiswa.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent event) {

                int baris = tableMahasiswa.getSelectedRow();

                if (baris >= 0) {

                    String nama = tableModel.getValueAt(
                        baris, 1
                    ).toString();

                    labelStatus.setText(
                        "Mahasiswa dipilih: " + nama
                    );

                    // Klik dua kali untuk menampilkan detail
                    if (event.getClickCount() == 2) {

                        JOptionPane.showMessageDialog(
                            frame,
                            "NIM: " + tableModel.getValueAt(baris, 0)
                            + "\nNama: " + nama
                            + "\nProgram Studi: "
                            + tableModel.getValueAt(baris, 2)
                            + "\nJenis Kelamin: "
                            + tableModel.getValueAt(baris, 3)
                            + "\nStatus: "
                            + tableModel.getValueAt(baris, 4)
                            + "\nOrganisasi: "
                            + tableModel.getValueAt(baris, 5),
                            "Detail Mahasiswa",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });

        // =====================================
        // 7. STATUS BAR
        // =====================================

        labelStatus = new JLabel(
            "Siap digunakan | Tekan F1 untuk bantuan"
        );

        labelStatus.setBorder(
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        );

        // =====================================
        // 8. KEYBOARD EVENT
        // =====================================

        frame.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent event) {

                switch (event.getKeyCode()) {

                    case KeyEvent.VK_F1:

                        JOptionPane.showMessageDialog(
                            frame,
                            "SHORTCUT KEYBOARD\n\n"
                            + "F1 : Menampilkan bantuan\n"
                            + "F2 : Fokus ke input NIM\n"
                            + "F5 : Reset form\n"
                            + "DELETE : Hapus data terpilih\n"
                            + "ESC : Keluar dari aplikasi",
                            "Bantuan Keyboard",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        break;

                    case KeyEvent.VK_F2:
                        fieldNim.requestFocusInWindow();
                        break;

                    case KeyEvent.VK_F5:
                        resetForm();
                        break;

                    case KeyEvent.VK_DELETE:
                        hapusData();
                        break;

                    case KeyEvent.VK_ESCAPE:

                        int pilihan = JOptionPane.showConfirmDialog(
                            frame,
                            "Apakah Anda yakin ingin keluar?",
                            "Konfirmasi Keluar",
                            JOptionPane.YES_NO_OPTION
                        );

                        if (pilihan == JOptionPane.YES_OPTION) {
                            frame.dispose();
                        }

                        break;
                }
            }
        });

        // =====================================
        // 9. MENYUSUN LAYOUT UTAMA
        // =====================================

        JPanel panelContent = new JPanel(
            new GridLayout(1, 2, 10, 10)
        );

        panelContent.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        panelContent.add(panelForm);
        panelContent.add(panelTable);

        frame.add(panelHeader, BorderLayout.NORTH);
        frame.add(panelContent, BorderLayout.CENTER);
        frame.add(labelStatus, BorderLayout.SOUTH);

        // Menampilkan jendela
        frame.setVisible(true);
    }

    // =====================================
    // ACTION EVENT
    // =====================================

    @Override
    public void actionPerformed(ActionEvent event) {

        if (event.getSource() == buttonTambah) {

            tambahData();

        } else if (event.getSource() == buttonReset) {

            resetForm();

        } else if (event.getSource() == buttonHapus) {

            hapusData();
        }
    }

    // =====================================
    // MENAMBAHKAN DATA
    // =====================================

    private void tambahData() {

        String nim = fieldNim.getText().trim();
        String nama = fieldNama.getText().trim();

        if (nim.isEmpty() || nama.isEmpty()) {

            JOptionPane.showMessageDialog(
                frame,
                "NIM dan Nama wajib diisi!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Memeriksa NIM duplikat
        for (int i = 0; i < tableModel.getRowCount(); i++) {

            String nimTersimpan = tableModel.getValueAt(
                i, 0
            ).toString();

            if (nim.equalsIgnoreCase(nimTersimpan)) {

                JOptionPane.showMessageDialog(
                    frame,
                    "NIM sudah terdaftar!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        String prodi = comboProdi.getSelectedItem().toString();

        String gender = radioLaki.isSelected()
            ? "Laki-laki"
            : "Perempuan";

        String status = checkAktif.isSelected()
            ? "Aktif"
            : "Tidak Aktif";

        String organisasi = checkOrganisasi.isSelected()
            ? "Ya"
            : "Tidak";

        String alamat = areaAlamat.getText().trim();

        // Menambahkan data ke tabel
        tableModel.addRow(new Object[] {
            nim,
            nama,
            prodi,
            gender,
            status,
            organisasi
        });

        JOptionPane.showMessageDialog(
            frame,
            "Data mahasiswa berhasil ditambahkan!\n"
            + "Nama: " + nama
            + "\nAlamat: " + alamat,
            "Berhasil",
            JOptionPane.INFORMATION_MESSAGE
        );

        labelStatus.setText(
            "Data berhasil ditambahkan: " + nama
        );

        resetForm();
    }

    // =====================================
    // RESET FORM
    // =====================================

    private void resetForm() {

        fieldNim.setText("");
        fieldNama.setText("");

        comboProdi.setSelectedIndex(0);

        radioLaki.setSelected(true);

        checkAktif.setSelected(true);
        checkOrganisasi.setSelected(false);

        areaAlamat.setText("");

        fieldNim.requestFocusInWindow();

        labelStatus.setText("Form berhasil direset.");
    }

    // =====================================
    // MENGHAPUS DATA
    // =====================================

    private void hapusData() {

        int baris = tableMahasiswa.getSelectedRow();

        if (baris < 0) {

            JOptionPane.showMessageDialog(
                frame,
                "Pilih data mahasiswa yang ingin dihapus!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String nama = tableModel.getValueAt(
            baris, 1
        ).toString();

        int konfirmasi = JOptionPane.showConfirmDialog(
            frame,
            "Hapus data mahasiswa " + nama + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            tableModel.removeRow(baris);

            labelStatus.setText(
                "Data berhasil dihapus: " + nama
            );
        }
    }

    // =====================================
    // MAIN METHOD
    // =====================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new IntegratedSwingDemo();
        });
    }
}
