package pertemuan_08.materi.contoh._07_hybrid_inheritance;

public class DemoHybridInheritance {

    public static void main(String[] args) {

        // Tipe variabelnya Tata_surya agar semua objek dapat dibandingkan
        Tata_surya bumi = new Bumi();
        Tata_surya mars = new Mars();
        Tata_surya bulan = new Bulan();

        // instanceof memeriksa apakah objek termasuk class tertentu
        System.out.println("Bumi termasuk Tata_surya  : " + (bumi instanceof Tata_surya));
        System.out.println("Mars termasuk Tata_surya  : " + (mars instanceof Tata_surya));
        System.out.println("Bulan termasuk Bumi       : " + (bulan instanceof Bumi));
        System.out.println("Bulan termasuk Tata_surya : " + (bulan instanceof Tata_surya));

        // Mars dan Bumi memiliki superclass yang sama, tetapi tidak saling mewarisi
        System.out.println("Mars termasuk Bumi        : " + (mars instanceof Bumi));
    }
}
