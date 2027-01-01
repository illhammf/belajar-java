package pertemuan_04.contoh;

public class ArrayDuaDimensi {

    public static void main(String[] args) {

        String[] nama = {"Ilham", "Adelia"};

        // Baris = mahasiswa, kolom = nilai tugas ke-1 sampai ke-3
        int[][] nilai = {
            {80, 75, 90},
            {70, 85, 88}
        };

        // nilai[baris][kolom]
        System.out.println("Tugas ke-3 milik Ilham: " + nilai[0][2]);

        // Perulangan luar membaca baris
        for (int baris = 0; baris < nilai.length; baris++) {
            int total = 0;
            System.out.print(nama[baris] + ": ");

            // Perulangan dalam membaca setiap kolom pada baris tersebut
            for (int kolom = 0; kolom < nilai[baris].length; kolom++) {
                System.out.print(nilai[baris][kolom] + " ");
                total = total + nilai[baris][kolom];
            }

            System.out.println("| total = " + total);
        }
    }
}
