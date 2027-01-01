package database;

import java.sql.Connection;
import java.sql.SQLException;

// Pekerjaan yang membutuhkan koneksi dan menghasilkan nilai bertipe T.
// @FunctionalInterface berarti interface ini dapat ditulis sebagai lambda.
@FunctionalInterface
public interface OperasiDatabase<T> {

    T jalankan(Connection koneksi) throws SQLException;
}
