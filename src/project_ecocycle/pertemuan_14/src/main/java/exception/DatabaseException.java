package exception;

// Dilempar ketika PostgreSQL gagal dihubungi atau menolak perintah.
// Membungkus SQLException agar class lain tidak perlu mengenal JDBC.
public class DatabaseException extends RuntimeException {

    private final String sqlState;

    public DatabaseException(String pesan, String sqlState, Throwable penyebab) {
        super(pesan, penyebab);
        this.sqlState = sqlState;
    }

    // Kode error standar PostgreSQL, misalnya 3D000 = database tidak ada
    public String getSqlState() {
        return sqlState;
    }
}
