package util;

import javafx.scene.Parent;

// Mengatur mode terang dan gelap untuk jendela utama maupun dialog
public final class Tema {

    private static final String KELAS_GELAP = "gelap";
    private static final String CSS =
        Tema.class.getResource("/css/ecocycle.css").toExternalForm();

    private static boolean gelap;

    private Tema() {
    }

    public static boolean isGelap() {
        return gelap;
    }

    public static void setGelap(boolean nilai) {
        gelap = nilai;
    }

    // CSS hanya perlu dipasang sekali. Mode gelap menambah style class
    // "gelap" yang mengganti nilai variabel warna di ecocycle.css.
    public static void terapkan(Parent akar) {

        if (!akar.getStylesheets().contains(CSS)) {
            akar.getStylesheets().add(CSS);
        }

        akar.getStyleClass().remove(KELAS_GELAP);

        if (gelap) {
            akar.getStyleClass().add(KELAS_GELAP);
        }
    }
}
