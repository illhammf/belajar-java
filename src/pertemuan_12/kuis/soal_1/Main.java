package pertemuan_12.kuis.soal_1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== PROGRAM SUARA HEWAN =====");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
            System.out.print("Masukkan pilihan : ");
            int pilihan = input.nextInt();

            // Referensi superclass untuk runtime polymorphism
            Hewan hewan;

            switch (pilihan) {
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

                default:
                    System.out.println("Pilihan hewan tidak tersedia.");
                    break;
            }

        } catch (InputMismatchException e) {

            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");

        }

        input.close();
    }
}
