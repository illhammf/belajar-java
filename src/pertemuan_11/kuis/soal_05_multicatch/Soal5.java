package pertemuan_11.kuis.soal_05_multicatch;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            try {

                System.out.println("\n=== KALKULATOR PEMBAGIAN ===");

                System.out.print("Masukkan bilangan a: ");
                int a = input.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = input.nextInt();

                int hasil = a / b;

                System.out.println("\n=== HASIL PEMBAGIAN ===");
                System.out.println("Bilangan a : " + a);
                System.out.println("Bilangan b : " + b);
                System.out.println("Hasil      : " + hasil);

                // Menghentikan loop jika pembagian berhasil.
                break;

            } catch (InputMismatchException | ArithmeticException e) {

                if (e instanceof InputMismatchException) {

                    System.out.println(
                        "Error: Input harus berupa bilangan bulat!"
                    );

                    // Menghapus input yang tidak valid.
                    input.nextLine();

                } else {

                    System.out.println(
                        "Error: Pembagian dengan nol tidak diperbolehkan!"
                    );
                }

            } finally {

                System.out.println(
                    "--- Proses pengecekan selesai ---"
                );
            }
        }

        input.close();

        System.out.println("\nProgram selesai.");
    }
}
