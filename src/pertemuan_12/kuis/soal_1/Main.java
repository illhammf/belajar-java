package pertemuan_12.kuis.soal_1;

import java.util.InputMismatchException; // Import untuk menangani kesalahan input
import java.util.Scanner; // Import untuk membaca input dari pengguna

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== PROGRAM SUARA HEWAN =====");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try { // Menangkap kesalahan input dari pengguna
            System.out.print("Masukkan pilihan : ");
            int pilihan = input.nextInt();

            // Referensi superclass untuk runtime polymorphism
            Hewan hewan;

            switch (pilihan) { // Memilih hewan berdasarkan input pengguna
                case 1:
                    hewan = new Kucing();

                    System.out.println("Hewan yang dipilih : Kucing");
                    System.out.print("Suara hewan : ");
                    hewan.suara();
                    break;

                case 2:
                    hewan = new Anjing();

                    System.out.println("Hewan yang dipilih : Anjing");
                    System.out.print("Suara hewan : ");
                    hewan.suara();
                    break;

                default: // Jika input tidak sesuai dengan pilihan yang tersedia
                    System.out.println("Pilihan hewan tidak tersedia.");
                    break;
            }

        } catch (InputMismatchException e) { // Menangkap kesalahan jika input bukan angka

            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");

        }

        input.close();
    }
}
