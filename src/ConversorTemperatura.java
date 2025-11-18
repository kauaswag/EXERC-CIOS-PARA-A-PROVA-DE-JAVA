import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double c = sc.nextDouble();

        double f = c * 1.8 + 32; // Fahrenheit
        double k = c + 273.15; // Kelvin
        double re = c * 0.8; // Réaumur
        double ra = c * 1.8 + 32 + 459.67; // Rankine

        System.out.println("\n=== Conversões ===");
        System.out.println("Fahrenheit (F): " + f);
        System.out.println("Kelvin (K): " + k);
        System.out.println("Réaumur (Re): " + re);
        System.out.println("Rankine (Ra): " + ra);

        sc.close();
    }
}
