import java.time.LocalDate;

public class PagamentoBoleto extends Pagamento {

    public PagamentoBoleto(double valor, LocalDate data) {
        super(valor, data);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Processando pagamento de R$ " + valor +
                " via boleto bancário em " + data);
    }
}
