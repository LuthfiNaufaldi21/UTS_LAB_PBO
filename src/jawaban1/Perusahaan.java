package jawaban1;

import java.util.ArrayList;

// Class Perusahaan mengelola seluruh daftar karyawan
public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan;

    public Perusahaan() {
        this.daftarKaryawan = new ArrayList<>();
    }

    // Menambahkan karyawan baru ke daftar
    public void tambahKaryawan(Karyawan karyawan) {
        // Validasi: ID tidak boleh duplikat
        if (cariKaryawanById(karyawan.getId()) != null) {
            System.out.println("Gagal: ID " + karyawan.getId() + " sudah digunakan.");
            return;
        }
        daftarKaryawan.add(karyawan);
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    // Menghapus karyawan berdasarkan ID
    public void hapusKaryawan(String id) {
        // Validasi: ID harus ada dulu di daftar
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
            return;
        }
        daftarKaryawan.remove(target);
        System.out.println("Karyawan berhasil dihapus.");
    }

    // Mengubah posisi karyawan berdasarkan ID
    public void ubahPosisi(String id, String posisiBaru) {
        // Validasi: ID harus ada dulu di daftar
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
            return;
        }
        target.setPosisi(posisiBaru);
        System.out.println("Posisi berhasil diubah.");
    }

    // Mengubah gaji karyawan berdasarkan ID
    public void ubahGaji(String id, double gajiBaru) {
        // Validasi: ID harus ada dulu di daftar
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
            return;
        }
        // Validasi gaji negatif ditangani di dalam setter Karyawan
        double gajiLama = target.getGaji();
        target.setGaji(gajiBaru);
        if (target.getGaji() != gajiLama) {
            System.out.println("Gaji berhasil diubah.");
        }
    }

    // Mencari karyawan berdasarkan ID, mengembalikan null jika tidak ada
    public Karyawan cariKaryawanById(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equalsIgnoreCase(id)) {
                return k;
            }
        }
        return null;
    }

    // Menampilkan semua karyawan yang terdaftar
    public void tampilkanSemuaKaryawan() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Tidak ada karyawan terdaftar.");
            return;
        }
        System.out.println("\n--- Daftar Semua Karyawan ---");
        for (Karyawan k : daftarKaryawan) {
            System.out.println(k);
        }
        System.out.println("-----------------------------");
    }

    // Filter dan tampilkan karyawan berdasarkan posisi tertentu
    public void filterByPosisi(String posisi) {
        System.out.println("\n--- Karyawan dengan Posisi: " + posisi + " ---");
        boolean ada = false;
        for (Karyawan k : daftarKaryawan) {
            if (k.getPosisi().equalsIgnoreCase(posisi)) {
                System.out.println(k);
                ada = true;
            }
        }
        if (!ada) {
            System.out.println("Tidak ada karyawan dengan posisi tersebut.");
        }
    }

    // Menampilkan laporan total gaji seluruh karyawan
    public void laporanTotalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        System.out.println("\nTotal Pengeluaran Gaji Perusahaan: Rp" + String.format("%.0f", total));
    }
}