package pertemuan_10.materi.contoh.basic_polymorphism;

public class Hewan {

    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void bersuara() {
        System.out.println(nama + " mengeluarkan suara.");
    }

    public void tampilkanNama() {
        System.out.println("Nama hewan: " + nama);
    }
}
