package pertemuan_11.materi.contoh.contoh_02_multi_catch;

import java.util.Scanner;

public class DemoMultiCatch {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       DEMO MULTI-CATCH JAVA");
        System.out.println("================================");

        try {

            System.out.print("Masukkan angka pertama: ");
            int angkaPertama = Integer.parseInt(input.nextLine());

            System.out.print("Masukkan angka kedua: ");
            int angkaKedua = Integer.parseInt(input.nextLine());

            int hasil = angkaPertama / angkaKedua;

            System.out.println("\n=== HASIL PERHITUNGAN ===");
            System.out.println("Angka pertama : " + angkaPertama);
            System.out.println("Angka kedua   : " + angkaKedua);
            System.out.println("Hasil         : " + hasil);

        } catch (NumberFormatException | ArithmeticException e) {

            System.out.println("\nTerjadi kesalahan!");

            System.out.println("Pesan: " + e.getMessage());

            System.out.println(
                "Pastikan input berupa angka dan pembagi tidak boleh nol."
            );

        }

        System.out.println("\nProgram selesai.");

        input.close();
    }
}
