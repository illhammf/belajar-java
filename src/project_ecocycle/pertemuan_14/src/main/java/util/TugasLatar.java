package util;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

import javafx.concurrent.Task;

// Menjalankan pekerjaan database di thread terpisah.
//
// JavaFX memakai satu thread untuk menggambar tampilan. Jika thread itu dipakai
// menunggu database, jendela akan macet. Karena itu, pekerjaan dikerjakan di
// thread lain, lalu hasilnya dikembalikan ke thread JavaFX oleh Task.
public final class TugasLatar {

    // Satu thread berarti pekerjaan dikerjakan berurutan sesuai permintaan.
    // Daemon berarti thread ini ikut berhenti ketika aplikasi ditutup.
    private static final ExecutorService PEKERJA =
        Executors.newSingleThreadExecutor(tugas -> {
            Thread thread = new Thread(tugas, "ecocycle-database");
            thread.setDaemon(true);
            return thread;
        });

    private TugasLatar() {
    }

    // pekerjaan : dijalankan di thread terpisah
    // berhasil  : dijalankan di thread JavaFX, aman mengubah tampilan
    // gagal     : dijalankan di thread JavaFX jika terjadi exception
    public static <T> void jalankan(Callable<T> pekerjaan,
                                    Consumer<T> berhasil,
                                    Consumer<Throwable> gagal) {

        Task<T> tugas = new Task<>() {
            @Override
            protected T call() throws Exception {
                return pekerjaan.call();
            }
        };

        tugas.setOnSucceeded(event -> berhasil.accept(tugas.getValue()));
        tugas.setOnFailed(event -> gagal.accept(tugas.getException()));

        PEKERJA.execute(tugas);
    }
}
