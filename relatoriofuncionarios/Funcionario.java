public class Funcionario {

    protected String nome;
    protected String cargo;
    protected double salario;

    public Funcionario(String nome, String cargo, double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    // Método padrão
    public void gerarRelatorio() {
        System.out.println("Funcionário: " + nome);
        System.out.println("Cargo: " + cargo);
    }

    // Sobrecarga do método (RF4)
    public void gerarRelatorio(boolean detalhado) {
        if (detalhado) {
            System.out.println("Funcionário: " + nome);
            System.out.println("Cargo: " + cargo);
            System.out.println("Salário: R$ " + salario);
        } else {
            gerarRelatorio();
        }
    }
}
