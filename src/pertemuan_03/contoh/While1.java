package pertemuan_03.contoh;

public class While1 {

    public static void main(String[] args) {

        // Deklarasi variabel
        int target = 100000;
        int tabungan = 0;
        int minggu = 0;

        // Jumlah minggunya belum diketahui, sehingga memakai while
        while (tabungan < target) {
            minggu++;
            tabungan = tabungan + 30000;
            System.out.println("Minggu " + minggu + ": Rp" + tabungan);
        }

        System.out.println("Target tercapai dalam " + minggu + " minggu.");
    }
}
