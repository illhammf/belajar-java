package pertemuan_10.materi.contoh.basic_polymorphism;

public class Anjing extends Hewan {

    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " berbunyi: Guk... Guk...");
    }
}
