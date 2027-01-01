package pertemuan_08.materi.contoh._04_multilevel_inheritance;

public class DemoMultilevelInheritance {

    public static void main(String[] args) {

        Tiga t = new Tiga();

        // Diwarisi dari Satu melalui Dua
        t.print_pbo();

        // Diwarisi dari Dua
        t.print_for();

        // Milik Tiga sendiri
        t.print_again();
    }
}
