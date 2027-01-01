package util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import exception.ValidasiException;

// Mengubah data menjadi teks untuk ditampilkan, dan sebaliknya
public final class FormatData {

    public static final Locale INDONESIA = Locale.of("id", "ID");

    private static final DateTimeFormatter TANGGAL =
        DateTimeFormatter.ofPattern("d MMM yyyy", INDONESIA);
    private static final DateTimeFormatter WAKTU =
        DateTimeFormatter.ofPattern("d MMM yyyy, HH.mm", INDONESIA);
    private static final DateTimeFormatter JAM =
        DateTimeFormatter.ofPattern("HH.mm", INDONESIA);

    private FormatData() {
        // Hanya berisi method static, tidak perlu dibuat objeknya
    }

    // ==========================================
    // DATA MENJADI TEKS
    // ==========================================

    // 23250 menjadi Rp23.250
    public static String rupiah(BigDecimal nilai) {
        String tanda = nilai.signum() < 0 ? "-" : "";
        return tanda + "Rp" + angka(nilai.abs(), "#,##0");
    }

    // 2.5 menjadi 2,5 kg
    public static String berat(BigDecimal nilai) {
        return angka(nilai, "#,##0.##") + " kg";
    }

    // Selalu dua desimal, dipakai pada panel timbangan
    public static String beratTimbangan(BigDecimal nilai) {
        return angka(nilai, "#,##0.00");
    }

    private static String angka(BigDecimal nilai, String pola) {
        return new DecimalFormat(pola, new DecimalFormatSymbols(INDONESIA))
            .format(nilai);
    }

    public static String tanggal(LocalDate tanggal) {
        return tanggal.format(TANGGAL);
    }

    public static String waktu(LocalDateTime waktu) {
        return waktu.format(WAKTU);
    }

    public static String jam(LocalTime jam) {
        return jam.format(JAM);
    }

    // Menampilkan tanda - jika datanya kosong
    public static String atauKosong(String teks) {
        return teks == null || teks.isBlank() ? "-" : teks;
    }

    // ==========================================
    // TEKS MENJADI DATA
    // ==========================================

    // Menerima 2,5 maupun 2.5
    public static BigDecimal bacaBerat(String teks) {

        String angka = teks == null ? "" : teks.trim().replace(',', '.');

        if (!angka.matches("\\d{1,6}(\\.\\d{1,2})?")) {
            throw new ValidasiException(
                "Berat harus berupa angka, misalnya 2,5. Maksimal 2 angka desimal."
            );
        }

        return new BigDecimal(angka);
    }

    // Menerima 2500, 2.500, maupun Rp2.500
    public static BigDecimal bacaRupiah(String teks, String namaInput) {

        String angka = teks == null
            ? ""
            : teks.trim().replaceFirst("(?i)^rp\\.?\\s*", "");

        // Titik atau koma yang memisahkan setiap tiga angka adalah ribuan
        if (angka.matches("\\d{1,3}([.,]\\d{3})+")) {
            angka = angka.replaceAll("[.,]", "");
        }

        if (!angka.matches("\\d{1,12}")) {
            throw new ValidasiException(
                namaInput + " harus berupa bilangan bulat, misalnya 2500."
            );
        }

        return new BigDecimal(angka);
    }

    // Menerima 9.00, 09:00, maupun 09.00
    public static LocalTime bacaJam(String teks) {

        String jam = teks == null ? "" : teks.trim().replace('.', ':');

        try {
            return LocalTime.parse(jam, DateTimeFormatter.ofPattern("H:mm"));
        } catch (DateTimeParseException e) {
            throw new ValidasiException("Jam harus ditulis seperti 09.00.");
        }
    }
}
