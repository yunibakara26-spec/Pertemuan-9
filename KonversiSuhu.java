
import java.util.Scanner;

public class KonversiSuhu {

    static double fahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    static double kelvin(double celsius) {
        return celsius + 273.15;
    }

    static double reamur(double celsius) {
        return celsius * 4 / 5;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius;

        System.out.println("=== KONVERSI SUHU ===");

        System.out.print("Masukkan suhu Celsius: ");
        celsius = input.nextDouble();

        System.out.println("-----------------------");
        System.out.println("Fahrenheit : " + fahrenheit(celsius));
        System.out.println("Kelvin     : " + kelvin(celsius));
        System.out.println("Reamur     : " + reamur(celsius));

        input.close();
    }
}
