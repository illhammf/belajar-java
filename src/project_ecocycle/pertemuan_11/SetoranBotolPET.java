package project_ecocycle.pertemuan_11;

// Subclass dari SetoranPlastik.
public class SetoranBotolPET extends SetoranPlastik { 
    // Constructor untuk menginisialisasi objek SetoranBotolPET
    private String kodeResin;

    public SetoranBotolPET(
            String namaNasabah,
            double berat,
            double hargaPerKg,
            String kodeResin) {

        super(namaNasabah, berat, hargaPerKg, "Botol PET");
        setKodeResin(kodeResin);
    }

    public String getKodeResin() {
        return kodeResin;
    }

    public void setKodeResin(String kodeResin) {
        if (kodeResin != null && !kodeResin.isBlank()) {
            this.kodeResin = kodeResin;
        }
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("=== SETORAN BOTOL PET ===");
        super.tampilkanInformasi();
        System.out.println("Kode Resin: " + kodeResin);
    }

    @Override
    public void prosesDaurUlang() {
        System.out.println(
                "Botol PET dipilah, dibersihkan, dan diproses menjadi serpihan plastik untuk didaur ulang."
        );
    }
}

/*
Hubungan pewarisannya:
SetoranSampah
      |
      v
SetoranPlastik
      |
      v
SetoranBotolPET

- SetoranBotolPET mendapatkan fitur dari SetoranPlastik, sekaligus mewarisi fitur yang berasal dari SetoranSampah.
- Selain itu, SetoranBotolPET juga mewarisi implementasi interface DapatDidaurUlang dari SetoranPlastik, 
  lalu melakukan overriding terhadap method prosesDaurUlang().
- Inilah contoh Multilevel Inheritance.
*/
