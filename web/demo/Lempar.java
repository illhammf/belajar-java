public class Lempar {
    static void periksaUmur(int umur) {
        if (umur < 17) {   //# {umur} kurang dari 17. ## Umur memenuhi syarat.
            throw new IllegalArgumentException("Umur minimal 17");   //# Exception dibuat lalu dilempar. Method ini langsung berhenti.
        }
    }

    static void daftar(String nama, int umur) {
        periksaUmur(umur);   //# `daftar` meminta `periksaUmur` memeriksa dulu.
        System.out.println(nama + " terdaftar");
    }

    public static void main(String[] args) {
        try {
            daftar("Ilham", 15);   //# Memanggil `daftar` dengan umur 15.
        } catch (IllegalArgumentException e) {   //# Exception melewati `daftar` yang tidak menangkapnya, lalu sampai di `catch` ini. Lihat, dua kotak di stack langsung hilang.
            System.out.println("Gagal: " + e.getMessage());   //# Pesan dari tempat kesalahan terjadi bisa dibaca di sini.
        }
    }
}
