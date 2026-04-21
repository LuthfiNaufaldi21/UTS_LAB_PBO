package jawaban2;

// Class Kendaraan menyimpan data kendaraan yang parkir
public class Kendaraan {
    private String jenisKendaraan;
    private int durasiParkir;
    private double totalBiaya; // menyimpan hasil hitungan agar tidak dihitung ulang

    // Tarif parkir per jam untuk masing-masing jenis kendaraan
    private static final int TARIF_MOTOR = 2000;
    private static final int TARIF_MOBIL = 5000;
    private static final int TARIF_TRUK = 10000;

    // Constructor menerima parameter jenis kendaraan
    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
        this.durasiParkir = 0;
        this.totalBiaya = 0;
    }

    // --- Getter ---
    public String getJenisKendaraan() { return jenisKendaraan; }
    public int getDurasiParkir() { return durasiParkir; }
    public double getTotalBiaya() { return totalBiaya; }

    // Mengembalikan tarif per jam sesuai jenis kendaraan
    private int getTarifPerJam() {
        if (jenisKendaraan.equalsIgnoreCase("Motor")) {
            return TARIF_MOTOR;
        } else if (jenisKendaraan.equalsIgnoreCase("Mobil")) {
            return TARIF_MOBIL;
        } else {
            return TARIF_TRUK;
        }
    }

    // OVERLOADING METHOD 1: Menghitung biaya berdasarkan durasi yang diinput manual
    public double hitungBiaya(int durasi) {
        this.durasiParkir = durasi;
        this.totalBiaya = hitungTotalBiaya();
        return totalBiaya;
    }

    // OVERLOADING METHOD 2: Menghitung biaya berdasarkan jam masuk dan jam keluar
    public double hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasiParkir = jamKeluar - jamMasuk;
        this.totalBiaya = hitungTotalBiaya();
        return totalBiaya;
    }

    // Menghitung total biaya parkir, dengan diskon 10% jika durasi lebih dari 5 jam
    private double hitungTotalBiaya() {
        double total = durasiParkir * getTarifPerJam();

        // Berikan diskon 10% jika parkir lebih dari 5 jam
        if (durasiParkir > 5) {
            total = total * 0.9;
        }
        return total;
    }

    // Menampilkan ringkasan parkir kendaraan
    public void tampilkanRingkasan() {
        System.out.println("\n---- PARKING SUMMARY ----");
        System.out.println("Vehicle Type  : " + jenisKendaraan);
        System.out.println("Parking Time  : " + durasiParkir + " hour(s)");
        System.out.println("Total Fee     : Rp" + totalBiaya); // pakai hasil yang sudah tersimpan
        System.out.println("-------------------------");
    }
}