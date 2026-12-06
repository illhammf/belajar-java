package pertemuan_10.materi.contoh.method_overriding;

public class Mobil extends Transportasi {

    public Mobil(String nama) {
        super(nama);
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak menggunakan roda di jalan raya.");
    }
}
