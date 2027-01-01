class Mahasiswa {   //-
    String nama;
    int umur;

    void perkenalan() {
        System.out.println("Halo, saya " + nama);   //# Method ini membaca `nama` milik object yang memanggilnya, yaitu {nama}.
    }
}

public class CetakMahasiswa {
    public static void main(String[] args) {
        Mahasiswa a = new Mahasiswa();   //# `new` membuat object baru dari cetakan `Mahasiswa`. Atributnya sudah ada, tetapi masih berisi nilai awal.
        a.nama = "Ilham";   //# Atribut `nama` pada object ini diisi {a.nama}.
        a.umur = 20;   //# Atribut `umur` diisi {a.umur}.

        Mahasiswa b = new Mahasiswa();   //# Object kedua dibuat dari cetakan yang sama. Perhatikan, kotaknya terpisah dari yang pertama.
        b.nama = "Rina";   //# Mengisi `nama` object kedua. Object pertama tidak ikut berubah.
        b.umur = 19;   //# Sekarang ada dua mahasiswa dengan data masing-masing.

        a.perkenalan();   //# Object pertama diminta menjalankan `perkenalan()`.
        b.perkenalan();   //# Method yang sama, tetapi kali ini dijalankan oleh object kedua.
    }
}
