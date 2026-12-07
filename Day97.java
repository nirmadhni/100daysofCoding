import java.util.Scanner;

public class Day97 {

    static int faktorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = n.nextInt();

        System.out.println("Hasil faktorial: " + faktorial(angka));
    }
}
