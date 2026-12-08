
import java.util.Scanner;

public class PersegiPanjang {

    static double luas(double panjang, double lebar) {
        return panjang * lebar;
    }

    static double keliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double panjang, lebar;

        System.out.println("=== PERSEGI PANJANG ===");

        System.out.print("Masukkan panjang: ");
        panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        lebar = input.nextDouble();

        System.out.println("-----------------------");
        System.out.println("Luas      : " + luas(panjang, lebar));
        System.out.println("Keliling  : " + keliling(panjang, lebar));

        input.close();
    }
}
