package model;

import java.util.List;

// Interface untuk objek yang dapat didaur ulang.
// Pada Pertemuan 12 method ini mencetak teks ke terminal. Sekarang hasilnya
// dikembalikan sebagai daftar langkah agar dapat ditampilkan di GUI.
public interface DapatDidaurUlang {

    List<String> prosesDaurUlang();
}
