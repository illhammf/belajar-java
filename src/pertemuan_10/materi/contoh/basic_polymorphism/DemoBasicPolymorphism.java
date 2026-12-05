package pertemuan_10.materi.contoh.basic_polymorphism;

public class DemoBasicPolymorphism {

    public static void main(String[] args) {

        Hewan hewan;

        hewan = new Kucing("Kitty");
        hewan.tampilkanNama();
        hewan.bersuara();

        System.out.println();

        hewan = new Anjing("Buddy");
        hewan.tampilkanNama();
        hewan.bersuara();

        System.out.println();

        hewan = new Burung("Tweety");
        hewan.tampilkanNama();
        hewan.bersuara();
    }
}
