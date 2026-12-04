package pertemuan_10.kuis.polymorphism_hewan;

public class Omnivora extends Hewan {

    public Omnivora(String nama) {
        super(nama);
    }

    @Override
    public void makan() {
        System.out.println("Jenis makanan : Tumbuhan dan hewan kecil");
        System.out.println(nama + " dapat memakan biji-bijian dan serangga.");
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak dengan berjalan dan terbang jarak pendek.");
    }

    @Override
    public void berkembangBiak() {
        System.out.println("Reproduksi : Bertelur (ovipar).");
    }

    @Override
    public void bersuara() {
        System.out.println("Suara : Kukuruyuk... Petok... Petok...");
    }
}
