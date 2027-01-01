import java.util.LinkedHashMap;
import java.util.Map;

public class HitungKata {
    public static void main(String[] args) {
        String[] sampah = {"kertas", "botol", "kertas", "kertas", "botol"};   //# Daftar sampah yang masuk hari ini.
        Map<String, Integer> jumlah = new LinkedHashMap<>();   //# Map menyimpan pasangan kunci dan nilai. Sekarang masih kosong.

        for (String s : sampah) {   //# Ambil data berikutnya: {s}. ## Semua data sudah dihitung.
            int lama = jumlah.getOrDefault(s, 0);   //# Cari kunci {s}. Jika belum ada, anggap 0. Hasilnya {lama}.
            jumlah.put(s, lama + 1);   //# Simpan lagi dengan nilai yang sudah ditambah 1. Kunci yang sama tidak menjadi dobel.
        }

        System.out.println(jumlah);   //# Jumlah setiap jenis didapat tanpa menulis `if` satu per satu.
    }
}
