package pertemuan_10.materi.contoh.polymorphic_array;

public class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " berbunyi: Meong... Meong...");
    }
}