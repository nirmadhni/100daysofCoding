import java.util.Scanner;

public class Day98 {

    static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan jumlah deretan: ");
        int jumlah = n.nextInt();

        System.out.println("Deretan Fibonacci:");

        for (int i = 0; i < jumlah; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
