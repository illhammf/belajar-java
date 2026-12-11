package pertemuan_11.materi.contoh.contoh_01_try_catch;

import java.util.Scanner;

public class DemoTryCatch {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] data = {12, 24, 36, 48, 60};

        System.out.println("================================");
        System.out.println("       DEMO TRY-CATCH JAVA");
        System.out.println("================================");

        System.out.println("Data dalam array:");

        for (int i = 0; i < data.length; i++) {
            System.out.println("Index " + i + " : " + data[i]);
        }

        System.out.println("\nJumlah data: " + data.length);

        while (true) {

            try {

                System.out.print("\nMasukkan indeks array: ");
                int index = Integer.parseInt(input.nextLine());

                System.out.println(
                    "Data pada index " + index + " = " + data[index]
                );

                // Menghentikan perulangan jika indeks valid.
                break;

            } catch (ArrayIndexOutOfBoundsException e) {

                System.out.println("Error: Indeks array tidak valid!");
                System.out.println(
                    "Masukkan indeks antara 0 sampai " + (data.length - 1)
                );

            } catch (NumberFormatException e) {

                System.out.println("Error: Input harus berupa angka!");
            }
        }

        System.out.println("\nProgram berhasil diselesaikan.");

        input.close();
    }
}