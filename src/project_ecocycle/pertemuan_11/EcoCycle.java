package project_ecocycle.pertemuan_11;

import java.util.ArrayList;
import java.util.Scanner;

public class EcoCycle {

    private static final Scanner input = new Scanner(System.in);

    // ArrayList menggunakan superclass sebagai tipe referensi.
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

            System.out.print("Pilih menu: ");
            pilihan = bacaInteger();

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
                    System.out.println("\nTerima kasih telah menggunakan EcoCycle!");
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
        System.out.println("          Pertemuan 10");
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

        System.out.println("\n====== TAMBAH SETORAN ======");
        System.out.println("1. Sampah Kertas");
        System.out.println("2. Sampah Plastik");
        System.out.println("3. Botol PET");

        System.out.print("Pilih jenis setoran: ");
        int jenis = bacaInteger();

        if (jenis < 1 || jenis > 3) {
            System.out.println("Jenis setoran tidak tersedia!");
            return;
        }

        System.out.print("Nama Nasabah: ");
        String nama = input.nextLine();

        if (nama.isBlank()) {
            System.out.println("Nama nasabah tidak boleh kosong!");
            return;
        }

        System.out.print("Berat Sampah (kg): ");
        double berat = bacaDouble();

        if (berat <= 0) {
            System.out.println("Berat harus lebih dari 0!");
            return;
        }

        System.out.print("Harga per Kg (Rp): ");
        double harga = bacaDouble();

        if (harga < 0) {
            System.out.println("Harga tidak boleh negatif!");
            return;
        }

        SetoranSampah setoran;

        switch (jenis) {

            case 1:
                System.out.print("Jenis Kertas: ");
                String jenisKertas = input.nextLine();

                if (jenisKertas.isBlank()) {
                    System.out.println("Jenis kertas tidak boleh kosong!");
                    return;
                }

                setoran = new SetoranKertas(
                        nama, berat, harga, jenisKertas
                );
                break;

            case 2:
                System.out.print("Jenis Plastik: ");
                String jenisPlastik = input.nextLine();

                if (jenisPlastik.isBlank()) {
                    System.out.println("Jenis plastik tidak boleh kosong!");
                    return;
                }

                setoran = new SetoranPlastik(
                        nama, berat, harga, jenisPlastik
                );
                break;

            case 3:
                System.out.print("Kode Resin: ");
                String kodeResin = input.nextLine();

                if (kodeResin.isBlank()) {
                    System.out.println("Kode resin tidak boleh kosong!");
                    return;
                }

                setoran = new SetoranBotolPET(
                        nama, berat, harga, kodeResin
                );
                break;

            default:
                return;
        }

        // Menyimpan berbagai subclass melalui referensi superclass.
        daftarSetoran.add(setoran);

        System.out.println("\nSetoran berhasil ditambahkan!");
        System.out.println("Nilai Setoran: Rp" +
                formatRupiah(setoran.hitungNilaiSetoran()));
    }

    static void tampilkanSemuaSetoran() {

        System.out.println("\n====== DAFTAR SETORAN ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada data setoran.");
            return;
        }

        for (int i = 0; i < daftarSetoran.size(); i++) {

            System.out.println("\nSetoran ke-" + (i + 1));

            // Runtime Polymorphism:
            // method mengikuti objek subclass sebenarnya.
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

            // Memeriksa apakah objek mendukung interface daur ulang.
            if (setoran instanceof DapatDidaurUlang material) {

                System.out.println("\nNasabah: " +
                        setoran.getNamaNasabah());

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

        System.out.println("Jumlah Transaksi : " + daftarSetoran.size());
        System.out.println("Total Nilai      : Rp" +
                formatRupiah(totalSetoran));
    }

    static int bacaInteger() {
        while (true) {
            try {
                int nilai = Integer.parseInt(input.nextLine());
                return nilai;
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka yang valid: ");
            }
        }
    }

    static double bacaDouble() {
        while (true) {
            try {
                double nilai = Double.parseDouble(
                        input.nextLine().replace(',', '.')
                );

                if (Double.isFinite(nilai)) {
                    return nilai;
                }

                System.out.print("Masukkan angka yang valid: ");

            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka yang valid: ");
            }
        }
    }

    static String formatRupiah(double nilai) {
        return String.format("%,.0f", nilai).replace(',', '.');
    }
}

