public class Bagi {
    public static void main(String[] args) {
        String[] input = {"5", "0", "abc"};   //# Tiga input: satu benar, dua bermasalah.

        for (String teks : input) {   //# Coba input berikutnya: {teks}. ## Ketiganya sudah dicoba. Program tidak pernah berhenti mendadak.
            try {
                int angka = Integer.parseInt(teks);   //# Mengubah teks {teks} menjadi angka.
                System.out.println(100 / angka);   //# Menghitung 100 dibagi {angka}.
            } catch (ArithmeticException e) {   //# Pembagian dengan nol melempar `ArithmeticException`. Program melompat ke sini.
                System.out.println("Tidak bisa dibagi nol");   //# Kesalahan dijelaskan dengan bahasa yang mudah dipahami.
            } catch (NumberFormatException e) {   //# Teksnya bukan angka. `parseInt` melempar `NumberFormatException`, sisa isi `try` dilewati.
                System.out.println("Bukan angka");   //# Pesan yang sesuai dicetak.
            } finally {
                System.out.println("-- selesai " + teks);   //# `finally` selalu dijalankan, baik berhasil maupun gagal.
            }   //-
        }
    }
}
