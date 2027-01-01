package pertemuan_03.contoh;

public class ForBersarang1 {

    public static void main(String[] args) {

        // Perulangan luar menentukan nomor baris
        for (int baris = 1; baris <= 4; baris++) {

            // Perulangan dalam mencetak bintang sebanyak nomor barisnya
            for (int kolom = 1; kolom <= baris; kolom++) {
                System.out.print("* ");
            }

            // Pindah ke baris baru setelah semua bintang dicetak
            System.out.println();
        }
    }
}
