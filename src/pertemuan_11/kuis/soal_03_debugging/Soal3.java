package pertemuan_11.kuis.soal_03_debugging;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            try {

                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                if (umur <= 0) {
                    System.out.println("Umur harus lebih dari 0!");
                    continue;
                }

                System.out.println("Umur: " + umur);
                System.out.println("Input berhasil!");
                break;

            } catch (InputMismatchException e) {

                System.out.println("Harus berupa angka!");

                // Menghapus input yang tidak valid.
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Terjadi error lain: " + e.getMessage());
            }
        }

        sc.close();
    }
}
