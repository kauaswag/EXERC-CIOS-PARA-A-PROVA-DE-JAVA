import java.util.Scanner;

public class CavalosNecessarios {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Informe a massa (m) em kg: ");
        double m = sc.nextDouble();

        System.out.print("Informe a altura (h) em metros: ");
        double h = sc.nextDouble();

        System.out.print("Informe o tempo (t) em segundos: ");
        double t = sc.nextDouble();

        double cavalos = (m * h / t) / 745.6999;

        System.out.println("\n=== RESULTADO ===");
        System.out.println("Cavalos necessários: " + cavalos);

        sc.close();
    }
}
