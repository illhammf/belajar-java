package project_ecocycle.pertemuan_13.data;

import java.time.LocalDate;
import java.time.LocalDateTime;

import project_ecocycle.pertemuan_13.model.JenisSampah;
import project_ecocycle.pertemuan_13.model.KategoriSampah;
import project_ecocycle.pertemuan_13.model.Nasabah;
import project_ecocycle.pertemuan_13.model.Penarikan;
import project_ecocycle.pertemuan_13.model.Penjemputan;
import project_ecocycle.pertemuan_13.model.SetoranSampah;

// Mengisi aplikasi dengan data latihan melalui tombol "Isi data contoh".
// Tanggalnya dihitung mundur dari hari ini agar grafik selalu terisi.
// Semua nomor HP fiktif.
public final class DataContoh {

    private static final KategoriSampah KERTAS = KategoriSampah.KERTAS;
    private static final KategoriSampah PLASTIK = KategoriSampah.PLASTIK;
    private static final KategoriSampah BOTOL_PET = KategoriSampah.BOTOL_PET;

    private final BankSampah bank;
    private final LocalDateTime sekarang = LocalDateTime.now();

    private DataContoh(BankSampah bank) {
        this.bank = bank;
    }

    public static void isi(BankSampah bank) {
        new DataContoh(bank).isiSemua();
    }

    private void isiSemua() {

        Nasabah ilham = bank.tambahNasabah(
            "Ilham Firmansyah", "081200000001", "Kabupaten Tangerang, Banten");
        Nasabah siti = bank.tambahNasabah(
            "Siti Aminah", "081200000002", "Jl. Kenanga No. 4");
        Nasabah andi = bank.tambahNasabah(
            "Andi Pratama", "081200000003", "Jl. Anggrek No. 21");
        Nasabah dewi = bank.tambahNasabah(
            "Dewi Lestari", "081200000004", "Jl. Mawar No. 8");
        Nasabah rudi = bank.tambahNasabah(
            "Rudi Hartono", "081200000005", "Perum Asri Blok C2");
        Nasabah maya = bank.tambahNasabah(
            "Maya Sari", "", "Jl. Flamboyan No. 17");

        // Dua angka terakhir adalah berapa hari dan berapa menit yang lalu
        setor(ilham, KERTAS, "Kardus", 14.5, 150, 0);
        setor(siti, BOTOL_PET, "Bening", 6.25, 148, 0);
        setor(ilham, PLASTIK, "HDPE - Botol Sampo, Jeriken", 8, 122, 0);
        setor(andi, KERTAS, "Koran", 11.75, 118, 0);
        setor(siti, BOTOL_PET, "Biru Muda", 9.5, 112, 0);
        setor(andi, PLASTIK, "Plastik Campur", 15, 92, 0);
        setor(dewi, KERTAS, "HVS / Kertas Putih", 10, 88, 0);
        setor(ilham, BOTOL_PET, "Bening", 7.2, 84, 0);
        setor(dewi, PLASTIK, "PP - Gelas Plastik, Tutup Botol", 6.4, 61, 0);
        setor(siti, KERTAS, "Buku Bekas", 18, 57, 0);
        setor(rudi, BOTOL_PET, "Hijau", 12.3, 52, 0);
        setor(ilham, KERTAS, "Kardus", 22, 33, 0);
        setor(rudi, PLASTIK, "HDPE - Botol Sampo, Jeriken", 9.1, 27, 0);
        setor(andi, BOTOL_PET, "Bening", 10.5, 24, 0);
        setor(maya, KERTAS, "Majalah", 7.8, 15, 0);
        setor(dewi, BOTOL_PET, "Campur", 13, 9, 0);
        setor(siti, PLASTIK, "PP - Gelas Plastik, Tutup Botol", 5.6, 0, 50);

        // Setoran di atas ditandai selesai, sedangkan empat berikutnya menunggu
        bank.prosesSemua();

        setor(ilham, KERTAS, "Kardus", 16.4, 0, 40);
        setor(maya, BOTOL_PET, "Bening", 8.75, 0, 30);
        setor(rudi, PLASTIK, "LDPE - Kantong Plastik", 3.2, 0, 20);
        setor(dewi, KERTAS, "HVS / Kertas Putih", 6, 0, 10);

        tarik(ilham, 50_000, "Ditarik tunai", 70);
        tarik(siti, 40_000, "Bayar iuran lingkungan", 45);
        tarik(andi, 25_000, "Ditarik tunai", 12);

        bank.selesaikanPenjemputan(jemput(andi, -6, 9, 0, "Kardus dua ikat"));
        jemput(maya, 0, 15, 30, "Hubungi sebelum berangkat");
        jemput(ilham, 1, 9, 0, "");
        jemput(rudi, 3, 13, 0, "Plastik sekitar 10 kg");
    }

    private void setor(Nasabah nasabah, KategoriSampah kategori, String namaJenis,
                       double berat, int hariLalu, int menitLalu) {

        JenisSampah jenis = cariJenis(kategori, namaJenis);

        bank.catatSetoran(SetoranSampah.buat(
            nasabah, jenis, berat, jenis.getHargaPerKg(),
            sekarang.minusDays(hariLalu).minusMinutes(menitLalu)
        ));
    }

    // Katalog mungkin sudah diubah pengguna sebelum data contoh diisi.
    // Jika jenisnya tidak ditemukan, jenis tersebut ditambahkan lagi.
    private JenisSampah cariJenis(KategoriSampah kategori, String nama) {

        for (JenisSampah jenis : bank.ambilKatalog()) {
            if (jenis.getKategori() == kategori && jenis.getNama().equals(nama)) {
                return jenis;
            }
        }

        return bank.tambahJenis(kategori, nama, 2000, true);
    }

    private void tarik(Nasabah nasabah, long jumlah, String keterangan, int hariLalu) {
        bank.catatPenarikan(new Penarikan(
            nasabah, jumlah, keterangan, sekarang.minusDays(hariLalu)
        ));
    }

    private Penjemputan jemput(Nasabah nasabah, int hariLagi, int jam, int menit,
                               String catatan) {

        Penjemputan jadwal = new Penjemputan(
            nasabah, LocalDate.now().plusDays(hariLagi).atTime(jam, menit),
            nasabah.getAlamat(), catatan
        );

        bank.catatPenjemputan(jadwal);
        return jadwal;
    }
}
