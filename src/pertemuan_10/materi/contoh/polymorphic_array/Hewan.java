package pertemuan_10.materi.contoh.polymorphic_array;

public class Hewan {

    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama hewan: " + nama);
    }

    public void bersuara() {
        System.out.println(nama + " mengeluarkan suara.");
    }
}