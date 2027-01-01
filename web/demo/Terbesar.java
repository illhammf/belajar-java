public class Terbesar {
    public static void main(String[] args) {
        int[] nilai = {78, 92, 65, 88};   //# Array berisi empat angka dalam satu variabel. Index dimulai dari 0.
        int terbesar = nilai[0];   //# Anggap dulu elemen pertama yang terbesar, yaitu {terbesar}.

        for (int i = 1; i < nilai.length; i++) {   //# Periksa index {i}. Isinya {nilai[i]}. ## `i` sudah 4, sama dengan panjang array. Semua elemen sudah diperiksa.
            if (nilai[i] > terbesar) {   //# {nilai[i]} lebih besar dari {terbesar}. ## {nilai[i]} tidak lebih besar dari {terbesar}. Lewati.
                terbesar = nilai[i];   //# Catat yang baru. `terbesar` berubah dari {lama:terbesar} menjadi {terbesar}.
            }
        }

        System.out.println("Terbesar: " + terbesar);   //# Jawabannya ditemukan dengan satu kali jalan.
    }
}
