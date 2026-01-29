import java.util.Scanner;

public class ArrayMultiplier {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Membuat array 10 baris dan 5 kolom
        int[][] array = new int[10][5];
        
        // Mengambil input dari pengguna untuk mengisi array
        System.out.println("Masukkan 50 angka (10 baris, 5 kolom):");
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("Masukkan angka untuk array[%d][%d]: ", i, j);
                array[i][j] = scanner.nextInt();
            }
        }

        // Mengalikan setiap elemen array dengan 2 dan mencari angka 24
        boolean found = false;
        System.out.println("\nTabel Hasil Setelah Dikali 2:");
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                int result = array[i][j] * 2;
                System.out.printf("%d\t", result);
                
                // Mencari angka 24
                if (result == 24) {
                    found = true;
                }
            }
            System.out.println();
        }

        // Menampilkan hasil pencarian
        if (found) {
            System.out.println("Angka 24 ditemukan dalam hasil.");
        } else {
            System.out.println("Angka 24 tidak ditemukan dalam hasil.");
        }

        // Menutup scanner
        scanner.close();
    }
}
