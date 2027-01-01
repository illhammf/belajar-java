package pertemuan_04.contoh;

public class ArrayDasar {

    public static void main(String[] args) {

        // Cara 1: isi array langsung ditulis ketika dibuat
        String[] nama = {"Ilham", "Adelia", "Dafa"};

        // Index dimulai dari 0, sehingga data pertama berada di index 0
        System.out.println("Index 0: " + nama[0]);
        System.out.println("Index 1: " + nama[1]);
        System.out.println("Index 2: " + nama[2]);

        // length berisi jumlah data di dalam array
        System.out.println("Jumlah data: " + nama.length);

        // Isi array dapat diganti melalui index-nya
        nama[1] = "Angga";
        System.out.println("Index 1 setelah diganti: " + nama[1]);

        System.out.println();

        // Cara 2: tentukan ukurannya dulu, lalu isi satu per satu
        int[] nilai = new int[3];
        nilai[0] = 80;
        nilai[1] = 75;

        System.out.println("Nilai index 0: " + nilai[0]);
        System.out.println("Nilai index 1: " + nilai[1]);

        // Index 2 belum diisi, sehingga berisi nilai bawaan int, yaitu 0
        System.out.println("Nilai index 2: " + nilai[2]);
    }
}
