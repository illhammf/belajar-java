package project_ecocycle.pertemuan_12;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class EcoCycle {

    private static final Scanner input = new Scanner(System.in);

    // Menyimpan seluruh transaksi setoran.
    private static final ArrayList<SetoranSampah> daftarSetoran =
            new ArrayList<>();

    // Menyimpan nama nasabah tanpa duplikasi.
    private static final Set<String> daftarNasabah =
            new HashSet<>();

    // Antrean setoran yang belum diproses.
    private static final Queue<SetoranSampah> antreanDaurUlang =
            new LinkedList<>();

    // Menyimpan riwayat setoran terbaru.
    private static final Deque<SetoranSampah> riwayatSetoran =
            new ArrayDeque<>();

    // Menyimpan total nilai setoran berdasarkan jenis sampah.
    private static final Map<String, Double> ringkasanNilai =
            new HashMap<>();

    // Menyimpan jumlah transaksi berdasarkan jenis sampah.
    private static final Map<String, Integer> ringkasanJumlah =
            new HashMap<>();

    public static void main(String[] args) {
        jalankanAplikasi(); // Memulai aplikasi EcoCycle.
    }

    // Fungsi utama untuk menjalankan aplikasi EcoCycle.
    static void jalankanAplikasi() {

        int pilihan;

        do { // Looping menu utama hingga pengguna memilih keluar.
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
                    prosesAntreanDaurUlang();
                    break;

                case 4:
                    tampilkanRingkasan();
                    break;

                case 5:
                    tampilkanDaftarNasabah();
                    break;

                case 6:
                    tampilkanRiwayatSetoran();
                    break;

                case 7:
                    System.out.println(
                            "\nTerima kasih telah menggunakan EcoCycle!"
                    );
                    break;

                default:
                    System.out.println("\nPilihan tidak valid!");
            }

            if (pilihan != 7) { // Jika bukan keluar, tunggu pengguna menekan Enter sebelum kembali ke menu.
                System.out.println("\nTekan Enter untuk melanjutkan...");
                input.nextLine();
            }

        } while (pilihan != 7);

        input.close();
    }

    static void tampilkanJudul() {
        System.out.println("\n====================================");
        System.out.println("       EcoCycle - Bank Sampah");
        System.out.println("          Pertemuan 12");
        System.out.println("====================================");
    }

    static void tampilkanMenu() {
        System.out.println("\n========== MENU UTAMA ==========");
        System.out.println("1. Tambah Setoran");
        System.out.println("2. Lihat Semua Setoran");
        System.out.println("3. Proses Antrean Daur Ulang");
        System.out.println("4. Ringkasan Setoran");
        System.out.println("5. Daftar Nasabah");
        System.out.println("6. Riwayat Setoran Terbaru");
        System.out.println("7. Keluar");
        System.out.println("================================");
    }

    // ==========================================
    // TAMBAH SETORAN
    // ==========================================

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

            // Menyimpan transaksi ke ArrayList.
            daftarSetoran.add(setoran);

            // Menambahkan nama ke HashSet.
            daftarNasabah.add(setoran.getNamaNasabah());

            // Menambahkan transaksi ke antrean Queue.
            antreanDaurUlang.offer(setoran);

            // Menambahkan transaksi terbaru ke Deque.
            riwayatSetoran.addFirst(setoran);

            // Memperbarui ringkasan Map.
            String kategori = tentukanKategori(setoran);

            ringkasanNilai.merge(
                    kategori,
                    setoran.hitungNilaiSetoran(),
                    Double::sum
            );

            ringkasanJumlah.merge(
                    kategori,
                    1,
                    Integer::sum
            );

            System.out.println("\nSetoran berhasil ditambahkan!");
            System.out.println(
                    "Nilai Setoran: Rp" +
                    formatRupiah(setoran.hitungNilaiSetoran())
            );

            System.out.println(
                    "Posisi antrean: " + antreanDaurUlang.size()
            );

        } catch (IllegalArgumentException e) { // Menangkap kesalahan input dan menampilkan pesan error.

            System.out.println("\nGagal menambahkan setoran!");
            System.out.println("Penyebab: " + e.getMessage());

        } finally {

            System.out.println(
                    "\n--- Proses penambahan setoran selesai ---"
            );
        }
    }

    // Fungsi untuk membuat objek SetoranSampah berdasarkan jenis yang dipilih.
    static SetoranSampah buatSetoran(
            int jenis,
            String nama,
            double berat,
            double harga
    ) {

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

    // ==========================================
    // MENENTUKAN KATEGORI SETORAN
    // ==========================================

    static String tentukanKategori(SetoranSampah setoran) {

        if (setoran instanceof SetoranBotolPET) {
            return "Botol PET";
        }

        if (setoran instanceof SetoranPlastik) {
            return "Plastik";
        }

        if (setoran instanceof SetoranKertas) {
            return "Kertas";
        }

        return "Lainnya";
    }

    // ==========================================
    // MENAMPILKAN SEMUA SETORAN
    // ==========================================

    static void tampilkanSemuaSetoran() {

        System.out.println("\n====== DAFTAR SETORAN ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada data setoran.");
            return;
        }

        // Iterator digunakan untuk menelusuri ArrayList.
        Iterator<SetoranSampah> iterator =
                daftarSetoran.iterator();

        int nomor = 1;

        while (iterator.hasNext()) {

            SetoranSampah setoran = iterator.next();

            System.out.println("\nSetoran ke-" + nomor++);
            tampilkanSetoran(setoran);
        }
    }

    static void tampilkanSetoran(SetoranSampah setoran) {
        setoran.tampilkanInformasi();
    }

    // ==========================================
    // PROSES ANTREAN DAUR ULANG
    // ==========================================

    static void prosesAntreanDaurUlang() {

        System.out.println("\n====== ANTREAN DAUR ULANG ======");

        if (antreanDaurUlang.isEmpty()) {
            System.out.println("Tidak ada setoran dalam antrean.");
            return;
        }

        System.out.println(
                "Jumlah setoran dalam antrean: " +
                antreanDaurUlang.size()
        );

        while (!antreanDaurUlang.isEmpty()) {

            // Mengambil transaksi paling depan.
            SetoranSampah setoran = antreanDaurUlang.poll();

            System.out.println("\nNasabah: " +
                    setoran.getNamaNasabah());

            System.out.println(
                    "Jenis: " + tentukanKategori(setoran)
            );

            if (setoran instanceof DapatDidaurUlang material) {
                material.prosesDaurUlang();
            }

            System.out.println("Status: Selesai diproses.");
        }

        System.out.println("\nSeluruh antrean berhasil diproses.");
    }

    // ==========================================
    // RINGKASAN SETORAN
    // ==========================================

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

        System.out.println("\nRincian berdasarkan kategori:");

        // Entry untuk mengakses key dan value Map.
        for (Map.Entry<String, Double> data :
                ringkasanNilai.entrySet()) {

            String kategori = data.getKey();
            double nilai = data.getValue();

            int jumlah = ringkasanJumlah.get(kategori);

            System.out.println("\nKategori       : " + kategori);
            System.out.println("Jumlah Setoran : " + jumlah);
            System.out.println(
                    "Total Nilai    : Rp" + formatRupiah(nilai)
            );
        }

        System.out.println("\n--------------------------------");
        System.out.println(
                "Jumlah Transaksi : " + daftarSetoran.size()
        );

        System.out.println(
                "Total Nasabah    : " + daftarNasabah.size()
        );

        System.out.println(
                "Antrean Tersisa  : " + antreanDaurUlang.size()
        );

        System.out.println(
                "Total Nilai      : Rp" +
                formatRupiah(totalSetoran)
        );
    }

    // ==========================================
    // DAFTAR NASABAH
    // ==========================================

    static void tampilkanDaftarNasabah() {

        System.out.println("\n====== DAFTAR NASABAH ======");

        if (daftarNasabah.isEmpty()) {
            System.out.println("Belum ada nasabah.");
            return;
        }

        System.out.println(
                "Jumlah nasabah unik: " + daftarNasabah.size()
        );

        int nomor = 1;

        for (String nama : daftarNasabah) {
            System.out.println(nomor++ + ". " + nama);
        }
    }

    // ==========================================
    // RIWAYAT SETORAN TERBARU
    // ==========================================

    static void tampilkanRiwayatSetoran() {

        System.out.println("\n====== RIWAYAT SETORAN TERBARU ======");

        if (riwayatSetoran.isEmpty()) {
            System.out.println("Belum ada riwayat setoran.");
            return;
        }

        int nomor = 1;

        // Deque menyimpan setoran terbaru di bagian depan.
        for (SetoranSampah setoran : riwayatSetoran) {

            System.out.println("\nRiwayat ke-" + nomor++);
            System.out.println(
                    "Nasabah: " + setoran.getNamaNasabah()
            );

            System.out.println(
                    "Kategori: " + tentukanKategori(setoran)
            );

            System.out.println(
                    "Nilai: Rp" +
                    formatRupiah(setoran.hitungNilaiSetoran())
            );
        }
    }

    // ==========================================
    // INPUT DAN FORMAT
    // ==========================================

    static int bacaInteger(String pesan) {

        while (true) {
            try {
                System.out.print(pesan);

                return Integer.parseInt(
                        input.nextLine().trim()
                );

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
                            "Nilai harus berupa angka terbatas."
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

    // Fungsi untuk memformat angka menjadi format Rupiah.
    static String formatRupiah(double nilai) {
        return String.format("%,.0f", nilai).replace(',', '.');
    }
}