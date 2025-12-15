import java.time.LocalDate;

public class PagamentoPix extends Pagamento {

    public PagamentoPix(double valor, LocalDate data) {
        super(valor, data);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Processando pagamento de R$ " + valor +
                " via PIX em " + data);
    }
}
