package command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GerenciadorTransacoesTest {

    GerenciadorTransacoes gerenciadorTransacoes;
    ContaBancaria contaBancaria;

    @BeforeEach
    void setUp(){
        gerenciadorTransacoes = new GerenciadorTransacoes();
        contaBancaria = new ContaBancaria(200);
    }

    @Test
    void deveDepositar(){
        Transacao comando = new ComandoDeposito(contaBancaria, 200);
        gerenciadorTransacoes.realizarTransacao(comando);

        assertEquals(400, contaBancaria.getSaldo());
    }

    @Test
    void deveSacar(){
        Transacao comando = new ComandoSaque(contaBancaria, 200);
        gerenciadorTransacoes.realizarTransacao(comando);

        assertEquals(0, contaBancaria.getSaldo());
    }

    @Test
    void deveExtornarValor(){
        Transacao comandoD = new ComandoDeposito(contaBancaria, 200);
        Transacao comandoS = new ComandoSaque(contaBancaria, 50);

        gerenciadorTransacoes.realizarTransacao(comandoD);
        gerenciadorTransacoes.realizarTransacao(comandoS);

        gerenciadorTransacoes.extornarUltimaTransacao();

        assertEquals(400, contaBancaria.getSaldo());
    }

}