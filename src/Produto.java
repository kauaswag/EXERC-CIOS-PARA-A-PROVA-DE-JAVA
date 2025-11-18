public class Produto {
    private String nome;
    private double precoCusto;
    private double margemLucro;

    public Produto(String nome, double precoCusto, double margemLucro) {
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.margemLucro = margemLucro;
    }

    public double calculaPrecoVenda() {
        return precoCusto + (precoCusto * margemLucro / 100);
    }

    public double aplicarDesconto(double percentual) {
        double precoVenda = calculaPrecoVenda();
        return precoVenda - (precoVenda * percentual / 100);
    }

    public void exibir() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço de custo: R$" + precoCusto);
        System.out.println("Preço de venda: R$" + calculaPrecoVenda());
    }
}

class TesteProduto {
    public static void main(String[] args) {
        Produto p = new Produto("Mouse Gamer", 80.0, 25.0);

        p.exibir();

        double precoComDesconto = p.aplicarDesconto(10);
        System.out.println("Preço com 10% de desconto: R$" + precoComDesconto);
    }
}
