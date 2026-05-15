package br.com.fiapbank.application;

import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.Dinheiro;
import br.com.fiapbank.model.Movimentacao;

import java.util.List;

public class ContaService {
    private Conta conta;

    public ContaService(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("Conta não pode ser nula");
        }
        this.conta = conta;
    }

    public void realizarDeposito(Dinheiro valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Valor não pode ser nulo");
        }
        conta.realizarDeposito(valor);
    }

    public void realizarSaque(Dinheiro valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Valor não pode ser nulo");
        }
        conta.realizarSaque(valor);
    }

    public Dinheiro obterSaldo() {
        return conta.getSaldo();
    }

    public List<Movimentacao> obterMovimentacoes() {
        return conta.getMovimentacoes();
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta novaConta) {
        if (novaConta == null) {
            throw new IllegalArgumentException("Conta não pode ser nula");
        }
        this.conta = novaConta;
    }
}
