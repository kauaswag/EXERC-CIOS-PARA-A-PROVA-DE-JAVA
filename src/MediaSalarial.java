import java.util.Scanner;

public class MediaSalarial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Informe a quantidade de funcionários: ");
        int qtd = sc.nextInt();

        double soma = 0;

        for (int i = 1; i <= qtd; i++) {
            System.out.print("Salário do funcionário " + i + ": R$ ");
            double salario = sc.nextDouble();
            soma += salario;
        }

        double media = soma / qtd;

        System.out.println("\n=== RESULTADO ===");
        System.out.println("Média salarial da empresa: R$ " + media);

        sc.close();
    }
}
