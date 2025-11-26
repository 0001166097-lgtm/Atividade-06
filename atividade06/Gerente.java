public class Gerente extends Funcionario {
    private double bonus;
    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }
    public double calcularSalario() {
        return getSalario() + this.bonus;
    }
}