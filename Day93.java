import java.util.Scanner;

public class Day93 {

    static void tampilkanData(String nama, String prodi) {
        System.out.println("\n=== DATA DIRI ===");
        System.out.println("Nama: " + nama);
        System.out.println("Program Studi: " + prodi);
    }

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = n.nextLine();

        System.out.print("Masukkan program studi: ");
        String prodi = n.nextLine();

        tampilkanData(nama, prodi);
    }
}
