package pertemuan_12.kuis.soal_3;

import java.util.InputMismatchException; // Menangkap kesalahan input yang tidak sesuai dengan tipe data yang diharapkan
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array of objects
        Pengiriman[] daftarLayanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };

        int jumlahTransaksi = 0;
        int totalPendapatan = 0;

        System.out.println("===== SISTEM JASA PENGIRIMAN BARANG =====");

        while (true) {

            try {

                System.out.println("\n===== MENU LAYANAN =====");
                System.out.println("1. Reguler");
                System.out.println("2. Express");
                System.out.println("3. Express Premium");
                System.out.println("0. Keluar");

                System.out.print("\nPilih layanan : ");
                int pilihan = input.nextInt();

                // Keluar dari program
                if (pilihan == 0) {
                    break;
                }

                // Mengambil objek berdasarkan pilihan
                // Pilihan tidak valid akan menghasilkan
                // ArrayIndexOutOfBoundsException
                Pengiriman layanan = daftarLayanan[pilihan - 1];

                input.nextLine(); // Membersihkan newline

                System.out.print("Nama pelanggan : ");
                String namaPelanggan = input.nextLine();

                System.out.print("Berat barang : ");
                int berat = input.nextInt();

                // Runtime polymorphism
                int totalBiaya = layanan.hitungBiaya(berat);

                // Menampilkan struk
                System.out.println("\n===== STRUK PENGIRIMAN =====");
                System.out.println(
                    "Nama pelanggan : " + namaPelanggan
                );
                System.out.println(
                    "Jenis layanan : " + layanan.getNamaLayanan()
                );
                System.out.println(
                    "Berat barang : " + berat + " kg"
                );
                System.out.println(
                    "Tarif per kg : Rp" + layanan.getTarifPerKg()
                );
                System.out.println(
                    "Biaya tambahan : Rp" + layanan.getBiayaTambahan()
                );
                System.out.println(
                    "Total biaya : Rp" + totalBiaya
                );

                // Memperbarui rekap transaksi
                jumlahTransaksi++;
                totalPendapatan += totalBiaya;

                System.out.println("\nTransaksi berhasil.");

            } catch (InputMismatchException e) { // Menangkap kesalahan jika input bukan angka

                System.out.println(
                    "Input harus berupa bilangan bulat."
                );

                // Menghapus token yang tidak valid
                input.nextLine();

            } catch (ArrayIndexOutOfBoundsException e) { // Menangkap kesalahan jika input tidak sesuai dengan pilihan yang tersedia

                System.out.println(
                    "Pilihan layanan tidak tersedia."
                );

            } catch (Exception e) { // Menangkap kesalahan jika berat barang tidak sesuai dengan ketentuan

                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");

            } finally { // Menampilkan pesan bahwa proses transaksi selesai, baik berhasil maupun gagal

                System.out.println(
                    "Proses transaksi selesai."
                );

            }
        }

        // Laporan akhir
        System.out.println("\n===== LAPORAN AKHIR =====");
        System.out.println(
            "Jumlah transaksi berhasil : " + jumlahTransaksi
        );
        System.out.println(
            "Total pendapatan : Rp" + totalPendapatan
        );

        System.out.println("\nTerima kasih. Program selesai.");

        input.close();
    }

}
