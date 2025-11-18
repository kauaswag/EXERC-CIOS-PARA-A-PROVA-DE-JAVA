public class Funcionários {
    public static void main(String[] args) {
        Gerente g = new Gerente("Carlos", 7000);
        g.mostrar();
        g.aumentarSalario(500);

        Vendedor v = new Vendedor("Marina", 3000);
        v.mostrar();
        v.registrarVenda(1000);

        Estagiario e = new Estagiario("Paulo", 1200);
        e.mostrar();
        e.receberOrientacao("Organizar arquivos");
    }
}

class Gerente {
    private String nome;
    private double salario;

    public Gerente(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void mostrar() {
        System.out.println("Gerente: " + nome + ", Salário: " + salario);
    }

    public void aumentarSalario(double valor) {
        salario += valor;
    }

    public double getSalario() {
        return salario;
    }
}

class Vendedor {
    private String nome;
    private double salario;

    public Vendedor(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void mostrar() {
        System.out.println("Vendedor: " + nome + ", Salário: " + salario);
    }

    public void registrarVenda(double valor) {
        System.out.println(nome + " vendeu R$" + valor);
    }

    /** Retorna salário */
    public double getSalario() {
        return salario;
    }
}

class Estagiario {
    private String nome;
    private double bolsa;

    public Estagiario(String nome, double bolsa) {
        this.nome = nome;
        this.bolsa = bolsa;
    }

    public void mostrar() {
        System.out.println("Estagiário: " + nome + ", Bolsa: " + bolsa);
    }

    public void receberOrientacao(String tarefa) {
        System.out.println(nome + " foi orientado a: " + tarefa);
    }

    public double getBolsa() {
        return bolsa;
    }
}

class RecursosHumanos {

    public void admitir(String nome) {
        System.out.println("Admitido: " + nome);
    }

    public void demitir(String nome) {
        System.out.println("Demitido: " + nome);
    }

    /** Treina alguém */
    public void treinar(String nome) {
        System.out.println("Treinamento aplicado a " + nome);
    }
}

class FolhaPagamento {

    public double calcular(double salario) {
        return salario * 0.9; // 10% desconto
    }

    public void gerarHolerite(String nome) {
        System.out.println("Holerite gerado para " + nome);
    }

    public void pagar(String nome, double valor) {
        System.out.println("Pagamento de R$" + valor + " efetuado para " + nome);
    }
}
