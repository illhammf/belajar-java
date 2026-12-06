package pertemuan_10.materi.contoh.polymorphic_array;

public class Sapi extends Hewan {

    public Sapi(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " berbunyi: Moo... Moo...");
    }
}