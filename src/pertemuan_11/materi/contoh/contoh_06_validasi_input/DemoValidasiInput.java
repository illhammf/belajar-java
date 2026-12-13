package pertemuan_11.materi.contoh.contoh_06_validasi_input;

import java.util.Scanner;

public class DemoValidasiInput {

    static int bacaBilanganPositif(Scanner input) { // Method ini bertugas membaca dan memvalidasi bilangan positif.

        while (true) {
            // Perulangan ini memastikan pengguna dapat mencoba kembali ketika input tidak sesuai aturan.
            //Jika input valid, method mengembalikan nilai melalui return.
            try {

                System.out.print("Masukkan bilangan positif: ");
                int bilangan = Integer.parseInt(input.nextLine());

                if (bilangan <= 0) {
                    throw new IllegalArgumentException(
                        "Bilangan harus lebih besar dari 0!"
                    );
                }

                return bilangan;

            } catch (NumberFormatException e) {

                System.out.println(
                    "Error: Input harus berupa bilangan bulat!"
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Error: " + e.getMessage()
                );
            }

            System.out.println("Silakan coba kembali.\n");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     DEMO VALIDASI INPUT JAVA");
        System.out.println("================================");

        int bilangan = bacaBilanganPositif(input);

        System.out.println("\n=== HASIL VALIDASI ===");
        System.out.println("Bilangan yang dimasukkan: " + bilangan);
        System.out.println("Status: Input valid!");

        input.close();
    }
}
