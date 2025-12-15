import java.time.LocalDate;

public abstract class Pagamento {

    protected double valor;
    protected LocalDate data;

    public Pagamento(double valor, LocalDate data) {
        this.valor = valor;
        this.data = data;
    }

    public abstract void processarPagamento();
}
