import java.util.Scanner;

public class AlturaSexo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double maior = 0, menor = 0;
        double somaHomens = 0;
        int qtdHomens = 0, qtdMulheres = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Pessoa " + i + " - Altura: ");
            double altura = sc.nextDouble();

            System.out.print("Pessoa " + i + " - Sexo (M/F): ");
            char sexo = sc.next().toUpperCase().charAt(0);

            // Atualiza maior e menor altura
            if (i == 1) {
                maior = menor = altura;
            } else {
                if (altura > maior)
                    maior = altura;
                if (altura < menor)
                    menor = altura;
            }

            // Contabiliza homens e mulheres
            if (sexo == 'M') {
                somaHomens += altura;
                qtdHomens++;
            } else if (sexo == 'F') {
                qtdMulheres++;
            }
        }

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Maior altura: " + maior);
        System.out.println("Menor altura: " + menor);

        if (qtdHomens > 0)
            System.out.println("Média de altura dos homens: " + (somaHomens / qtdHomens));
        else
            System.out.println("Nenhum homem informado.");

        System.out.println("Número de mulheres: " + qtdMulheres);

        sc.close();
    }
}
