public class Desenvolvedor extends Funcionario {

    private String linguagemPrincipal;

    public Desenvolvedor(String nome, double salario, String linguagemPrincipal) {
        super(nome, "Desenvolvedor", salario);
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Funcionário: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Linguagem principal: " + linguagemPrincipal);
    }
}
