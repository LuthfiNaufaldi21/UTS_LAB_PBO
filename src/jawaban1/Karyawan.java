package jawaban1;

import java.time.LocalDate;

// Class Karyawan menyimpan semua data satu karyawan
public class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;
    private String divisi;
    private LocalDate tanggalBergabung;

    // Constructor untuk menginstansiasi objek karyawan
    public Karyawan(String id, String nama, String posisi, double gaji, String divisi) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.divisi = divisi;
        this.tanggalBergabung = LocalDate.now();

        // Validasi gaji saat pertama dibuat
        this.setGaji(gaji);
    }

    // --- Getter ---
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPosisi() { return posisi; }
    public double getGaji() { return gaji; }
    public String getDivisi() { return divisi; }
    public LocalDate getTanggalBergabung() { return tanggalBergabung; }

    // --- Setter ---
    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public void setGaji(double gaji) {
        // Validasi: gaji tidak boleh negatif
        if (gaji < 0) {
            System.out.println("Gagal: Gaji tidak boleh negatif.");
        } else {
            this.gaji = gaji;
        }
    }

    // Menampilkan info karyawan dalam format ringkas
    @Override
    public String toString() {
        return "ID: " + id +
                ", Nama: " + nama +
                ", Posisi: " + posisi +
                ", Divisi: " + divisi +
                ", Gaji: Rp" + String.format("%.0f", gaji) +
                ", Bergabung: " + tanggalBergabung;
    }
}