package pertemuan_08.materi.contoh._03_single_inheritance;

public class DemoSingleInheritance {

    public static void main(String[] args) {

        Two p = new Two();

        // Method milik One, dapat dipanggil karena diwarisi oleh Two
        p.print_pbo();

        // Method milik Two sendiri
        p.print_for();
    }
}
