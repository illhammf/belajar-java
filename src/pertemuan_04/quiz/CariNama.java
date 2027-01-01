package pertemuan_04.quiz;

import java.util.Scanner;

public class CariNama {

    // Mengembalikan index nama yang dicari, atau -1 jika tidak ditemukan
    public static int cariIndex(String[] daftar, String dicari) {
        for (int i = 0; i < daftar.length; i++) {

            // equalsIgnoreCase tidak membedakan huruf besar dan kecil
            if (daftar[i].equalsIgnoreCase(dicari)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] nama = {"Ilham", "Adelia", "Dafa", "Angga"};

        System.out.print("Nama yang dicari: ");
        String dicari = input.nextLine();

        int index = cariIndex(nama, dicari);

        // -1 tidak mungkin menjadi index, sehingga aman sebagai tanda tidak ada
        if (index == -1) {
            System.out.println(dicari + " tidak ditemukan.");
        } else {
            System.out.println(nama[index] + " ditemukan di urutan ke-" + (index + 1) + ".");
        }

        input.close();
    }
}
