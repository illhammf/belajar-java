package util;

import java.util.List;
import java.util.Locale;

import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.input.KeyEvent;

// Perlengkapan untuk ComboBox yang isinya berasal dari database
public final class PilihanCombo {

    private static final long JEDA_MILIDETIK = 1000;

    private PilihanCombo() {
    }

    public static <T> void siapkan(ComboBox<T> combo) {
        tampilkanPetunjuk(combo);
        pilihDenganMengetik(combo);
    }

    // Mengganti isi ComboBox dengan data terbaru, lalu memilih data yang sama
    // seperti sebelumnya. Data yang sudah tidak ada menjadi tidak terpilih.
    //
    // Pilihan lama dikosongkan dulu. Jika tidak, ComboBox masih mengingat nomor
    // urut yang lama, sehingga nama yang tampil dapat berbeda dari getValue().
    public static <T> void isi(ComboBox<T> combo, List<T> data, T dipilih) {
        combo.setValue(null);
        combo.getItems().setAll(data);

        int posisi = data.indexOf(dipilih);
        combo.setValue(posisi < 0 ? null : data.get(posisi));
    }

    // ComboBox bawaan tidak menampilkan promptText lagi setelah pilihannya
    // dikosongkan. Cell ini yang menampilkannya kembali.
    private static <T> void tampilkanPetunjuk(ComboBox<T> combo) {
        combo.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(T isi, boolean kosong) {
                super.updateItem(isi, kosong);
                setText(kosong || isi == null
                    ? combo.getPromptText()
                    : isi.toString());
            }
        });
    }

    // Memilih dengan mengetik huruf awalnya, misalnya "si" untuk Siti Aminah.
    // Berguna ketika jumlah nasabah sudah banyak.
    private static <T> void pilihDenganMengetik(ComboBox<T> combo) {

        StringBuilder ketikan = new StringBuilder();
        long[] terakhir = {0};  // Array agar nilainya dapat diubah dari lambda

        combo.addEventHandler(KeyEvent.KEY_TYPED, event -> {

            String huruf = event.getCharacter();

            // Mengabaikan Enter, Tab, Escape, dan spasi di awal
            if (huruf.isEmpty() || Character.isISOControl(huruf.charAt(0))
                    || ketikan.isEmpty() && huruf.isBlank()) {
                return;
            }

            // Jika jeda mengetik terlalu lama, pencarian dimulai dari awal
            long sekarang = System.currentTimeMillis();
            if (sekarang - terakhir[0] > JEDA_MILIDETIK) {
                ketikan.setLength(0);
            }
            terakhir[0] = sekarang;
            ketikan.append(huruf);

            String awalan = ketikan.toString().toLowerCase(Locale.ROOT);

            for (T isi : combo.getItems()) {
                if (isi.toString().toLowerCase(Locale.ROOT).startsWith(awalan)) {
                    combo.setValue(isi);
                    break;
                }
            }
        });
    }
}
