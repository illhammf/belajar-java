public class Nilai {
    public static void main(String[] args) {
        int nilai = 78;   //# Nilai ujian yang akan diperiksa adalah {nilai}.
        String predikat;   //-

        if (nilai >= 85) {   //# 78 memenuhi syarat ini. ## Apakah 78 ≥ 85? Tidak. Blok ini dilewati.
            predikat = "A";
        } else if (nilai >= 70) {   //# Apakah 78 ≥ 70? Ya. Program masuk ke blok ini. ## Syarat ini juga salah.
            predikat = "B";   //# Variabel `predikat` diisi {predikat}.
        } else {
            predikat = "C";
        }

        System.out.println("Predikat: " + predikat);   //# Blok `else` tidak diperiksa lagi. Program langsung lanjut ke bawah dan mencetak hasilnya.
    }
}
