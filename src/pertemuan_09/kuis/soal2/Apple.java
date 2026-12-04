package pertemuan_09.kuis.soal2;

public class Apple extends Fruits {

    private String taste;

    public Apple(String name, String color, String taste) {
        super(name, color);
        this.taste = taste;
    }

    public void tampilkanDetail() {
        System.out.println("=== INFORMASI APPLE ===");
        tampilkanInformasi();
        System.out.println("Rasa       : " + taste);
    }

    public void berbuah() {
        System.out.println("Pohon apel menghasilkan buah apel.");
    }
}

/*
Penjelasan:
- extends Fruits: menjadikan Apple sebagai subclass dari Fruits.
- super(name, color): memanggil constructor superclass.
- taste: atribut khusus untuk menyimpan rasa apel.
- tampilkanDetail(): menampilkan informasi umum sekaligus informasi khusus apel.
- berbuah(): method tambahan khusus class Apple.
*/