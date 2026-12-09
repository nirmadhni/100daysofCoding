import java.util.Scanner;

public class Day98 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int batas = n.nextInt();

        System.out.print("Bilangan prima: ");

        for (int i = 2; i <= batas; i++) {
            int jumlah = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    jumlah++;
                }
            }

            if (jumlah == 2) {
                System.out.print(i + " ");
            }
        }
    }
}
