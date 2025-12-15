public class Gerente extends Funcionario {

    private String departamento;

    public Gerente(String nome, double salario, String departamento) {
        super(nome, "Gerente", salario);
        this.departamento = departamento;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Funcionário: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Departamento: " + departamento);
    }
}
