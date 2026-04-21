package jawaban2;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
        double totalBiayaAkhir = 0;

        System.out.println("======== Welcome to ParkingChan ========");

        // Program terus berjalan selama pengguna ingin menambah kendaraan
        while (true) {
            // Meminta input jenis kendaraan
            System.out.print("\nEnter vehicle type (Motor/Mobil/Truk) : ");
            String jenis = input.nextLine();

            // Membuat objek kendaraan baru sesuai input
            Kendaraan kendaraan = new Kendaraan(jenis);
            double biaya = 0;

            // Pengguna memilih cara input durasi parkir
            System.out.print("Enter Duration (Manual/Time): ");
            String caraInput = input.nextLine();

            if (caraInput.equalsIgnoreCase("Manual")) {
                // Input langsung jumlah jam
                System.out.print("Enter Duration (in hour): ");
                int durasi = input.nextInt();
                input.nextLine();
                biaya = kendaraan.hitungBiaya(durasi);

            } else if (caraInput.equalsIgnoreCase("Time")) {
                // Input jam masuk dan jam keluar, durasi dihitung otomatis
                System.out.print("Enter entry time  : ");
                int jamMasuk = input.nextInt();
                System.out.print("Enter exit time   : ");
                int jamKeluar = input.nextInt();
                input.nextLine();
                biaya = kendaraan.hitungBiaya(jamMasuk, jamKeluar);

            } else {
                System.out.println("Cara input tidak valid.");
                continue;
            }

            // Tampilkan ringkasan parkir kendaraan ini
            kendaraan.tampilkanRingkasan();

            // Simpan kendaraan ke daftar dan akumulasi total biaya
            daftarKendaraan.add(kendaraan);
            totalBiayaAkhir += biaya;

            // Tanyakan apakah pengguna ingin menambah kendaraan lagi
            System.out.print("\nAdd another vehicle? (y/n): ");
            String lanjut = input.nextLine();

            if (!lanjut.equalsIgnoreCase("y")) {
                break;
            }
        }

        // Tampilkan ringkasan akhir setelah semua kendaraan selesai dicatat
        System.out.println("\n======== FINAL REPORT ========");
        System.out.println("Total Vehicle Final       : " + daftarKendaraan.size());
        System.out.println("Total Parking Fees Final  : " + totalBiayaAkhir);
        System.out.println("Thank You.....");

        input.close();
    }
}