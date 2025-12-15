import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        CaixaFinanceiro caixa = new CaixaFinanceiro();

        caixa.adicionarPagamento(
                new PagamentoCartaoCredito(250.00, LocalDate.now())
        );

        caixa.adicionarPagamento(
                new PagamentoPix(120.50, LocalDate.now())
        );

        caixa.adicionarPagamento(
                new PagamentoBoleto(500.00, LocalDate.now())
        );

        caixa.executarPagamentos();
    }
}
