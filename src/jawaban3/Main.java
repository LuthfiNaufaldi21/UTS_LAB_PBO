package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LotreBoard papan = new LotreBoard();

        System.out.println("Welcome to E-Lottery Gosok");
        papan.displayBoard();

        // Permainan terus berjalan sampai pemain menang atau kena bom
        while (!papan.isGameOver()) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom) : ");
            int baris = input.nextInt();
            int kolom = input.nextInt();

            boolean aman = papan.guess(baris, kolom);

            if (aman) {
                System.out.println("Kotak Aman");
            } else {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
            }

            // Tampilkan kondisi papan terkini setelah setiap tebakan
            papan.displayBoard();
        }

        // Pesan akhir permainan
        if (!papan.isHitBomb()) {
            System.out.println("Selamat anda menang");
        }

        input.close();
    }
}