package project_ecocycle.pertemuan_13.tampilan;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.JTextComponent;

// Menjalankan sebuah aksi setiap kali isi kolom berubah. DocumentListener
// memiliki tiga method, padahal semuanya memerlukan aksi yang sama.
record PengamatTeks(Runnable aksi) implements DocumentListener {

    static void pasang(JTextComponent kolom, Runnable aksi) {
        kolom.getDocument().addDocumentListener(new PengamatTeks(aksi));
    }

    @Override
    public void insertUpdate(DocumentEvent event) {
        aksi.run();
    }

    @Override
    public void removeUpdate(DocumentEvent event) {
        aksi.run();
    }

    @Override
    public void changedUpdate(DocumentEvent event) {
        aksi.run();
    }
}
