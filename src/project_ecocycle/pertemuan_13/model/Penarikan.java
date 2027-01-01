package project_ecocycle.pertemuan_13.model;

import java.time.LocalDateTime;

// Uang yang diambil nasabah dari saldonya. record cocok untuk data yang tidak
// berubah lagi, karena penarikan yang sudah dicatat memang tidak dapat diedit.
public record Penarikan(
        Nasabah nasabah, long jumlah, String keterangan, LocalDateTime tanggal) {
}
