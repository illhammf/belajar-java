package pertemuan_10.materi.contoh.method_overriding;

public class Transportasi {

    protected String nama;

    public Transportasi(String nama) {
        this.nama = nama;
    }

    public void tampilkanNama() {
        System.out.println("Transportasi: " + nama);
    }

    public void bergerak() {
        System.out.println(nama + " sedang bergerak.");
    }
}

/*
Penjelasan:
- Transportasi merupakan superclass.
- nama menyimpan nama transportasi.
- tampilkanNama() merupakan method umum.
- bergerak() merupakan method yang akan di-override oleh subclass.
*/