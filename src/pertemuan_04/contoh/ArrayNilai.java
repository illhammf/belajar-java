package pertemuan_04.contoh;

public class ArrayNilai {

    public static void main(String[] args) {

        int[] nilai = {80, 75, 90, 60, 97};

        int total = 0;

        // Data pertama dianggap terbesar dan terkecil untuk sementara
        int terbesar = nilai[0];
        int terkecil = nilai[0];

        for (int n : nilai) {
            total = total + n;

            // Ganti jika menemukan nilai yang lebih besar
            if (n > terbesar) {
                terbesar = n;
            }

            // Ganti jika menemukan nilai yang lebih kecil
            if (n < terkecil) {
                terkecil = n;
            }
        }

        // (double) membuat hasil pembagiannya tidak kehilangan angka desimal
        double rataRata = (double) total / nilai.length;

        System.out.println("Total     : " + total);
        System.out.println("Rata-rata : " + rataRata);
        System.out.println("Terbesar  : " + terbesar);
        System.out.println("Terkecil  : " + terkecil);
    }
}
