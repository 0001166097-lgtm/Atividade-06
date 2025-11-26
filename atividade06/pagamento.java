import java.util.ArrayList;
import java.util.List;
public class pagamento {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Desenvolvedor("Ana", 4000.00, 3));
        funcionarios.add(new Gerente("Carlos", 6000.00, 1200.00));
        System.out.println("Folha de Pagamento Techcorp Solutions");
        for (Funcionario f : funcionarios) {
            String cargo;
            if (f instanceof Desenvolvedor) {
                cargo="Desenvolvedo ";
            } else if (f instanceof Gerente) {
                cargo=" Gerente";
            } else {
                cargo ="Funcionário Desconhecido";
            }
            double salarioFinal = f.calcularSalario();
            System.out.printf("Nome: %s - Cargo: %s - salario: R$ %.2f%n",
                    f.getNome(), cargo,salarioFinal);
        }
        System.out.println("==============================================");
    }
}