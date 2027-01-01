package project_ecocycle.pertemuan_13.tampilan;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// KeyListener untuk kolom berat dan harga. KeyAdapter dipakai agar cukup
// menulis satu method yang dibutuhkan.
class HanyaAngka extends KeyAdapter {

    // consume() membatalkan tombol sehingga hurufnya tidak masuk ke kolom.
    // Teks yang ditempel (paste) tetap diperiksa lagi ketika disimpan.
    @Override
    public void keyTyped(KeyEvent event) {

        char huruf = event.getKeyChar();

        if (!Character.isISOControl(huruf) && "0123456789.,".indexOf(huruf) < 0) {
            event.consume();
        }
    }
}
