package pertemuan_10.kuis.polymorphism_hewan;

public class Karnivora extends Hewan {

    public Karnivora(String nama) {
        super(nama);
    }

    @Override
    public void makan() {
        System.out.println("Jenis makanan : Daging");
        System.out.println(nama + " memakan daging hewan lain.");
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak dengan berjalan, berlari, dan menerkam.");
    }

    @Override
    public void berkembangBiak() {
        System.out.println("Reproduksi : Melahirkan (vivipar).");
    }

    @Override
    public void bersuara() {
        System.out.println("Suara : Roar... Roar...");
    }
}
