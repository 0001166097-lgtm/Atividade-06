public abstract class Funcionario {
    private String nome;
    private double salario;
    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salario = salarioBase;
    }
    public String getNome() {
        return nome;
    }public void setNome(String nome) {
        this.nome = nome;
    }public double getSalario() {
        return salario;
    }

    public void setSalarioBase(double salario) {
        this.salario = salario;
    }

    public abstract double calcularSalario();
}