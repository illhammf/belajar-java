package pertemuan_10.kuis.polymorphism_hewan;

import java.util.Scanner;

public class DemoPolymorphismHewan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan;

        do {
            System.out.println("\n================================");
            System.out.println("     SISTEM INFORMASI HEWAN");
            System.out.println("================================");
            System.out.println("1. Herbivora (Sapi)");
            System.out.println("2. Karnivora (Singa)");
            System.out.println("3. Omnivora (Ayam)");
            System.out.println("4. Keluar");
            System.out.println("--------------------------------");
            System.out.print("Pilih jenis hewan: ");

            pilihan = input.nextInt();

            Hewan hewan = null;

            switch (pilihan) {
                case 1:
                    hewan = new Herbivora("Sapi");
                    break;

                case 2:
                    hewan = new Karnivora("Singa");
                    break;

                case 3:
                    hewan = new Omnivora("Ayam");
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }

            if (hewan != null) {
                System.out.println("\n================================");
                System.out.println("       INFORMASI HEWAN");
                System.out.println("================================");

                hewan.tampilkanNama();
                hewan.makan();
                hewan.bergerak();
                hewan.berkembangBiak();
                hewan.bersuara();

                System.out.println("================================");
            }

        } while (pilihan != 4);

        input.close();
    }
}
