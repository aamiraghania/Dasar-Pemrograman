import java.util.Scanner;

public class GajiKaryawan01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan gaji per minggu: ");
        double gajiMingguan = sc.nextDouble();

        System.out.print("Masukkan jumlah jam kerja dalam seminggu: ");
        int jamKerja = sc.nextInt();

        double gajiBruto; 
        double gajiAkhir; 

        if (jamKerja > 40) {
            gajiBruto = gajiMingguan * 2; 
        } else {
            gajiBruto = gajiMingguan; 
        }

        gajiAkhir = gajiBruto * 0.70;

        System.out.printf("Gaji minggu ini dengan %d jam kerja = %.2f%n", jamKerja, gajiBruto);
        System.out.printf("Dipotong 30%% menjadi %.2f%n", gajiAkhir);

    }
}
