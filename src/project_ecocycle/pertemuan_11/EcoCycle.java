package project_ecocycle.pertemuan_11;

import java.util.ArrayList;
import java.util.Scanner;

public class EcoCycle {

    private static final Scanner input = new Scanner(System.in);

    private static final ArrayList<SetoranSampah> daftarSetoran =
            new ArrayList<>();

    public static void main(String[] args) {
        jalankanAplikasi();
    }

    static void jalankanAplikasi() {

        int pilihan;

        do {
            tampilkanJudul();
            tampilkanMenu();

            pilihan = bacaInteger("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahSetoran();
                    break;

                case 2:
                    tampilkanSemuaSetoran();
                    break;

                case 3:
                    prosesSemuaDaurUlang();
                    break;

                case 4:
                    tampilkanRingkasan();
                    break;

                case 5:
                    System.out.println(
                            "\nTerima kasih telah menggunakan EcoCycle!"
                    );
                    break;

                default:
                    System.out.println("\nPilihan tidak valid!");
            }

            if (pilihan != 5) {
                System.out.println("\nTekan Enter untuk melanjutkan...");
                input.nextLine();
            }

        } while (pilihan != 5);

        input.close();
    }

    static void tampilkanJudul() {
        System.out.println("\n====================================");
        System.out.println("       EcoCycle - Bank Sampah");
        System.out.println("          Pertemuan 11");
        System.out.println("====================================");
    }

    static void tampilkanMenu() {
        System.out.println("\n========== MENU UTAMA ==========");
        System.out.println("1. Tambah Setoran");
        System.out.println("2. Lihat Semua Setoran");
        System.out.println("3. Proses Daur Ulang");
        System.out.println("4. Ringkasan Setoran");
        System.out.println("5. Keluar");
        System.out.println("================================");
    }

    static void tambahSetoran() {

        try {
            System.out.println("\n====== TAMBAH SETORAN ======");
            System.out.println("1. Sampah Kertas");
            System.out.println("2. Sampah Plastik");
            System.out.println("3. Botol PET");

            int jenis = bacaInteger("Pilih jenis setoran: ");

            if (jenis < 1 || jenis > 3) {
                throw new IllegalArgumentException(
                        "Jenis setoran tidak tersedia."
                );
            }

            System.out.print("Nama Nasabah: ");
            String nama = input.nextLine();

            double berat = bacaDouble("Berat Sampah (kg): ");
            double harga = bacaDouble("Harga per Kg (Rp): ");

            SetoranSampah setoran = buatSetoran(
                    jenis, nama, berat, harga
            );

            daftarSetoran.add(setoran);

            System.out.println("\nSetoran berhasil ditambahkan!");
            System.out.println(
                    "Nilai Setoran: Rp" +
                    formatRupiah(setoran.hitungNilaiSetoran())
            );

        } catch (IllegalArgumentException e) {

            System.out.println("\nGagal menambahkan setoran!");
            System.out.println("Penyebab: " + e.getMessage());

        } finally {

            System.out.println("\n--- Proses penambahan setoran selesai ---");
        }
    }

    static SetoranSampah buatSetoran(
            int jenis,
            String nama,
            double berat,
            double harga
    ) throws IllegalArgumentException { // menunjukkan bahwa method tersebut dapat menghasilkan IllegalArgumentException. Exception itu kemudian ditangani oleh try-catch pada tambahSetoran().

        switch (jenis) {

            case 1:
                System.out.print("Jenis Kertas: ");
                String jenisKertas = input.nextLine();

                return new SetoranKertas(
                        nama, berat, harga, jenisKertas
                );

            case 2:
                System.out.print("Jenis Plastik: ");
                String jenisPlastik = input.nextLine();

                return new SetoranPlastik(
                        nama, berat, harga, jenisPlastik
                );

            case 3:
                System.out.print("Kode Resin: ");
                String kodeResin = input.nextLine();

                return new SetoranBotolPET(
                        nama, berat, harga, kodeResin
                );

            default:
                throw new IllegalArgumentException(
                        "Jenis setoran tidak dikenal."
                );
        }
    }

    static void tampilkanSemuaSetoran() {

        System.out.println("\n====== DAFTAR SETORAN ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada data setoran.");
            return;
        }

        for (int i = 0; i < daftarSetoran.size(); i++) {

            System.out.println("\nSetoran ke-" + (i + 1));
            tampilkanSetoran(daftarSetoran.get(i));
        }
    }

    static void tampilkanSetoran(SetoranSampah setoran) {
        setoran.tampilkanInformasi();
    }

    static void prosesSemuaDaurUlang() {

        System.out.println("\n====== PROSES DAUR ULANG ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada setoran untuk diproses.");
            return;
        }

        for (SetoranSampah setoran : daftarSetoran) {

            if (setoran instanceof DapatDidaurUlang material) {

                System.out.println(
                        "\nNasabah: " + setoran.getNamaNasabah()
                );

                material.prosesDaurUlang();
            }
        }
    }

    static void tampilkanRingkasan() {

        System.out.println("\n====== RINGKASAN SETORAN ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        double totalSetoran = 0;

        for (SetoranSampah setoran : daftarSetoran) {
            totalSetoran += setoran.hitungNilaiSetoran();
        }

        System.out.println(
                "Jumlah Transaksi : " + daftarSetoran.size()
        );

        System.out.println(
                "Total Nilai      : Rp" +
                formatRupiah(totalSetoran)
        );
    }

    static int bacaInteger(String pesan) {

        while (true) {
            try {
                System.out.print(pesan);

                return Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus berupa bilangan bulat!"
                );
            }
        }
    }

    static double bacaDouble(String pesan) {

        while (true) {
            try {
                System.out.print(pesan);

                double nilai = Double.parseDouble(
                        input.nextLine().trim().replace(',', '.')
                );

                if (!Double.isFinite(nilai)) {
                    throw new NumberFormatException(
                            "Nilai harus berupa angka yang terbatas."
                    );
                }

                return nilai;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus berupa angka yang valid!"
                );
            }
        }
    }

    static String formatRupiah(double nilai) {
        return String.format("%,.0f", nilai).replace(',', '.');
    }
}
