package pertemuan_10.materi.contoh.polymorphic_array;

public class DemoPolymorphicArray {

    public static void main(String[] args) {

        Hewan[] daftarHewan = {
            new Kucing("Kitty"),
            new Anjing("Buddy"),
            new Burung("Tweety"),
            new Sapi("Molly")
        };

        System.out.println("=== DAFTAR HEWAN ===");

        for (int i = 0; i < daftarHewan.length; i++) {

            System.out.println("\nHewan ke-" + (i + 1));

            daftarHewan[i].tampilkanInformasi();
            daftarHewan[i].bersuara();
        }
    }
}