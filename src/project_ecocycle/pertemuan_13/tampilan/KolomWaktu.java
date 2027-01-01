package project_ecocycle.pertemuan_13.tampilan;

import java.awt.Dimension;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

// JSpinner untuk mengisi tanggal atau jam. Nilainya dapat diketik maupun
// diubah dengan tombol panah.
class KolomWaktu extends JSpinner {

    private final String nama;
    private final String contoh;

    private KolomWaktu(String nama, String pola, String contoh) {

        super(new SpinnerDateModel());
        this.nama = nama;
        this.contoh = contoh;

        DateEditor editor = new DateEditor(this, pola);
        editor.getFormat().setLenient(false);  // 31/02/2026 dianggap salah
        setEditor(editor);

        // COMMIT mempertahankan teks yang salah agar dapat diperbaiki.
        // Bawaannya mengembalikan nilai lama tanpa memberi tahu pengguna.
        editor.getTextField().setFocusLostBehavior(JFormattedTextField.COMMIT);
        editor.getTextField().setOpaque(false);
        editor.setOpaque(false);

        setPreferredSize(new Dimension(130, getPreferredSize().height));
    }

    static KolomWaktu tanggal() {
        return new KolomWaktu("Tanggal", "dd/MM/yyyy", "31/12/2026");
    }

    static KolomWaktu jam() {
        return new KolomWaktu("Jam", "HH.mm", "09.00");
    }

    JFormattedTextField ambilKolom() {
        return ((DateEditor) getEditor()).getTextField();
    }

    // SpinnerDateModel memakai Date, sedangkan data EcoCycle memakai
    // LocalDateTime. Kedua method ini mengubah yang satu menjadi yang lain.
    void atur(LocalDateTime waktu) {
        Date nilai = Date.from(waktu.atZone(ZoneId.systemDefault()).toInstant());
        setValue(nilai);
        ambilKolom().setValue(nilai);  // Menghapus teks salah yang belum disimpan
    }

    LocalDateTime ambil() {

        try {
            commitEdit();
        } catch (ParseException e) {
            throw new IllegalArgumentException(
                nama + " harus ditulis seperti " + contoh + "."
            );
        }

        return LocalDateTime.ofInstant(
            ((Date) getValue()).toInstant(), ZoneId.systemDefault()
        );
    }
}
