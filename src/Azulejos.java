import java.util.Scanner;

public class Azulejos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Altura da parede (hp): ");
        double hp = sc.nextDouble();

        System.out.print("Largura da parede (lp): ");
        double lp = sc.nextDouble();

        System.out.print("Altura do azulejo (ha): ");
        double ha = sc.nextDouble();

        System.out.print("Largura do azulejo (la): ");
        double la = sc.nextDouble();

        int qtdVertical = (int) Math.ceil(hp / ha);
        int qtdHorizontal = (int) Math.ceil(lp / la);

        int totalAzulejos = qtdVertical * qtdHorizontal;

        System.out.println("\n=== RESULTADO ===");
        System.out.println("Quantidade necessária de azulejos: " + totalAzulejos);

        sc.close();
    }
}
