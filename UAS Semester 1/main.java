import java.util.Scanner;

class Tim {
    String nama;
    int level1;
    int level2;
    int totalSkor;

    // Konstruktor untuk menyimpan data tim
    public Tim(String nama, int level1, int level2) {
        this.nama = nama;
        this.level1 = level1;
        this.level2 = level2;
        this.totalSkor = level1 + level2; // Menghitung total skor
    }
}

public class Turnamen {
    // Array untuk menyimpan tim yang ikut
    private static Tim[] tims = new Tim[4];  
    private static int timCount = 0;  // Menyimpan jumlah tim yang sudah dimasukkan

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            // Menampilkan menu utama
            System.out.println("\nMENU UTAMA ===");
            System.out.println("1. Input Data Skor Tim");
            System.out.println("2. Tampilkan Tabel Skor");
            System.out.println("3. Tentukan Juara");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            pilihan = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (pilihan) {
                case 1:
                    inputDataTim(scanner);
                    break;
                case 2:
                    tampilkanTabelSkor();
                    break;
                case 3:
                    tentukanJuara();
                    break;
                case 4:
                    System.out.println("Terima kasih telah menggunakan program ini.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);

        scanner.close();
    }

    // Metode untuk memasukkan data tim
    public static void inputDataTim(Scanner scanner) {
        if (timCount < 4) {  // Hanya menerima maksimal 4 tim
            System.out.print("Masukkan nama tim ke-" + (timCount + 1) + ": ");
            String namaTim = scanner.nextLine();
            
            System.out.print("Masukkan skor " + namaTim + " untuk Level 1: ");
            int level1 = scanner.nextInt();
            System.out.print("Masukkan skor " + namaTim + " untuk Level 2: ");
            int level2 = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            // Menyimpan tim ke dalam array
            tims[timCount] = new Tim(namaTim, level1, level2);
            timCount++;  // Menambah jumlah tim yang sudah dimasukkan
        } else {
            System.out.println("Tidak bisa menambah lebih banyak tim. Maksimal 4 tim.");
        }
    }

    // Metode untuk menampilkan tabel skor
    public static void tampilkanTabelSkor() {
        if (timCount == 0) {
            System.out.println("Tidak ada data yang bisa ditampilkan.");
        } else {
            System.out.println("\nTabel skor turnamen");
            System.out.println("Nama Tim\tLevel 1\tLevel 2\tTotal Skor");
            for (int i = 0; i < timCount; i++) {
                System.out.println(tims[i].nama + "\t\t" + tims[i].level1 + "\t\t" + tims[i].level2 + "\t\t" + tims[i].totalSkor);
            }
        }
    }

    // Metode untuk menentukan juara
    public static void tentukanJuara() {
        if (timCount == 0) {
            System.out.println("Tidak ada data yang bisa ditampilkan.");
            return;
        }

        // Menemukan tim dengan total skor tertinggi
        Tim juara = tims[0];
        for (int i = 1; i < timCount; i++) {
            if (tims[i].totalSkor > juara.totalSkor) {
                juara = tims[i];
            }
        }

        System.out.println("\nSelamat kepada Tim " + juara.nama + " yang telah memenangkan kompetisi.");
    }
}
