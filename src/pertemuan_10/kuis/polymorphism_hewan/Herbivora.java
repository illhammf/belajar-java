package pertemuan_10.kuis.polymorphism_hewan;

public class Herbivora extends Hewan {

    public Herbivora(String nama) {
        super(nama);
    }

    @Override
    public void makan() {
        System.out.println("Jenis makanan : Tumbuhan");
        System.out.println(nama + " memakan rumput dan daun.");
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak dengan berjalan dan berlari.");
    }

    @Override
    public void berkembangBiak() {
        System.out.println("Reproduksi : Melahirkan (vivipar).");
    }

    @Override
    public void bersuara() {
        System.out.println("Suara : Moo... Moo...");
    }
}
