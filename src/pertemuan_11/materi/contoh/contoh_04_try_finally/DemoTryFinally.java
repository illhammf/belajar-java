package pertemuan_11.materi.contoh.contoh_04_try_finally;

import java.util.Scanner;

public class DemoTryFinally {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       DEMO TRY-FINALLY JAVA");
        System.out.println("================================");

        try { // Blok try berisi proses input dan operasi pembagian.

            System.out.print("Masukkan angka pertama: ");
            int angkaPertama = Integer.parseInt(input.nextLine());

            System.out.print("Masukkan angka kedua: ");
            int angkaKedua = Integer.parseInt(input.nextLine());

            int hasil = angkaPertama / angkaKedua;

            System.out.println("\n=== HASIL PERHITUNGAN ===");
            System.out.println("Angka pertama : " + angkaPertama);
            System.out.println("Angka kedua   : " + angkaKedua);
            System.out.println("Hasil         : " + hasil);

        // Program menggunakan dua blok catch agar setiap jenis kesalahan mendapatkan pesan yang berbeda.
        } catch (NumberFormatException e) {

            System.out.println("\nError: Input harus berupa angka!");

        } catch (ArithmeticException e) {

            System.out.println("\nError: Pembagian dengan nol tidak diperbolehkan!");

        } finally { // Blok finally dijalankan setelah proses try dan catch selesai, baik perhitungan berhasil maupun terjadi Exception yang tertangani.

            System.out.println("\n================================");
            System.out.println("Blok finally sedang dijalankan.");
            input.close(); // Pada contoh ini, blok finally digunakan untuk menutup Scanner melalui method close() agar tidak terjadi memory leak.
            System.out.println("Scanner berhasil ditutup.");
            System.out.println("Proses akhir program selesai.");
            System.out.println("================================");
        }
    }
}
