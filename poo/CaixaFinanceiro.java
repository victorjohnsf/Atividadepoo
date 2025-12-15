import java.util.ArrayList;
import java.util.List;

public class CaixaFinanceiro {

    private List<Pagamento> pagamentos = new ArrayList<>();

    public void adicionarPagamento(Pagamento pagamento) {
        pagamentos.add(pagamento);
    }

    public void executarPagamentos() {
        for (Pagamento p : pagamentos) {
            p.processarPagamento(); // POLIMORFISMO
        }
    }
}
