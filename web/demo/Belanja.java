import java.util.ArrayList;

public class Belanja {
    public static void main(String[] args) {
        ArrayList<String> daftar = new ArrayList<>();   //# Daftar kosong. Ukurannya tidak perlu ditentukan.
        daftar.add("Beras");   //# `add` menaruh data di posisi paling akhir.
        daftar.add("Telur");   //# Data kedua mendapat index 1.
        daftar.add("Gula");   //# Ukurannya bertambah sendiri.
        daftar.add(1, "Minyak");   //# Disisipkan di index 1. Data setelahnya bergeser.
        daftar.set(0, "Beras 5 kg");   //# `set` mengganti isi index 0.
        daftar.remove("Telur");   //# `Telur` dihapus. Data setelahnya maju mengisi tempat kosong.
        System.out.println(daftar);   //# Seluruh isinya bisa langsung dicetak.
        System.out.println(daftar.size() + " barang");   //# `size()` memberi jumlah data saat ini.
    }
}
