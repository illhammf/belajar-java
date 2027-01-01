package util;

import java.util.Comparator;
import java.util.Locale;
import java.util.function.Function;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import model.KategoriSampah;

// Mengatur isi kolom TableView, dipakai bersama oleh semua halaman.
// S adalah tipe data baris, T adalah tipe data kolom.
public final class KolomTabel {

    private KolomTabel() {
    }

    public static <S> void teks(TableColumn<S, String> kolom,
                                Function<S, String> ambil) {
        kolom.setCellValueFactory(
            data -> new ReadOnlyObjectWrapper<>(ambil.apply(data.getValue()))
        );
    }

    // Angka dan tanggal. Nilai aslinya tetap disimpan di kolom, sehingga
    // pengurutan memakai angkanya, bukan teks seperti "Rp5.000".
    public static <S, T> void nilai(TableColumn<S, T> kolom,
                                    Function<S, T> ambil,
                                    Function<T, String> format) {

        kolom.setCellValueFactory(
            data -> new ReadOnlyObjectWrapper<>(ambil.apply(data.getValue()))
        );

        kolom.setCellFactory(k -> new TableCell<>() {
            @Override
            protected void updateItem(T isi, boolean kosong) {
                super.updateItem(isi, kosong);
                setText(kosong || isi == null ? null : format.apply(isi));
            }
        });
    }

    // Sama seperti nilai(), tetapi rata kanan agar angkanya mudah dibandingkan
    public static <S, T> void angka(TableColumn<S, T> kolom,
                                    Function<S, T> ambil,
                                    Function<T, String> format) {
        nilai(kolom, ambil, format);
        kolom.getStyleClass().add("kolom-angka");
    }

    public static <S> void duaBaris(TableColumn<S, S> kolom,
                                    Function<S, String> utama,
                                    Function<S, String> keterangan) {
        duaBaris(kolom, utama, keterangan, baris -> null);
    }

    // Dua baris teks dalam satu sel: teks utama di atas dan keterangan di
    // bawahnya, sehingga tabel tidak memerlukan terlalu banyak kolom.
    // Kolom ini menyimpan objek barisnya dan diurutkan menurut teks utamanya.
    public static <S> void duaBaris(TableColumn<S, S> kolom,
                                    Function<S, String> utama,
                                    Function<S, String> keterangan,
                                    Function<S, KategoriSampah> kategori) {

        kolom.setCellValueFactory(
            data -> new ReadOnlyObjectWrapper<>(data.getValue())
        );
        kolom.setComparator(
            Comparator.comparing(utama, String.CASE_INSENSITIVE_ORDER)
        );

        kolom.setCellFactory(k -> new TableCell<>() {

            // Label dibuat satu kali per sel, lalu hanya teksnya yang diganti
            private final Label atas = new Label();
            private final Label bawah = new Label();
            private final VBox isiSel = new VBox(atas, bawah);

            // Teks lengkapnya muncul ketika kursor diarahkan ke sel
            private final Tooltip lengkap = new Tooltip();

            {
                bawah.getStyleClass().add("teks-kecil");
            }

            @Override
            protected void updateItem(S baris, boolean kosong) {
                super.updateItem(baris, kosong);

                if (kosong || baris == null) {
                    setGraphic(null);
                    setTooltip(null);
                    return;
                }

                KategoriSampah warna = kategori.apply(baris);
                atas.setText(utama.apply(baris));
                bawah.setText(keterangan.apply(baris));
                bawah.setGraphic(warna == null ? null : kotakWarna(warna));
                setGraphic(isiSel);

                lengkap.setText(atas.getText() + "\n" + bawah.getText());
                setTooltip(lengkap);
            }
        });
    }

    // Kategori ditampilkan dengan kotak warna materialnya
    public static <S> void kategori(TableColumn<S, KategoriSampah> kolom,
                                    Function<S, KategoriSampah> ambil) {

        kolom.setCellValueFactory(
            data -> new ReadOnlyObjectWrapper<>(ambil.apply(data.getValue()))
        );

        kolom.setCellFactory(k -> new TableCell<>() {
            @Override
            protected void updateItem(KategoriSampah isi, boolean kosong) {
                super.updateItem(isi, kosong);
                setText(kosong || isi == null ? null : isi.toString());
                setGraphic(kosong || isi == null ? null : kotakWarna(isi));
            }
        });
    }

    // Status ditampilkan sebagai label berwarna, misalnya .status-menunggu
    public static <S, T extends Enum<T>> void status(TableColumn<S, T> kolom,
                                                     Function<S, T> ambil) {

        kolom.setCellValueFactory(
            data -> new ReadOnlyObjectWrapper<>(ambil.apply(data.getValue()))
        );

        kolom.setCellFactory(k -> new TableCell<>() {
            @Override
            protected void updateItem(T isi, boolean kosong) {
                super.updateItem(isi, kosong);
                setGraphic(kosong || isi == null ? null : labelStatus(isi));
            }
        });
    }

    public static Label labelStatus(Enum<?> status) {
        Label label = new Label(status.toString());
        label.getStyleClass().addAll("status", "status-" + namaCss(status));
        return label;
    }

    public static Region kotakWarna(KategoriSampah kategori) {
        Region kotak = new Region();
        kotak.getStyleClass().addAll("kotak-warna", "warna-" + namaCss(kategori));
        return kotak;
    }

    // BOTOL_PET menjadi botol-pet
    public static String namaCss(Enum<?> nilai) {
        return nilai.name().toLowerCase(Locale.ROOT).replace('_', '-');
    }
}
