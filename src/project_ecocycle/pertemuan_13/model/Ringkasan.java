package project_ecocycle.pertemuan_13.model;

// Jumlah setoran, total berat, dan total nilai dari sekelompok setoran
public record Ringkasan(int jumlahSetoran, double totalBerat, long totalNilai) {

    public static final Ringkasan KOSONG = new Ringkasan(0, 0, 0);

    public static Ringkasan dari(SetoranSampah setoran) {
        return new Ringkasan(1, setoran.getBerat(), setoran.hitungNilaiSetoran());
    }

    // Objek record tidak dapat diubah, jadi hasil penjumlahannya objek baru
    public Ringkasan tambah(Ringkasan lain) {
        return new Ringkasan(
            jumlahSetoran + lain.jumlahSetoran,
            totalBerat + lain.totalBerat,
            totalNilai + lain.totalNilai
        );
    }
}
