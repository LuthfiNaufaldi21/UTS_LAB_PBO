package jawaban3;

import java.util.Random;

// Class LotreBoard mewakili papan lotre gosok 4x5
public class LotreBoard {
    private char[][] board;      // papan tampilan (* = belum dibuka, O = aman, X = bom)
    private boolean[][] revealed; // menyimpan status apakah kotak sudah dibuka
    private int[][] data;         // data asli kotak (0 = aman, 1 = bom)
    private boolean hitBomb;      // menandai apakah pemain sudah kena bom
    private int safeOpened;       // menghitung jumlah kotak aman yang sudah dibuka

    private static final int BARIS = 4;
    private static final int KOLOM = 5;
    private static final int JUMLAH_BOM = 2;
    private static final int TOTAL_AMAN = BARIS * KOLOM - JUMLAH_BOM; // 18 kotak aman

    public LotreBoard() {
        this.board = new char[BARIS][KOLOM];
        this.revealed = new boolean[BARIS][KOLOM];
        this.data = new int[BARIS][KOLOM];
        this.hitBomb = false;
        this.safeOpened = 0;

        // Generate papan saat objek dibuat
        generateBoard();
    }

    // Menghasilkan papan dengan 2 bom di posisi acak
    public void generateBoard() {
        Random random = new Random();
        int bomDitempatkan = 0;

        // Tempatkan bom di posisi acak sampai jumlahnya terpenuhi
        while (bomDitempatkan < JUMLAH_BOM) {
            int baris = random.nextInt(BARIS);
            int kolom = random.nextInt(KOLOM);

            if (data[baris][kolom] == 0) {
                data[baris][kolom] = 1;
                bomDitempatkan++;
            }
        }

        // Inisialisasi semua kotak tampilan dengan '*' (belum dibuka)
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                board[i][j] = '*';
            }
        }
    }

    // Menampilkan papan saat ini ke layar
    public void displayBoard() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                System.out.print(" " + board[i][j]);
            }
            System.out.println();
        }
    }

    // Memproses tebakan pemain, mengembalikan false jika kena bom, true jika aman
    public boolean guess(int row, int col) {
        // Cek apakah kotak sudah pernah dibuka sebelumnya
        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            // Kotak berisi bom
            board[row][col] = 'X';
            hitBomb = true;
            return false;
        } else {
            // Kotak aman
            board[row][col] = 'O';
            safeOpened++;
            return true;
        }
    }

    // Mengecek apakah permainan sudah selesai
    public boolean isGameOver() {
        // Permainan selesai jika kena bom atau semua kotak aman sudah dibuka
        return hitBomb || safeOpened == TOTAL_AMAN;
    }

    // Getter untuk cek apakah pemain kena bom (untuk pesan akhir di Main)
    public boolean isHitBomb() { return hitBomb; }
}