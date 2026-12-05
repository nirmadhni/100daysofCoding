import java.util.Scanner;

public class Day94 {

    static void penjumlahan(int a, int b) {
        System.out.println("Hasil Penjumlahan: " + (a + b));
    }

    static void pengurangan(int a, int b) {
        System.out.println("Hasil Pengurangan: " + (a - b));
    }

    static void perkalian(int a, int b) {
        System.out.println("Hasil Perkalian: " + (a * b));
    }

    static void pembagian(int a, int b) {
        if (b != 0) {
            System.out.println("Hasil Pembagian: " + ((double) a / b));
        } else {
            System.out.println("Tidak bisa dibagi dengan nol!");
        }
    }

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = n.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = n.nextInt();

        penjumlahan(a, b);
        pengurangan(a, b);
        perkalian(a, b);
        pembagian(a, b);
    }
}
