package util;

import java.math.BigDecimal;
import java.util.Collection;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.RingkasanKategori;

// Grafik batang mendatar yang membandingkan berat setiap kategori.
// Dipakai di halaman Beranda dan Laporan.
public final class GrafikKategori {

    private GrafikKategori() {
    }

    public static void isi(VBox wadah, Collection<RingkasanKategori> data) {

        // Batang terpanjang mewakili kategori yang paling berat
        double terberat = data.stream()
            .map(RingkasanKategori::totalBerat)
            .mapToDouble(BigDecimal::doubleValue)
            .max().orElse(0);

        wadah.getChildren().clear();

        for (RingkasanKategori item : data) {
            double proporsi = terberat == 0
                ? 0
                : item.totalBerat().doubleValue() / terberat;

            wadah.getChildren().add(buatBaris(item, proporsi));
        }
    }

    private static VBox buatBaris(RingkasanKategori item, double proporsi) {

        Label nama = new Label(item.kategori().toString());
        nama.setGraphic(KolomTabel.kotakWarna(item.kategori()));

        Region pemisah = new Region();
        HBox.setHgrow(pemisah, Priority.ALWAYS);

        Label berat = new Label(FormatData.berat(item.totalBerat()));
        berat.getStyleClass().add("teks-tebal");

        Region batang = new Region();
        batang.getStyleClass().addAll(
            "batang", "warna-" + KolomTabel.namaCss(item.kategori())
        );

        StackPane jalur = new StackPane(batang);
        jalur.getStyleClass().add("jalur-batang");
        jalur.setAlignment(Pos.CENTER_LEFT);

        // Lebar batang mengikuti lebar jalurnya ketika jendela diubah ukurannya
        batang.maxWidthProperty().bind(jalur.widthProperty().multiply(proporsi));

        VBox baris = new VBox(6, new HBox(8, nama, pemisah, berat), jalur);

        Tooltip.install(baris, new Tooltip(
            item.kategori() + ": " + item.jumlahSetoran() + " setoran, "
            + FormatData.berat(item.totalBerat()) + ", "
            + FormatData.rupiah(item.totalNilai())
        ));

        return baris;
    }
}
