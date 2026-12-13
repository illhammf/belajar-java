package pertemuan_11.materi.contoh.contoh_05_throw_exception;

import java.util.Scanner;

public class DemoThrowException {

    static void validasiUmur(int umur) { // Method ini bertugas memeriksa apakah umur mahasiswa memenuhi ketentuan pendaftaran.

        if (umur <= 0) {
            throw new IllegalArgumentException(
                "Umur harus lebih dari 0!"
            );
        // Kondisi tersebut memeriksa apakah umur kurang dari atau sama dengan nol.
        // Jika kondisi terpenuhi, program menjalankan throw untuk melontarkan Exception.

        }

        if (umur < 17) {
            throw new IllegalArgumentException(
                "Umur minimal untuk pendaftaran adalah 17 tahun!"
            );
        }

        System.out.println("Validasi umur berhasil.");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("      DEMO THROW EXCEPTION");
        System.out.println("================================");

        try {

            System.out.print("Masukkan nama mahasiswa: ");
            String nama = input.nextLine();

            System.out.print("Masukkan umur mahasiswa: ");
            int umur = Integer.parseInt(input.nextLine());

            validasiUmur(umur);

            System.out.println("\n=== DATA PENDAFTARAN ===");
            System.out.println("Nama : " + nama);
            System.out.println("Umur : " + umur + " tahun");

            System.out.println("Pendaftaran berhasil!");

        } catch (NumberFormatException e) {

            System.out.println("\nError: Umur harus berupa angka!");

        } catch (IllegalArgumentException e) {

            System.out.println("\nPendaftaran ditolak!");
            System.out.println("Alasan: " + e.getMessage());

        } finally {

            input.close();
            System.out.println("\nProses program selesai.");
        }
    }
}
