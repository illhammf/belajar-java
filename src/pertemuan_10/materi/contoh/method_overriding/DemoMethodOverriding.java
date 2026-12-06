package pertemuan_10.materi.contoh.method_overriding;

public class DemoMethodOverriding {

    public static void main(String[] args) {

        Transportasi mobil = new Mobil("Toyota Avanza");
        Transportasi kapal = new Kapal("Kapal Ferry");
        Transportasi pesawat = new Pesawat("Garuda Indonesia");

        System.out.println("=== SISTEM TRANSPORTASI ===");

        mobil.tampilkanNama();
        mobil.bergerak();

        System.out.println();

        kapal.tampilkanNama();
        kapal.bergerak();

        System.out.println();

        pesawat.tampilkanNama();
        pesawat.bergerak();
    }
}
