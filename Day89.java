import java.util.Scanner;

public class Day89 {

    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }
  
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int panjang = n.nextInt();

        System.out.print("Masukkan lebar: ");
        int lebar = n.nextInt();

        int luas = hitungLuas(panjang, lebar);

        System.out.println("Luas persegi panjang: " + luas);
    }
}
