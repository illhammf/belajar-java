package pertemuan_12.materi.contoh._14_iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DemoIterator {
    public static void main(String[] args) {

        List<String> mahasiswa = new ArrayList<>();

        System.out.println("=== MENAMBAHKAN DATA ===");

        mahasiswa.add("Ilham");
        mahasiswa.add("Adelia");
        mahasiswa.add("Dafa");
        mahasiswa.add("Angga");
        mahasiswa.add("Budi");

        System.out.println("Daftar mahasiswa: " + mahasiswa);

        System.out.println("\n=== MENELUSURI DATA DENGAN ITERATOR ===");

        Iterator<String> iterator = mahasiswa.iterator();

        while (iterator.hasNext()) {
            String nama = iterator.next();

            System.out.println("Nama mahasiswa: " + nama);
        }

        System.out.println("\n=== MENGHAPUS DATA DENGAN ITERATOR ===");

        iterator = mahasiswa.iterator();

        while (iterator.hasNext()) {
            String nama = iterator.next();

            if (nama.equals("Dafa")) {
                iterator.remove();
                System.out.println("Menghapus: " + nama);
            }
        }

        System.out.println("Data setelah penghapusan: " + mahasiswa);

        System.out.println("\n=== KONDISI AKHIR ===");

        System.out.println("Jumlah mahasiswa: " + mahasiswa.size());
    }
}
