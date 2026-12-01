import java.util.Scanner;

public class Day91 {

    static int tambah(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = n.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int b = n.nextInt();

        int hasil = tambah(a, b);

        System.out.println("Hasil penjumlahan: " + hasil);
    }
}
