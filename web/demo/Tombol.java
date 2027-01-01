public class Tombol {   //-
    private Runnable aksi;

    void saatDiklik(Runnable aksi) {
        this.aksi = aksi;   //# Tombol menyimpan titipan kode itu. Belum dijalankan, hanya dicatat.
    }

    void klik() {
        System.out.println("(klik)");   //# Pengguna menekan tombol.
        aksi.run();   //# Tombol menjalankan kode yang tadi dititipkan. >> Kode titipan sudah selesai.
    }

    public static void main(String[] args) {
        Tombol simpan = new Tombol();   //# Sebuah tombol dibuat. Belum ada tindakan yang dipasang.
        simpan.saatDiklik(() -> {   //# Menitipkan potongan kode (lambda) kepada tombol.
            System.out.println("Data tersimpan");   //# Baru sekarang isi lambda dijalankan, karena tombolnya diklik.
        });
        System.out.println("Menunggu...");   //# Program lanjut ke bawah. Isi lambda belum berjalan sama sekali.
        simpan.klik();   //# Beberapa saat kemudian, tombolnya ditekan.
    }
}
