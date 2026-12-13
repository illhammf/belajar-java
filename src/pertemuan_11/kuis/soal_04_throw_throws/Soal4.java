package pertemuan_11.kuis.soal_04_throw_throws;

public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception(
                "Jumlah penarikan harus lebih dari 0"
            );
        }

        if (jumlah > saldo) {
            throw new Exception(
                "Saldo tidak mencukupi"
            );
        }

        System.out.println(
            "Penarikan berhasil. Sisa saldo: " + (saldo - jumlah)
        );
    }

    public static void main(String[] args) {

        int saldo = 50000;
        int jumlah = 100000;

        try {

            tarikSaldo(saldo, jumlah);

        } catch (Exception e) {

            System.out.println("Penarikan gagal!");
            System.out.println("Error: " + e.getMessage());

        }
    }
}
