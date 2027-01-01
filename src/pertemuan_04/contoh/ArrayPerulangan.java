package pertemuan_04.contoh;

public class ArrayPerulangan {

    public static void main(String[] args) {

        String[] nama = {"Ilham", "Adelia", "Dafa", "Angga"};

        // for dipakai ketika nomor index-nya dibutuhkan
        // Kondisinya memakai <, karena index terakhir adalah length - 1
        System.out.println("Memakai for:");
        for (int i = 0; i < nama.length; i++) {
            System.out.println((i + 1) + ". " + nama[i]);
        }

        System.out.println();

        // for-each dipakai ketika hanya isinya yang dibutuhkan
        // Setiap putaran, variabel n berisi satu nama dari array
        System.out.println("Memakai for-each:");
        for (String n : nama) {
            System.out.println("- " + n);
        }
    }
}
