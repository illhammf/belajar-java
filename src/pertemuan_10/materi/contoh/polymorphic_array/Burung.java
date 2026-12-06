package pertemuan_10.materi.contoh.polymorphic_array;

public class Burung extends Hewan {

    public Burung(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " berbunyi: Cuit... Cuit...");
    }
}