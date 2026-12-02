import java.util.Scanner;

public class Day91 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan angka desimal: ");
        double angka = n.nextDouble();

        System.out.println("Hasil Ceil: " + Math.ceil(angka));
        System.out.println("Hasil Floor: " + Math.floor(angka));
        System.out.println("Hasil Round: " + Math.round(angka));
    }
}
