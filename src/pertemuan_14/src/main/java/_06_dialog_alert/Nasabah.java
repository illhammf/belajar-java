package _06_dialog_alert;

public class Nasabah {

    private final String nama;
    private final double saldo;
    private String layanan;

    public Nasabah(String nama, String layanan, double saldo) {
        this.nama = nama;
        this.layanan = layanan;
        this.saldo = saldo;
    }

    public String getNama() {
        return nama;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getLayanan() {
        return layanan;
    }

    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    public String getSaldoRupiah() {
        return "Rp" + String.format("%,.0f", saldo).replace(',', '.');
    }

    // ListView memakai toString() untuk menampilkan setiap objek
    @Override
    public String toString() {
        return nama + "  |  " + layanan + "  |  Saldo " + getSaldoRupiah();
    }
}
