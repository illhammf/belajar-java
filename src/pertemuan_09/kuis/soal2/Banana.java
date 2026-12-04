package pertemuan_09.kuis.soal2;

public class Banana extends Fruits {

    private double length;

    public Banana(String name, String color, double length) {
        super(name, color);
        this.length = length;
    }

    public void tampilkanDetail() {
        System.out.println("=== INFORMASI BANANA ===");
        tampilkanInformasi();
        System.out.println("Panjang    : " + length + " cm");
    }

    public void berbuah() {
        System.out.println("Pohon pisang menghasilkan buah pisang.");
    }
}
