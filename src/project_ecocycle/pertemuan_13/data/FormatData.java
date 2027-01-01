package project_ecocycle.pertemuan_13.data;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

// Mengubah data menjadi teks untuk ditampilkan, dan sebaliknya
public final class FormatData {

    public static final Locale INDONESIA = Locale.of("id", "ID");

    private static final DateTimeFormatter TANGGAL =
        DateTimeFormatter.ofPattern("d MMM yyyy", INDONESIA);
    private static final DateTimeFormatter JAM =
        DateTimeFormatter.ofPattern("HH.mm", INDONESIA);
    private static final DateTimeFormatter BULAN =
        DateTimeFormatter.ofPattern("MMM yy", INDONESIA);

    private FormatData() {
        // Hanya berisi method static, tidak perlu dibuat objeknya
    }

    // ==========================================
    // DATA MENJADI TEKS
    // ==========================================

    // 23250 menjadi Rp23.250
    public static String rupiah(long nilai) {
        return (nilai < 0 ? "-Rp" : "Rp") + angka(Math.abs(nilai), "#,##0");
    }

    // 2.5 menjadi 2,5 kg
    public static String berat(double nilai) {
        return angka(nilai, "#,##0.##") + " kg";
    }

    // Selalu dua desimal, dipakai pada panel timbangan
    public static String beratTimbangan(double nilai) {
        return angka(nilai, "#,##0.00");
    }

    // Tanpa pemisah ribuan, dipakai untuk mengisi kembali kolom berat
    public static String beratUntukForm(double nilai) {
        return angka(nilai, "0.##");
    }

    private static String angka(double nilai, String pola) {
        return new DecimalFormat(pola, new DecimalFormatSymbols(INDONESIA))
            .format(nilai);
    }

    public static String tanggal(LocalDate tanggal) {
        return tanggal.format(TANGGAL);
    }

    public static String jam(LocalDateTime waktu) {
        return waktu.format(JAM);
    }

    public static String waktu(LocalDateTime waktu) {
        return tanggal(waktu.toLocalDate()) + ", " + jam(waktu);
    }

    public static String bulan(YearMonth bulan) {
        return bulan.format(BULAN);
    }

    // Menampilkan tanda - jika datanya kosong
    public static String atauKosong(String teks) {
        return teks.isEmpty() ? "-" : teks;
    }

    // ==========================================
    // TEKS MENJADI DATA
    // ==========================================

    // Menerima 2,5 maupun 2.5
    public static double bacaBerat(String teks) {

        String angka = teks.trim().replace(',', '.');

        if (!angka.matches("\\d{1,6}(\\.\\d{1,2})?")) {
            throw new IllegalArgumentException(
                "Berat harus berupa angka, misalnya 2,5. Maksimal 2 angka desimal."
            );
        }

        return Double.parseDouble(angka);
    }

    // Menerima 2500, 2.500, maupun Rp2.500
    public static long bacaRupiah(String teks, String namaInput) {

        String angka = teks.trim().replaceFirst("(?i)^rp\\.?\\s*", "");

        // Titik atau koma yang memisahkan setiap tiga angka adalah ribuan
        if (angka.matches("\\d{1,3}([.,]\\d{3})+")) {
            angka = angka.replaceAll("[.,]", "");
        }

        if (!angka.matches("\\d{1,12}")) {
            throw new IllegalArgumentException(
                namaInput + " harus berupa bilangan bulat, misalnya 2500."
            );
        }

        return Long.parseLong(angka);
    }
}
