import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(
                new Desenvolvedor("Victor", 5500.00, "Java")
        );

        funcionarios.add(
                new Gerente("Mariana", 8500.00, "Tecnologia")
        );

        System.out.println("=== Relatórios Simples ===");
        for (Funcionario f : funcionarios) {
            f.gerarRelatorio(); // POLIMORFISMO
            System.out.println();
        }

        System.out.println("=== Relatórios Detalhados ===");
        for (Funcionario f : funcionarios) {
            f.gerarRelatorio(true); // SOBRECARGA
            System.out.println();
        }
    }
}
