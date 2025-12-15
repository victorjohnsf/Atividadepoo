import java.time.LocalDate;

public class PagamentoCartaoCredito extends Pagamento {

    public PagamentoCartaoCredito(double valor, LocalDate data) {
        super(valor, data);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Processando pagamento de R$ " + valor +
                " no cartão de crédito em " + data);
    }
}
