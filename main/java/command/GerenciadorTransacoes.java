package command;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTransacoes {

    private List<Transacao> transacaos = new ArrayList<Transacao>();

    public void realizarTransacao(Transacao transacao){
        this.transacaos.add(transacao);
        transacao.executar();
    }

    public void extornarUltimaTransacao(){
        if(transacaos.size() != 0){
            Transacao transacao = this.transacaos.get(this.transacaos.size() -1);
            transacao.extornar();
            this.transacaos.remove(this.transacaos.size() -1);
        }
    }
}
