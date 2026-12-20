package project_ecocycle.pertemuan_12;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class EcoCycle {

    private static final Scanner input = new Scanner(System.in);

    // Menyimpan seluruh transaksi setoran.
    private static final ArrayList<SetoranSampah> daftarSetoran =
            new ArrayList<>();

    // Menyimpan data nasabah tanpa duplikasi nama.
    private static final Set<Nasabah> daftarNasabah =
            new HashSet<>();

    // Antrean setoran yang belum diproses.
    private static final Queue<SetoranSampah> antreanDaurUlang =
            new LinkedList<>();

    // Menyimpan riwayat setoran terbaru.
    private static final Deque<SetoranSampah> riwayatSetoran =
            new ArrayDeque<>();

    // Menyimpan total nilai setoran berdasarkan jenis sampah.
    private static final Map<String, Double> ringkasanNilai =
            new HashMap<>();

    // Menyimpan jumlah transaksi berdasarkan jenis sampah.
    private static final Map<String, Integer> ringkasanJumlah =
            new HashMap<>();

    public static void main(String[] args) {
        jalankanAplikasi(); // Memulai aplikasi EcoCycle.
    }

    // Fungsi utama untuk menjalankan aplikasi EcoCycle.
    static void jalankanAplikasi() {

        int pilihan;

        do { // Looping menu utama hingga pengguna memilih keluar.
            tampilkanJudul();
            tampilkanMenu();

            pilihan = bacaInteger("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahSetoran();
                    break;

                case 2:
                    tampilkanSemuaSetoran();
                    break;

                case 3:
                    prosesAntreanDaurUlang();
                    break;

                case 4:
                    tampilkanRingkasan();
                    break;

                case 5:
                    tampilkanDaftarNasabah();
                    break;

                case 6:
                    tampilkanRiwayatSetoran();
                    break;

                case 7:
                    editNasabah();
                    break;

                case 8:
                    editSetoran();
                    break;

                case 9:
                    System.out.println(
                            "\nTerima kasih telah menggunakan EcoCycle!"
                    );
                    break;

                default:
                    System.out.println("\nPilihan tidak valid!");
            }

            if (pilihan != 9) { // Jika bukan keluar, tunggu pengguna menekan Enter sebelum kembali ke menu.
                System.out.println("\nTekan Enter untuk melanjutkan...");
                input.nextLine();
            }

        } while (pilihan != 9);

        input.close();
    }

    static void tampilkanJudul() {
        System.out.println("\n====================================");
        System.out.println("       EcoCycle - Bank Sampah");
        System.out.println("          Pertemuan 12");
        System.out.println("====================================");
    }

    static void tampilkanMenu() {
        System.out.println("\n========== MENU UTAMA ==========");
        System.out.println("1. Tambah Setoran");
        System.out.println("2. Lihat Semua Setoran");
        System.out.println("3. Proses Antrean Daur Ulang");
        System.out.println("4. Ringkasan Setoran");
        System.out.println("5. Daftar Nasabah");
        System.out.println("6. Riwayat Setoran Terbaru");
        System.out.println("7. Edit Data Nasabah");
        System.out.println("8. Edit Setoran");
        System.out.println("9. Keluar");
        System.out.println("================================");
    }

    // ==========================================
    // TAMBAH SETORAN
    // ==========================================

    static void tambahSetoran() {

        try {
            System.out.println("\n====== TAMBAH SETORAN ======");
            System.out.println("1. Sampah Kertas");
            System.out.println("2. Sampah Plastik");
            System.out.println("3. Botol PET");

            int jenis = bacaInteger("Pilih jenis setoran: ");

            if (jenis < 1 || jenis > 3) {
                throw new IllegalArgumentException(
                        "Jenis setoran tidak tersedia."
                );
            }

            String kategori = switch (jenis) {
                case 1 -> "Kertas";
                case 2 -> "Plastik";
                default -> "Botol PET";
            };

            JenisSampah pilihanJenis = pilihJenis(kategori);
            Nasabah nasabah = bacaNasabah();

            double berat = bacaDouble("Berat Sampah (kg): ");
            double harga = bacaHarga(pilihanJenis.hargaPerKg());

            SetoranSampah setoran = buatSetoran(
                    kategori, nasabah, berat, harga, pilihanJenis.nama()
            );

            // Menyimpan transaksi ke ArrayList.
            daftarSetoran.add(setoran);

            // Menambahkan nasabah ke HashSet. Nasabah lama tidak terduplikasi.
            daftarNasabah.add(nasabah);

            // Menambahkan transaksi ke antrean Queue.
            antreanDaurUlang.offer(setoran);

            // Menambahkan transaksi terbaru ke Deque.
            riwayatSetoran.addFirst(setoran);

            // Memperbarui ringkasan Map.
            catatRingkasan(setoran);

            System.out.println("\nSetoran berhasil ditambahkan!");
            System.out.println(
                    "Nilai Setoran: Rp" +
                    formatRupiah(setoran.hitungNilaiSetoran())
            );

            System.out.println(
                    "Posisi antrean: " + antreanDaurUlang.size()
            );

        } catch (IllegalArgumentException e) { // Menangkap kesalahan input dan menampilkan pesan error.

            System.out.println("\nGagal menambahkan setoran!");
            System.out.println("Penyebab: " + e.getMessage());

        } finally {

            System.out.println(
                    "\n--- Proses penambahan setoran selesai ---"
            );
        }
    }

    // Fungsi untuk membuat objek SetoranSampah berdasarkan jenis yang dipilih.
    static SetoranSampah buatSetoran(
            String kategori,
            Nasabah nasabah,
            double berat,
            double harga,
            String namaJenis
    ) {

        return switch (kategori) {
            case "Kertas" -> new SetoranKertas(
                    nasabah, berat, harga, namaJenis
            );

            case "Plastik" -> new SetoranPlastik(
                    nasabah, berat, harga, namaJenis
            );

            case "Botol PET" -> new SetoranBotolPET(
                    nasabah, berat, harga, namaJenis
            );

            default -> throw new IllegalArgumentException(
                    "Jenis setoran tidak dikenal."
            );
        };
    }

    // Menambahkan satu setoran ke ringkasan Map.
    static void catatRingkasan(SetoranSampah setoran) {

        String kategori = tentukanKategori(setoran);

        ringkasanNilai.merge(
                kategori,
                setoran.hitungNilaiSetoran(),
                Double::sum
        );

        ringkasanJumlah.merge(
                kategori,
                1,
                Integer::sum
        );
    }

    // ==========================================
    // MEMILIH JENIS SAMPAH
    // ==========================================

    static void tampilkanPilihanJenis(String kategori) {

        System.out.println("\nPilihan jenis " + kategori + ":");

        int nomor = 1;

        for (JenisSampah jenis : KatalogSampah.ambilDaftar(kategori)) {

            String harga = jenis.hargaPerKg() == null
                    ? ""
                    : "Rp" + formatRupiah(jenis.hargaPerKg()) + "/kg";

            System.out.println(String.format(
                    "%d. %-33s %s", nomor++, jenis.nama(), harga
            ).stripTrailing());
        }
    }

    static JenisSampah pilihJenis(String kategori) {

        tampilkanPilihanJenis(kategori);

        int jumlah = KatalogSampah.ambilDaftar(kategori).size();

        return ambilJenis(
                kategori, bacaPilihan("Pilih jenis: ", 1, jumlah)
        );
    }

    // Mengambil jenis dari katalog, atau meminta nama jenis jika "Lainnya".
    static JenisSampah ambilJenis(String kategori, int nomor) {

        JenisSampah jenis =
                KatalogSampah.ambilDaftar(kategori).get(nomor - 1);

        if (jenis != KatalogSampah.LAINNYA) {
            return jenis;
        }

        while (true) {
            System.out.print("Nama jenis " + kategori + ": ");
            String nama = input.nextLine().trim();

            if (!nama.isEmpty()) {
                return new JenisSampah(nama, null);
            }

            System.out.println("Nama jenis tidak boleh kosong!");
        }
    }

    // ==========================================
    // DATA NASABAH
    // ==========================================

    // Memakai data nasabah lama jika namanya sudah terdaftar.
    static Nasabah bacaNasabah() {

        System.out.print("\nNama Nasabah: ");
        String nama = input.nextLine();

        Nasabah terdaftar = cariNasabah(nama);

        if (terdaftar != null) {
            System.out.println(
                    "Nasabah sudah terdaftar, data lama digunakan."
            );
            return terdaftar;
        }

        // Nama divalidasi lebih dulu sebelum meminta data lainnya.
        Nasabah nasabah = new Nasabah(nama, "", "");

        System.out.print("No. HP [Enter = kosong]: ");
        nasabah.setNoHp(input.nextLine());

        System.out.print("Alamat [Enter = kosong]: ");
        nasabah.setAlamat(input.nextLine());

        return nasabah;
    }

    // Mengembalikan null jika nama belum terdaftar.
    static Nasabah cariNasabah(String nama) {

        for (Nasabah nasabah : daftarNasabah) {
            if (nasabah.bernama(nama)) {
                return nasabah;
            }
        }

        return null;
    }

    // HashSet tidak memiliki urutan, jadi datanya disalin ke ArrayList
    // lalu diurutkan berdasarkan nama.
    static List<Nasabah> urutkanNasabah() {

        List<Nasabah> hasil = new ArrayList<>(daftarNasabah);

        hasil.sort(Comparator.comparing(
                Nasabah::getNama, String.CASE_INSENSITIVE_ORDER
        ));

        return hasil;
    }

    // ==========================================
    // EDIT DATA NASABAH
    // ==========================================

    static void editNasabah() {

        System.out.println("\n====== EDIT DATA NASABAH ======");

        if (daftarNasabah.isEmpty()) {
            System.out.println("Belum ada nasabah.");
            return;
        }

        List<Nasabah> pilihan = urutkanNasabah();

        for (int i = 0; i < pilihan.size(); i++) {
            System.out.println((i + 1) + ". " + pilihan.get(i).getNama());
        }

        int nomor = bacaPilihan(
                "Pilih nasabah [0 = batal]: ", 0, pilihan.size()
        );

        if (nomor == 0) {
            System.out.println("Edit dibatalkan.");
            return;
        }

        Nasabah nasabah = pilihan.get(nomor - 1);

        System.out.println();
        nasabah.tampilkanInformasi();
        System.out.println(
                "\nTekan Enter jika data tidak ingin diubah."
        );
        System.out.println(
                "Isi tanda - untuk mengosongkan No. HP atau alamat."
        );

        try {
            // Objek sementara memastikan semua data valid
            // sebelum data asli diubah.
            Nasabah dataBaru = new Nasabah(
                    bacaTeks("Nama baru: ", nasabah.getNama()),
                    bacaTeks("No. HP baru: ", nasabah.getNoHp()),
                    bacaTeks("Alamat baru: ", nasabah.getAlamat())
            );

            Nasabah pemilikNama = cariNasabah(dataBaru.getNama());

            if (pemilikNama != null && pemilikNama != nasabah) {
                throw new IllegalArgumentException(
                        "Nama sudah dipakai nasabah lain."
                );
            }

            // Nama menentukan posisi objek di HashSet, sehingga objek
            // dikeluarkan dulu dan dimasukkan kembali setelah diubah.
            daftarNasabah.remove(nasabah);
            nasabah.setNama(dataBaru.getNama());
            nasabah.setNoHp(dataBaru.getNoHp());
            nasabah.setAlamat(dataBaru.getAlamat());
            daftarNasabah.add(nasabah);

            System.out.println("\nData nasabah berhasil diubah!");
            nasabah.tampilkanInformasi();

        } catch (IllegalArgumentException e) {

            System.out.println("\nGagal mengubah data nasabah!");
            System.out.println("Penyebab: " + e.getMessage());
        }
    }

    // ==========================================
    // EDIT SETORAN
    // ==========================================

    static void editSetoran() {

        System.out.println("\n====== EDIT SETORAN ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada data setoran.");
            return;
        }

        for (int i = 0; i < daftarSetoran.size(); i++) {

            SetoranSampah data = daftarSetoran.get(i);

            System.out.println(
                    (i + 1) + ". " + data.getNamaNasabah() +
                    " | " + tentukanKategori(data) +
                    " | " + data.getBerat() + " kg" +
                    " | Rp" + formatRupiah(data.hitungNilaiSetoran())
            );
        }

        int nomor = bacaPilihan(
                "Pilih setoran [0 = batal]: ", 0, daftarSetoran.size()
        );

        if (nomor == 0) {
            System.out.println("Edit dibatalkan.");
            return;
        }

        SetoranSampah setoran = daftarSetoran.get(nomor - 1);
        String kategori = tentukanKategori(setoran);

        System.out.println();
        tampilkanSetoran(setoran);

        try {
            tampilkanPilihanJenis(kategori);

            int nomorJenis = bacaPilihan(
                    "Pilih jenis baru [0 = tidak diubah]: ",
                    0,
                    KatalogSampah.ambilDaftar(kategori).size()
            );

            JenisSampah jenisBaru = nomorJenis == 0
                    ? null
                    : ambilJenis(kategori, nomorJenis);

            double berat = bacaDouble(
                    "Berat Sampah (kg) [Enter = " +
                    setoran.getBerat() + "]: ",
                    setoran.getBerat()
            );

            // Jika jenis diganti, harga acuan jenis baru yang ditawarkan.
            boolean adaHargaAcuan =
                    jenisBaru != null && jenisBaru.hargaPerKg() != null;

            double harga = bacaHarga(
                    adaHargaAcuan
                            ? jenisBaru.hargaPerKg()
                            : Double.valueOf(setoran.getHargaPerKg())
            );

            // Objek sementara memastikan berat dan harga valid
            // sebelum data asli diubah.
            new SetoranSampah(setoran.getNasabah(), berat, harga);

            if (jenisBaru != null) {
                ubahJenis(setoran, jenisBaru.nama());
            }

            setoran.setBerat(berat);
            setoran.setHargaPerKg(harga);
            hitungUlangRingkasan();

            System.out.println("\nSetoran berhasil diubah!");
            tampilkanSetoran(setoran);

        } catch (IllegalArgumentException e) {

            System.out.println("\nGagal mengubah setoran!");
            System.out.println("Penyebab: " + e.getMessage());
        }
    }

    static void ubahJenis(SetoranSampah setoran, String namaJenis) {

        // Botol PET diperiksa lebih dulu karena merupakan turunan Plastik.
        if (setoran instanceof SetoranBotolPET botol) {
            botol.setWarnaBotol(namaJenis);
        } else if (setoran instanceof SetoranPlastik plastik) {
            plastik.setJenisPlastik(namaJenis);
        } else if (setoran instanceof SetoranKertas kertas) {
            kertas.setJenisKertas(namaJenis);
        }
    }

    // Menyusun ulang ringkasan setelah ada setoran yang diedit.
    static void hitungUlangRingkasan() {

        ringkasanNilai.clear();
        ringkasanJumlah.clear();

        for (SetoranSampah setoran : daftarSetoran) {
            catatRingkasan(setoran);
        }
    }

    // ==========================================
    // MENENTUKAN KATEGORI SETORAN
    // ==========================================

    static String tentukanKategori(SetoranSampah setoran) {

        if (setoran instanceof SetoranBotolPET) {
            return "Botol PET";
        }

        if (setoran instanceof SetoranPlastik) {
            return "Plastik";
        }

        if (setoran instanceof SetoranKertas) {
            return "Kertas";
        }

        return "Lainnya";
    }

    // ==========================================
    // MENAMPILKAN SEMUA SETORAN
    // ==========================================

    static void tampilkanSemuaSetoran() {

        System.out.println("\n====== DAFTAR SETORAN ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada data setoran.");
            return;
        }

        // Iterator digunakan untuk menelusuri ArrayList.
        Iterator<SetoranSampah> iterator =
                daftarSetoran.iterator();

        int nomor = 1;

        while (iterator.hasNext()) {

            SetoranSampah setoran = iterator.next();

            System.out.println("\nSetoran ke-" + nomor++);
            tampilkanSetoran(setoran);
        }
    }

    static void tampilkanSetoran(SetoranSampah setoran) {
        setoran.tampilkanInformasi();
    }

    // ==========================================
    // PROSES ANTREAN DAUR ULANG
    // ==========================================

    static void prosesAntreanDaurUlang() {

        System.out.println("\n====== ANTREAN DAUR ULANG ======");

        if (antreanDaurUlang.isEmpty()) {
            System.out.println("Tidak ada setoran dalam antrean.");
            return;
        }

        System.out.println(
                "Jumlah setoran dalam antrean: " +
                antreanDaurUlang.size()
        );

        while (!antreanDaurUlang.isEmpty()) {

            // Mengambil transaksi paling depan.
            SetoranSampah setoran = antreanDaurUlang.poll();

            System.out.println("\nNasabah: " +
                    setoran.getNamaNasabah());

            System.out.println(
                    "Jenis: " + tentukanKategori(setoran)
            );

            if (setoran instanceof DapatDidaurUlang material) {
                material.prosesDaurUlang();
            }

            System.out.println("Status: Selesai diproses.");
        }

        System.out.println("\nSeluruh antrean berhasil diproses.");
    }

    // ==========================================
    // RINGKASAN SETORAN
    // ==========================================

    static void tampilkanRingkasan() {

        System.out.println("\n====== RINGKASAN SETORAN ======");

        if (daftarSetoran.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        double totalSetoran = 0;

        for (SetoranSampah setoran : daftarSetoran) {
            totalSetoran += setoran.hitungNilaiSetoran();
        }

        System.out.println("\nRincian berdasarkan kategori:");

        // Entry untuk mengakses key dan value Map.
        for (Map.Entry<String, Double> data :
                ringkasanNilai.entrySet()) {

            String kategori = data.getKey();
            double nilai = data.getValue();

            int jumlah = ringkasanJumlah.get(kategori);

            System.out.println("\nKategori       : " + kategori);
            System.out.println("Jumlah Setoran : " + jumlah);
            System.out.println(
                    "Total Nilai    : Rp" + formatRupiah(nilai)
            );
        }

        System.out.println("\n--------------------------------");
        System.out.println(
                "Jumlah Transaksi : " + daftarSetoran.size()
        );

        System.out.println(
                "Total Nasabah    : " + daftarNasabah.size()
        );

        System.out.println(
                "Antrean Tersisa  : " + antreanDaurUlang.size()
        );

        System.out.println(
                "Total Nilai      : Rp" +
                formatRupiah(totalSetoran)
        );
    }

    // ==========================================
    // DAFTAR NASABAH
    // ==========================================

    static void tampilkanDaftarNasabah() {

        System.out.println("\n====== DAFTAR NASABAH ======");

        if (daftarNasabah.isEmpty()) {
            System.out.println("Belum ada nasabah.");
            return;
        }

        System.out.println(
                "Jumlah nasabah unik: " + daftarNasabah.size()
        );

        int nomor = 1;

        for (Nasabah nasabah : urutkanNasabah()) {
            System.out.println("\nNasabah ke-" + nomor++);
            nasabah.tampilkanInformasi();
        }
    }

    // ==========================================
    // RIWAYAT SETORAN TERBARU
    // ==========================================

    static void tampilkanRiwayatSetoran() {

        System.out.println("\n====== RIWAYAT SETORAN TERBARU ======");

        if (riwayatSetoran.isEmpty()) {
            System.out.println("Belum ada riwayat setoran.");
            return;
        }

        int nomor = 1;

        // Deque menyimpan setoran terbaru di bagian depan.
        for (SetoranSampah setoran : riwayatSetoran) {

            System.out.println("\nRiwayat ke-" + nomor++);
            System.out.println(
                    "Nasabah: " + setoran.getNamaNasabah()
            );

            System.out.println(
                    "Kategori: " + tentukanKategori(setoran)
            );

            System.out.println(
                    "Nilai: Rp" +
                    formatRupiah(setoran.hitungNilaiSetoran())
            );
        }
    }

    // ==========================================
    // INPUT DAN FORMAT
    // ==========================================

    static int bacaInteger(String pesan) {

        while (true) {
            try {
                System.out.print(pesan);

                return Integer.parseInt(
                        input.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus berupa bilangan bulat!"
                );
            }
        }
    }

    // Membaca nomor pilihan dan mengulang jika di luar batas.
    static int bacaPilihan(String pesan, int minimum, int maksimum) {

        while (true) {
            int pilihan = bacaInteger(pesan);

            if (pilihan >= minimum && pilihan <= maksimum) {
                return pilihan;
            }

            System.out.println(
                    "Pilih nomor " + minimum + " sampai " + maksimum + "!"
            );
        }
    }

    // Membaca teks. Enter berarti memakai nilai lama.
    static String bacaTeks(String pesan, String nilaiLama) {

        System.out.print(pesan);
        String teks = input.nextLine();

        return teks.isBlank() ? nilaiLama : teks;
    }

    static double bacaDouble(String pesan) {
        return bacaDouble(pesan, null);
    }

    // Enter berarti memakai nilaiAwal. Isi null jika input wajib diisi.
    static double bacaDouble(String pesan, Double nilaiAwal) {

        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();

            if (teks.isEmpty() && nilaiAwal != null) {
                return nilaiAwal;
            }

            try {
                return ubahKeAngka(teks);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus berupa angka yang valid!"
                );
            }
        }
    }

    // Membaca harga. Penulisan ribuan seperti 2.500 dibaca 2500.
    static double bacaHarga(Double hargaAwal) {

        String pesan = hargaAwal == null
                ? "Harga per Kg (Rp): "
                : "Harga per Kg [Enter = Rp" +
                  formatRupiah(hargaAwal) + "]: ";

        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();

            if (teks.isEmpty() && hargaAwal != null) {
                return hargaAwal;
            }

            if (teks.matches("\\d{1,3}([.,]\\d{3})+")) {
                teks = teks.replaceAll("[.,]", "");
            }

            try {
                return ubahKeAngka(teks);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Input harus berupa angka yang valid!"
                );
            }
        }
    }

    static double ubahKeAngka(String teks) {

        double nilai = Double.parseDouble(teks.replace(',', '.'));

        if (!Double.isFinite(nilai)) {
            throw new NumberFormatException(
                    "Nilai harus berupa angka terbatas."
            );
        }

        return nilai;
    }

    // Fungsi untuk memformat angka menjadi format Rupiah.
    static String formatRupiah(double nilai) {
        return String.format("%,.0f", nilai).replace(',', '.');
    }
}