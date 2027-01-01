package project_ecocycle.pertemuan_13.tampilan;

import java.awt.BorderLayout;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

import project_ecocycle.pertemuan_13.data.FormatData;
import project_ecocycle.pertemuan_13.gaya.Gaya;
import project_ecocycle.pertemuan_13.model.Nasabah;
import project_ecocycle.pertemuan_13.model.Penjemputan;
import project_ecocycle.pertemuan_13.model.StatusPenjemputan;

// Menjadwalkan petugas ke alamat nasabah
class HalamanPenjemputan extends Halaman {

    private static final String SEMUA = "Semua status";

    private final PanelForm form = new PanelForm("Jadwalkan penjemputan");
    private final JComboBox<Nasabah> comboNasabah =
        Gaya.denganPetunjuk(new JComboBox<>(), "Pilih nasabah");
    private final KolomWaktu pilihTanggal = KolomWaktu.tanggal();
    private final KolomWaktu pilihJam = KolomWaktu.jam();
    private final JTextField kolomAlamat =
        Gaya.denganPetunjuk(new JTextField(), "Terisi dari data nasabah");
    private final JTextField kolomCatatan =
        Gaya.denganPetunjuk(new JTextField(), "Contoh: Kardus dua ikat");
    private final JButton tombolSimpan = Gaya.tombolUtama("Simpan jadwal");
    private final JButton tombolBatal = new JButton("Bersihkan");

    private final JComboBox<String> comboStatus = new JComboBox<>();
    private final JLabel labelRingkasan = Gaya.label("");
    private final JButton tombolSelesai = new JButton("Tandai selesai");
    private final JButton tombolUbah = new JButton("Ubah");
    private final JButton tombolBatalkan = Gaya.tombolBahaya("Batalkan");

    private final Tabel<Penjemputan> tabel = new Tabel<>(
        "Belum ada penjemputan.",
        List.of(
            new Kolom<Penjemputan>(
                "Jadwal", 110, p -> FormatData.tanggal(p.getJadwal().toLocalDate()))
                .barisKedua(p -> "pukul " + FormatData.jam(p.getJadwal()))
                .urutkan(Comparator.comparing(Penjemputan::getJadwal))
                .tetap(),
            new Kolom<Penjemputan>(
                "Nasabah dan alamat", 190, p -> p.getNasabah().getNama())
                .barisKedua(Penjemputan::getAlamat),
            new Kolom<>(
                "Catatan", 160, p -> FormatData.atauKosong(p.getCatatan())),
            new Kolom<Penjemputan>("Status", 114, p -> p.getStatus().toString())
                .sebagaiLencana()
        )
    );

    private transient Penjemputan sedangDiubah;  // null berarti jadwal baru

    HalamanPenjemputan(JendelaUtama jendela) {

        super(jendela, "Penjemputan", "Jadwal petugas ke alamat nasabah");

        siapkanForm();
        siapkanTabel();

        add(kolomKiri(form), BorderLayout.WEST);
        add(panelTabel(
            Susun.kiriKanan(labelRingkasan, comboStatus),
            tabel,
            Susun.kiriKanan(
                Gaya.label(""),
                Susun.mendatar(10, tombolSelesai, tombolUbah, tombolBatalkan)
            )
        ), BorderLayout.CENTER);

        setTombolBawaan(tombolSimpan);
        bersihkanForm();
    }

    private void siapkanForm() {

        form.tambah("Nasabah", comboNasabah);
        form.tambahBerdampingan("Tanggal", pilihTanggal, "Jam", pilihJam);
        form.tambah("Alamat penjemputan", kolomAlamat);
        form.tambah("Catatan (boleh kosong)", kolomCatatan);
        form.tambahTombol(tombolSimpan, tombolBatal);

        // Alamat nasabah otomatis disalin, tetapi tetap dapat diganti
        comboNasabah.addActionListener(event -> {
            Nasabah nasabah = ambilPilihan(comboNasabah);

            if (nasabah != null) {
                kolomAlamat.setText(nasabah.getAlamat());
            }
        });

        tombolSimpan.addActionListener(event -> simpanJadwal());
        tombolBatal.addActionListener(event -> bersihkanForm());
    }

    private void siapkanTabel() {

        comboStatus.addItem(SEMUA);
        for (StatusPenjemputan status : StatusPenjemputan.values()) {
            comboStatus.addItem(status.toString());
        }
        comboStatus.addActionListener(event -> saring());

        tabel.saatDipilih(this::aturTombol);
        tabel.saatDibuka(this::ubahJadwal);

        tombolSelesai.addActionListener(event -> selesaikanJadwal());
        tombolUbah.addActionListener(event -> ubahJadwal());
        tombolBatalkan.addActionListener(event -> batalkanJadwal());
        aturTombol();
    }

    // Jadwal yang sudah selesai atau dibatalkan tidak dapat diubah lagi
    private void aturTombol() {
        Penjemputan jadwal = tabel.ambilTerpilih();
        boolean dapatDiubah = jadwal != null && jadwal.isDijadwalkan();
        tombolSelesai.setEnabled(dapatDiubah);
        tombolUbah.setEnabled(dapatDiubah);
        tombolBatalkan.setEnabled(dapatDiubah);
    }

    // ==========================================
    // MEMUAT DATA
    // ==========================================

    @Override
    void muatData() {
        isiPilihan(comboNasabah, bank.ambilNasabah(), ambilPilihan(comboNasabah));
        tabel.isi(bank.ambilPenjemputan());
        perbaruiRingkasan();
    }

    private void saring() {
        Object status = comboStatus.getSelectedItem();
        tabel.saring(jadwal ->
            status.equals(SEMUA) || status.equals(jadwal.getStatus().toString())
        );
        perbaruiRingkasan();
    }

    private void perbaruiRingkasan() {

        List<Penjemputan> tampil = tabel.ambilTampil();
        long terlambat = tampil.stream().filter(Penjemputan::isTerlambat).count();

        labelRingkasan.setText(
            tampil.size() + " penjemputan"
            + (terlambat == 0 ? "" : ", " + terlambat + " melewati jadwal")
        );
    }

    // ==========================================
    // TOMBOL
    // ==========================================

    private void simpanJadwal() {
        coba(form, () -> {

            Nasabah nasabah = ambilPilihan(comboNasabah);

            if (nasabah == null) {
                throw new IllegalArgumentException("Pilih nasabah terlebih dahulu.");
            }

            // Tanggal dan jam diisi terpisah, lalu digabung menjadi satu waktu
            LocalDateTime jadwal = LocalDateTime.of(
                pilihTanggal.ambil().toLocalDate(), pilihJam.ambil().toLocalTime()
            );
            boolean jadwalBaru = sedangDiubah == null;

            if (jadwalBaru) {
                bank.tambahPenjemputan(
                    nasabah, jadwal, kolomAlamat.getText(), kolomCatatan.getText());
            } else {
                bank.ubahPenjemputan(
                    sedangDiubah, nasabah, jadwal,
                    kolomAlamat.getText(), kolomCatatan.getText());
            }

            jendela.beriTahu(
                "Penjemputan " + nasabah.getNama() + " pada "
                + FormatData.tanggal(jadwal.toLocalDate())
                + (jadwalBaru ? " dijadwalkan." : " diubah.")
            );
            bersihkanForm();
            muatData();
        });
    }

    private void ubahJadwal() {

        Penjemputan jadwal = tabel.ambilTerpilih();

        // Klik dua kali juga sampai ke sini walaupun tombol Ubah nonaktif
        if (!jadwal.isDijadwalkan()) {
            return;
        }

        sedangDiubah = jadwal;

        form.aturJudul("Ubah jadwal");
        tombolSimpan.setText("Simpan perubahan");
        tombolBatal.setText("Batal ubah");

        comboNasabah.setSelectedItem(jadwal.getNasabah());
        pilihTanggal.atur(jadwal.getJadwal());
        pilihJam.atur(jadwal.getJadwal());
        kolomAlamat.setText(jadwal.getAlamat());
        kolomCatatan.setText(jadwal.getCatatan());

        form.aturPesan("");
        pilihTanggal.ambilKolom().requestFocusInWindow();
    }

    private void selesaikanJadwal() {
        Penjemputan jadwal = tabel.ambilTerpilih();
        gantiStatus(
            jadwal, () -> bank.selesaikanPenjemputan(jadwal), " selesai.");
    }

    private void batalkanJadwal() {

        Penjemputan jadwal = tabel.ambilTerpilih();

        boolean setuju = jendela.konfirmasi(
            "Batalkan penjemputan " + jadwal.getNasabah().getNama() + "?",
            "Jadwal " + FormatData.tanggal(jadwal.getJadwal().toLocalDate())
                + " pukul " + FormatData.jam(jadwal.getJadwal())
                + " tetap tercatat dengan status Dibatalkan.",
            "Batalkan penjemputan"
        );

        if (setuju) {
            gantiStatus(
                jadwal, () -> bank.batalkanPenjemputan(jadwal), " dibatalkan.");
        }
    }

    private void gantiStatus(Penjemputan jadwal, Runnable perintah, String akhiran) {

        if (!coba(null, perintah)) {
            return;
        }

        jendela.beriTahu("Penjemputan " + jadwal.getNasabah().getNama() + akhiran);

        if (jadwal == sedangDiubah) {
            bersihkanForm();
        }

        muatData();
    }

    private void bersihkanForm() {

        sedangDiubah = null;

        form.aturJudul("Jadwalkan penjemputan");
        tombolSimpan.setText("Simpan jadwal");
        tombolBatal.setText("Bersihkan");

        // Nilai awal: besok pukul 09.00
        LocalDateTime besok = LocalDate.now().plusDays(1).atTime(9, 0);
        comboNasabah.setSelectedItem(null);
        pilihTanggal.atur(besok);
        pilihJam.atur(besok);
        kolomAlamat.setText("");
        kolomCatatan.setText("");

        form.aturPesan("");
    }
}
