package command;

public class ComandoSaque implements Transacao{
    private ContaBancaria conta;
    private double valor;

    public ComandoSaque(ContaBancaria conta, double valor){
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        this.conta.debitar(this.valor);
    }

    @Override
    public void extornar() {
        this.conta.depositar(this.valor);
    }
}
