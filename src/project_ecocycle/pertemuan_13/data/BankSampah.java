package project_ecocycle.pertemuan_13.data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import project_ecocycle.pertemuan_13.model.JenisSampah;
import project_ecocycle.pertemuan_13.model.KategoriSampah;
import project_ecocycle.pertemuan_13.model.Nasabah;
import project_ecocycle.pertemuan_13.model.Penarikan;
import project_ecocycle.pertemuan_13.model.Penjemputan;
import project_ecocycle.pertemuan_13.model.Ringkasan;
import project_ecocycle.pertemuan_13.model.SetoranSampah;
import project_ecocycle.pertemuan_13.model.StatusPenjemputan;
import project_ecocycle.pertemuan_13.model.TransaksiSaldo;

// Menyimpan seluruh data EcoCycle dan menjaga aturannya.
// Class ini tidak mengenal Swing sama sekali: halaman memanggil method di sini,
// lalu menampilkan hasilnya. Aturan yang dilanggar dilaporkan melalui
// IllegalArgumentException, sama seperti Pertemuan 11 dan 12.
public class BankSampah {

    // Collections dari Pertemuan 12
    private final List<SetoranSampah> daftarSetoran = new ArrayList<>();
    private final Set<Nasabah> daftarNasabah = new HashSet<>();
    private final Queue<SetoranSampah> antreanDaurUlang = new LinkedList<>();
    private final Deque<SetoranSampah> riwayatSetoran = new ArrayDeque<>();

    // Data baru pada Pertemuan 13
    private final List<JenisSampah> katalog = new ArrayList<>(KatalogAwal.buat());
    private final List<Penarikan> daftarPenarikan = new ArrayList<>();
    private final List<Penjemputan> daftarPenjemputan = new ArrayList<>();

    // ==========================================
    // NASABAH
    // ==========================================

    // HashSet tidak memiliki urutan, jadi datanya disalin ke ArrayList
    // lalu diurutkan berdasarkan nama.
    public List<Nasabah> ambilNasabah() {

        List<Nasabah> hasil = new ArrayList<>(daftarNasabah);
        hasil.sort(Comparator.comparing(
            Nasabah::getNama, String.CASE_INSENSITIVE_ORDER
        ));
        return hasil;
    }

    // add() pada Set bernilai false jika datanya sudah ada
    public Nasabah tambahNasabah(String nama, String noHp, String alamat) {

        Nasabah nasabah = new Nasabah(nama, noHp, alamat);

        if (!daftarNasabah.add(nasabah)) {
            throw new IllegalArgumentException(
                "Nama tersebut sudah terdaftar. Gunakan nama lain."
            );
        }

        return nasabah;
    }

    public void ubahNasabah(Nasabah nasabah, String nama, String noHp, String alamat) {

        // Objek sementara memastikan semua data valid sebelum data asli diubah
        Nasabah dataBaru = new Nasabah(nama, noHp, alamat);

        if (!dataBaru.equals(nasabah) && daftarNasabah.contains(dataBaru)) {
            throw new IllegalArgumentException(
                "Nama tersebut sudah terdaftar. Gunakan nama lain."
            );
        }

        // Nama menentukan posisi objek di HashSet, sehingga objek dikeluarkan
        // dulu dan dimasukkan kembali setelah diubah.
        daftarNasabah.remove(nasabah);
        nasabah.setNama(dataBaru.getNama());
        nasabah.setNoHp(dataBaru.getNoHp());
        nasabah.setAlamat(dataBaru.getAlamat());
        daftarNasabah.add(nasabah);
    }

    // Nasabah yang memiliki riwayat tidak dihapus agar catatannya tetap lengkap
    public void hapusNasabah(Nasabah nasabah) {

        boolean dipakai =
            daftarSetoran.stream().anyMatch(s -> s.getNasabah() == nasabah)
            || daftarPenarikan.stream().anyMatch(p -> p.nasabah() == nasabah)
            || daftarPenjemputan.stream().anyMatch(p -> p.getNasabah() == nasabah);

        if (dipakai) {
            throw new IllegalArgumentException(
                nasabah.getNama() + " masih memiliki setoran, penarikan, atau "
                + "penjemputan, sehingga tidak dapat dihapus."
            );
        }

        daftarNasabah.remove(nasabah);
    }

    // ==========================================
    // KATALOG JENIS SAMPAH
    // ==========================================

    // Diurutkan menurut kategori, lalu menurut nama
    public List<JenisSampah> ambilKatalog() {

        List<JenisSampah> hasil = new ArrayList<>(katalog);
        hasil.sort(
            Comparator.comparing(JenisSampah::getKategori)
                .thenComparing(JenisSampah::getNama, String.CASE_INSENSITIVE_ORDER)
        );
        return hasil;
    }

    public JenisSampah tambahJenis(KategoriSampah kategori, String nama,
                                   long harga, boolean aktif) {

        JenisSampah jenis = new JenisSampah(kategori, nama, harga, aktif);
        pastikanJenisUnik(jenis, null);
        katalog.add(jenis);
        return jenis;
    }

    public void ubahJenis(JenisSampah jenis, String nama, long harga, boolean aktif) {

        JenisSampah dataBaru =
            new JenisSampah(jenis.getKategori(), nama, harga, aktif);

        pastikanJenisUnik(dataBaru, jenis);
        jenis.ubah(nama, harga, aktif);
    }

    private void pastikanJenisUnik(JenisSampah baru, JenisSampah kecuali) {

        for (JenisSampah jenis : katalog) {
            if (jenis != kecuali
                    && jenis.getKategori() == baru.getKategori()
                    && jenis.getNama().equalsIgnoreCase(baru.getNama())) {
                throw new IllegalArgumentException(
                    jenis.getNama() + " sudah ada di kategori "
                    + jenis.getKategori() + "."
                );
            }
        }
    }

    public void hapusJenis(JenisSampah jenis) {

        for (SetoranSampah setoran : daftarSetoran) {
            if (setoran.getJenis() == jenis) {
                throw new IllegalArgumentException(
                    jenis.getNama() + " sudah dipakai pada setoran, sehingga tidak "
                    + "dapat dihapus. Nonaktifkan melalui tombol Ubah."
                );
            }
        }

        katalog.remove(jenis);
    }

    // ==========================================
    // SETORAN
    // ==========================================

    // Setoran terbaru berada di urutan pertama karena disimpan di depan Deque
    public List<SetoranSampah> ambilSetoran() {
        return new ArrayList<>(riwayatSetoran);
    }

    public SetoranSampah tambahSetoran(Nasabah nasabah, JenisSampah jenis,
                                       double berat, long harga) {

        SetoranSampah setoran =
            SetoranSampah.buat(nasabah, jenis, berat, harga, LocalDateTime.now());

        catatSetoran(setoran);
        return setoran;
    }

    // Tanpa kata public, method ini hanya dapat dipakai di package data.
    // DataContoh memakainya untuk mencatat setoran dengan tanggal lama.
    void catatSetoran(SetoranSampah setoran) {
        daftarSetoran.add(setoran);
        antreanDaurUlang.offer(setoran);
        riwayatSetoran.addFirst(setoran);
    }

    // Tidak perlu mengganti isi collection: daftar, antrean, dan riwayat
    // menunjuk ke objek setoran yang sama.
    public void ubahSetoran(SetoranSampah setoran, JenisSampah jenis,
                            double berat, long harga) {

        pastikanMenunggu(setoran);

        // Objek sementara memeriksa data baru sebelum data asli diubah
        SetoranSampah dataBaru = SetoranSampah.buat(
            setoran.getNasabah(), jenis, berat, harga, setoran.getTanggal()
        );

        pastikanSaldoCukup(
            setoran.getNasabah(),
            dataBaru.hitungNilaiSetoran() - setoran.hitungNilaiSetoran()
        );

        setoran.ubah(jenis, berat, harga);
    }

    public void hapusSetoran(SetoranSampah setoran) {

        pastikanMenunggu(setoran);
        pastikanSaldoCukup(setoran.getNasabah(), -setoran.hitungNilaiSetoran());

        daftarSetoran.remove(setoran);
        antreanDaurUlang.remove(setoran);
        riwayatSetoran.remove(setoran);
    }

    private void pastikanMenunggu(SetoranSampah setoran) {
        if (!setoran.isMenunggu()) {
            throw new IllegalArgumentException(
                "Setoran yang sudah selesai diproses tidak dapat diubah atau dihapus."
            );
        }
    }

    // Nilai setoran bisa saja sudah ditarik oleh nasabah
    private void pastikanSaldoCukup(Nasabah nasabah, long perubahan) {
        if (hitungSaldo(nasabah) + perubahan < 0) {
            throw new IllegalArgumentException(
                "Perubahan ditolak karena saldo " + nasabah.getNama()
                + " akan menjadi minus. Sebagian nilainya sudah ditarik."
            );
        }
    }

    // ==========================================
    // ANTREAN DAUR ULANG
    // ==========================================

    // Salinan antrean, urutannya sesuai waktu masuk (FIFO)
    public List<SetoranSampah> ambilAntrean() {
        return new ArrayList<>(antreanDaurUlang);
    }

    // poll() mengambil elemen terdepan, atau null jika antrean kosong
    public SetoranSampah prosesTerdepan() {

        SetoranSampah setoran = antreanDaurUlang.poll();

        if (setoran == null) {
            throw new IllegalArgumentException("Antrean sudah kosong.");
        }

        setoran.tandaiSelesai();
        return setoran;
    }

    // Memproses seluruh antrean dan mengembalikan jumlahnya
    public int prosesSemua() {

        int jumlah = 0;

        while (!antreanDaurUlang.isEmpty()) {
            prosesTerdepan();
            jumlah++;
        }

        return jumlah;
    }

    // ==========================================
    // SALDO
    // ==========================================

    public long hitungTotalSetoran(Nasabah nasabah) {

        long total = 0;

        for (SetoranSampah setoran : daftarSetoran) {
            if (setoran.getNasabah() == nasabah) {
                total += setoran.hitungNilaiSetoran();
            }
        }

        return total;
    }

    public long hitungTotalPenarikan(Nasabah nasabah) {

        long total = 0;

        for (Penarikan penarikan : daftarPenarikan) {
            if (penarikan.nasabah() == nasabah) {
                total += penarikan.jumlah();
            }
        }

        return total;
    }

    // Saldo tidak disimpan, tetapi selalu dihitung dari catatannya.
    // Karena itu, saldo tidak mungkin berbeda dengan riwayatnya.
    public long hitungSaldo(Nasabah nasabah) {
        return hitungTotalSetoran(nasabah) - hitungTotalPenarikan(nasabah);
    }

    public int hitungJumlahSetoran(Nasabah nasabah) {
        return (int) daftarSetoran.stream()
            .filter(setoran -> setoran.getNasabah() == nasabah)
            .count();
    }

    public void tarikSaldo(Nasabah nasabah, long jumlah, String keterangan) {

        String catatan = keterangan == null ? "" : keterangan.trim();

        if (nasabah == null) {
            throw new IllegalArgumentException("Pilih nasabah terlebih dahulu.");
        }

        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah penarikan harus lebih dari 0.");
        }

        if (catatan.length() > 100) {
            throw new IllegalArgumentException("Keterangan maksimal 100 karakter.");
        }

        long saldo = hitungSaldo(nasabah);

        if (jumlah > saldo) {
            throw new IllegalArgumentException(
                "Saldo tidak cukup. Saldo " + nasabah.getNama()
                + " saat ini " + FormatData.rupiah(saldo) + "."
            );
        }

        catatPenarikan(
            new Penarikan(nasabah, jumlah, catatan, LocalDateTime.now())
        );
    }

    void catatPenarikan(Penarikan penarikan) {
        daftarPenarikan.add(penarikan);
    }

    // Menggabungkan setoran dan penarikan, lalu menghitung saldo setelah
    // setiap transaksi. Hasilnya diurutkan dari yang terbaru.
    public List<TransaksiSaldo> ambilRiwayatSaldo(Nasabah nasabah) {

        List<TransaksiSaldo> transaksi = new ArrayList<>();

        for (SetoranSampah setoran : daftarSetoran) {
            if (setoran.getNasabah() == nasabah) {
                transaksi.add(new TransaksiSaldo(
                    setoran.getTanggal(), "Setoran " + setoran.getJenis().getNama(),
                    setoran.hitungNilaiSetoran(), 0, 0
                ));
            }
        }

        for (Penarikan penarikan : daftarPenarikan) {
            if (penarikan.nasabah() == nasabah) {
                String keterangan = penarikan.keterangan().isEmpty()
                    ? "Penarikan saldo" : penarikan.keterangan();

                transaksi.add(new TransaksiSaldo(
                    penarikan.tanggal(), keterangan, 0, penarikan.jumlah(), 0
                ));
            }
        }

        transaksi.sort(Comparator.comparing(TransaksiSaldo::tanggal));

        // addFirst() membuat transaksi terbaru berada paling atas
        LinkedList<TransaksiSaldo> hasil = new LinkedList<>();
        long saldo = 0;

        for (TransaksiSaldo data : transaksi) {
            saldo += data.masuk() - data.keluar();
            hasil.addFirst(new TransaksiSaldo(
                data.tanggal(), data.keterangan(), data.masuk(), data.keluar(), saldo
            ));
        }

        return hasil;
    }

    // ==========================================
    // PENJEMPUTAN
    // ==========================================

    // Yang masih dijadwalkan tampil lebih dulu, lalu menurut waktunya
    public List<Penjemputan> ambilPenjemputan() {

        List<Penjemputan> hasil = new ArrayList<>(daftarPenjemputan);
        hasil.sort(
            Comparator.comparing(Penjemputan::getStatus)
                .thenComparing(Penjemputan::getJadwal)
        );
        return hasil;
    }

    public Penjemputan tambahPenjemputan(Nasabah nasabah, LocalDateTime jadwal,
                                         String alamat, String catatan) {

        Penjemputan penjemputan = new Penjemputan(nasabah, jadwal, alamat, catatan);
        pastikanBelumLewat(jadwal);
        catatPenjemputan(penjemputan);
        return penjemputan;
    }

    void catatPenjemputan(Penjemputan penjemputan) {
        daftarPenjemputan.add(penjemputan);
    }

    public void ubahPenjemputan(Penjemputan penjemputan, Nasabah nasabah,
                                LocalDateTime jadwal, String alamat, String catatan) {

        pastikanDijadwalkan(penjemputan);
        new Penjemputan(nasabah, jadwal, alamat, catatan);  // Memeriksa data baru
        pastikanBelumLewat(jadwal);
        penjemputan.ubah(nasabah, jadwal, alamat, catatan);
    }

    public void selesaikanPenjemputan(Penjemputan penjemputan) {
        pastikanDijadwalkan(penjemputan);
        penjemputan.setStatus(StatusPenjemputan.SELESAI);
    }

    public void batalkanPenjemputan(Penjemputan penjemputan) {
        pastikanDijadwalkan(penjemputan);
        penjemputan.setStatus(StatusPenjemputan.DIBATALKAN);
    }

    private void pastikanBelumLewat(LocalDateTime jadwal) {
        if (jadwal.toLocalDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Tanggal penjemputan sudah lewat.");
        }
    }

    private void pastikanDijadwalkan(Penjemputan penjemputan) {
        if (!penjemputan.isDijadwalkan()) {
            throw new IllegalArgumentException(
                "Penjemputan yang sudah selesai atau dibatalkan tidak dapat diubah."
            );
        }
    }

    // ==========================================
    // LAPORAN
    // ==========================================

    // Setoran di dalam periode, diurutkan dari yang paling lama
    public List<SetoranSampah> ambilPeriode(LocalDate dari, LocalDate sampai) {

        if (dari.isAfter(sampai)) {
            throw new IllegalArgumentException(
                "Tanggal awal tidak boleh melewati tanggal akhir."
            );
        }

        List<SetoranSampah> hasil = new ArrayList<>();

        for (SetoranSampah setoran : daftarSetoran) {
            LocalDate tanggal = setoran.getTanggal().toLocalDate();

            if (!tanggal.isBefore(dari) && !tanggal.isAfter(sampai)) {
                hasil.add(setoran);
            }
        }

        return hasil;
    }

    // EnumMap menyimpan key sesuai urutan enum, jadi urutan kategorinya tetap.
    // Kategori yang belum memiliki setoran tetap tampil dengan nilai nol.
    public Map<KategoriSampah, Ringkasan> ringkasPerKategori(
            LocalDate dari, LocalDate sampai) {

        Map<KategoriSampah, Ringkasan> hasil = new EnumMap<>(KategoriSampah.class);

        for (KategoriSampah kategori : KategoriSampah.values()) {
            hasil.put(kategori, Ringkasan.KOSONG);
        }

        for (SetoranSampah setoran : ambilPeriode(dari, sampai)) {
            hasil.merge(
                setoran.getKategori(), Ringkasan.dari(setoran), Ringkasan::tambah
            );
        }

        return hasil;
    }

    // merge() menjumlahkan nilainya jika nasabah sudah ada di dalam Map
    public Map<Nasabah, Ringkasan> ringkasPerNasabah(LocalDate dari, LocalDate sampai) {

        Map<Nasabah, Ringkasan> hasil = new HashMap<>();

        for (SetoranSampah setoran : ambilPeriode(dari, sampai)) {
            hasil.merge(
                setoran.getNasabah(), Ringkasan.dari(setoran), Ringkasan::tambah
            );
        }

        return hasil;
    }

    // Nilai setoran setiap bulan. LinkedHashMap menjaga urutan bulannya.
    public Map<YearMonth, Long> ringkasPerBulan(int jumlahBulan) {

        Map<YearMonth, Long> hasil = new LinkedHashMap<>();
        YearMonth bulanIni = YearMonth.now();

        for (int i = jumlahBulan - 1; i >= 0; i--) {
            hasil.put(bulanIni.minusMonths(i), 0L);
        }

        for (SetoranSampah setoran : daftarSetoran) {
            // Setoran di luar rentang bulan tidak memiliki key, jadi diabaikan
            hasil.computeIfPresent(
                YearMonth.from(setoran.getTanggal()),
                (bulan, nilai) -> nilai + setoran.hitungNilaiSetoran()
            );
        }

        return hasil;
    }

    public long hitungSaldoSemuaNasabah() {
        return daftarNasabah.stream().mapToLong(this::hitungSaldo).sum();
    }

    // Jika sudah ada nasabah, berarti ada data yang hilang ketika keluar
    public boolean adaNasabah() {
        return !daftarNasabah.isEmpty();
    }
}
