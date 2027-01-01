package project_ecocycle.pertemuan_13.model;

import java.util.List;

// Kontrak untuk objek yang dapat didaur ulang.
// Pada versi terminal, method ini mencetak langsung ke layar. Sekarang
// hasilnya dikembalikan sebagai List agar dapat ditampilkan di jendela.
public interface DapatDidaurUlang {

    List<String> prosesDaurUlang();
}
