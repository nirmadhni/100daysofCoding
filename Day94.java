import java.util.Scanner;

public class Day94 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = n.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = n.nextInt();

        tampilkanBiodata(nama, umur);
    }

    static void tampilkanBiodata(String nama, int umur) {
        System.out.println("\n=== BIODATA ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
    }
}
