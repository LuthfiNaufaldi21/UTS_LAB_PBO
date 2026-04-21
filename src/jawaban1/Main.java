package jawaban1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();

        System.out.println("=== SISTEM MANAJEMEN KARYAWAN ===");

        // Loop utama program, terus berjalan sampai pengguna memilih keluar
        while (true) {
            System.out.println("\n1. Tambah Karyawan");
            System.out.println("2. Hapus Karyawan");
            System.out.println("3. Ubah Posisi");
            System.out.println("4. Ubah Gaji");
            System.out.println("5. Tampilkan Semua Karyawan");
            System.out.println("6. Cari Karyawan by ID");
            System.out.println("7. Filter by Posisi");
            System.out.println("8. Laporan Total Gaji");
            System.out.println("9. Keluar");
            System.out.print("Masukkan pilihan: ");

            int pilihan = input.nextInt();
            input.nextLine(); // Membersihkan buffer setelah nextInt

            if (pilihan == 1) {
                // Tambah karyawan baru
                System.out.print("Masukkan ID: ");
                String id = input.nextLine();
                System.out.print("Masukkan Nama: ");
                String nama = input.nextLine();
                System.out.print("Masukkan Posisi: ");
                String posisi = input.nextLine();
                System.out.print("Masukkan Divisi: ");
                String divisi = input.nextLine();
                System.out.print("Masukkan Gaji: ");
                double gaji = input.nextDouble();
                input.nextLine();

                Karyawan karyawanBaru = new Karyawan(id, nama, posisi, gaji, divisi);
                perusahaan.tambahKaryawan(karyawanBaru);

            } else if (pilihan == 2) {
                // Hapus karyawan berdasarkan ID
                System.out.print("Masukkan ID karyawan yang akan dihapus: ");
                String id = input.nextLine();
                perusahaan.hapusKaryawan(id);

            } else if (pilihan == 3) {
                // Ubah posisi karyawan
                System.out.print("Masukkan ID karyawan: ");
                String id = input.nextLine();
                System.out.print("Masukkan posisi baru: ");
                String posisiBaru = input.nextLine();
                perusahaan.ubahPosisi(id, posisiBaru);

            } else if (pilihan == 4) {
                // Ubah gaji karyawan
                System.out.print("Masukkan ID karyawan: ");
                String id = input.nextLine();
                System.out.print("Masukkan gaji baru: ");
                double gajiBaru = input.nextDouble();
                input.nextLine();
                perusahaan.ubahGaji(id, gajiBaru);

            } else if (pilihan == 5) {
                // Tampilkan semua karyawan
                perusahaan.tampilkanSemuaKaryawan();

            } else if (pilihan == 6) {
                // Cari karyawan berdasarkan ID
                System.out.print("Masukkan ID karyawan yang dicari: ");
                String id = input.nextLine();
                Karyawan hasil = perusahaan.cariKaryawanById(id);
                if (hasil != null) {
                    System.out.println("Ditemukan: " + hasil);
                } else {
                    System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
                }

            } else if (pilihan == 7) {
                // Filter karyawan berdasarkan posisi
                System.out.print("Masukkan posisi yang dicari: ");
                String posisi = input.nextLine();
                perusahaan.filterByPosisi(posisi);

            } else if (pilihan == 8) {
                // Tampilkan laporan total gaji
                perusahaan.laporanTotalGaji();

            } else if (pilihan == 9) {
                // Keluar dari program
                System.out.println("Terima kasih. Program selesai.");
                break;

            } else {
                System.out.println("Pilihan tidak valid.");
            }
        }

        input.close();
    }
}