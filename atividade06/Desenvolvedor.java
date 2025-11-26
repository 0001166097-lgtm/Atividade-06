public class Desenvolvedor extends Funcionario {
    private int quantidadeProjetos;
    private static final double BONUS_POR_PROJETO = 500.00;

    public Desenvolvedor(String nome, double salario, int quantidadeProjetos) {
        super(nome, salario);
        this.quantidadeProjetos = quantidadeProjetos;
    }public double calcularSalario() {
        return getSalario() + (this.quantidadeProjetos * BONUS_POR_PROJETO);
    }
}