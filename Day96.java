import java.util.Scanner;

public class Day96 {

    static int luasPersegi(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan sisi persegi: ");
        int sisi = n.nextInt();

        System.out.println("Luas persegi: " + luasPersegi(sisi));
    }
}
