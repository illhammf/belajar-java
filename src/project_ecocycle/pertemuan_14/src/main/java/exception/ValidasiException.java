package exception;

// Dilempar ketika data yang dimasukkan pengguna tidak memenuhi aturan.
// Pesannya ditulis untuk pengguna, sehingga dapat langsung ditampilkan.
public class ValidasiException extends IllegalArgumentException {

    public ValidasiException(String pesan) {
        super(pesan);
    }
}
