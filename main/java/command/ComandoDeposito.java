package command;

public class ComandoDeposito implements Transacao{
    private ContaBancaria conta;
    private double valor;

    public ComandoDeposito(ContaBancaria conta, double valor){
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        this.conta.depositar(this.valor);
    }

    @Override
    public void extornar() {
        this.conta.debitar(this.valor);
    }
}
