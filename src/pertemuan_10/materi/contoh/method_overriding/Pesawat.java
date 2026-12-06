package pertemuan_10.materi.contoh.method_overriding;

public class Pesawat extends Transportasi {

    public Pesawat(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " terbang di udara.");
    }
}
