package pertemuan_09.kuis.soal2;

public class DemoFruits {

    public static void main(String[] args) {

        Apple apple = new Apple(
                "Apple",
                "Merah",
                "Manis"
        );

        Banana banana = new Banana(
                "Banana",
                "Kuning",
                18.5
        );

        apple.tampilkanDetail();
        apple.tumbuh();
        apple.berbuah();

        System.out.println();

        banana.tampilkanDetail();
        banana.tumbuh();
        banana.berbuah();
    }
}
