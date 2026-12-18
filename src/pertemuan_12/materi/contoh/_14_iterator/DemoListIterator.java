package pertemuan_12.materi.contoh._14_iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class DemoListIterator {
    public static void main(String[] args) {

        List<String> mahasiswa = new ArrayList<>();

        System.out.println("=== MENAMBAHKAN DATA ===");

        mahasiswa.add("Ilham");
        mahasiswa.add("Adelia");
        mahasiswa.add("Dafa");
        mahasiswa.add("Angga");

        System.out.println("Daftar mahasiswa: " + mahasiswa);

        System.out.println("\n=== ITERASI MAJU ===");

        ListIterator<String> iterator = mahasiswa.listIterator();

        while (iterator.hasNext()) {
            System.out.println("Nama: " + iterator.next());
        }

        System.out.println("\n=== ITERASI MUNDUR ===");

        while (iterator.hasPrevious()) {
            System.out.println("Nama: " + iterator.previous());
        }

        System.out.println("\n=== MEMPERBARUI DATA ===");

        iterator = mahasiswa.listIterator();

        while (iterator.hasNext()) {
            String nama = iterator.next();

            if (nama.equals("Dafa")) {
                iterator.set("Dafa Firmansyah");
            }
        }

        System.out.println("Setelah diperbarui: " + mahasiswa);

        System.out.println("\n=== MENAMBAHKAN DATA MELALUI ITERATOR ===");

        iterator = mahasiswa.listIterator();

        while (iterator.hasNext()) {
            String nama = iterator.next();

            if (nama.equals("Adelia")) {
                iterator.add("Citra");
                break;
            }
        }

        System.out.println("Setelah penambahan: " + mahasiswa);

        System.out.println("\n=== INFORMASI ITERATOR ===");

        System.out.println("Posisi iterator: " + iterator.nextIndex());
        System.out.println("Jumlah mahasiswa: " + mahasiswa.size());
    }
}
