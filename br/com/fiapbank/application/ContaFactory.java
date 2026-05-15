package br.com.fiapbank.application;

import br.com.fiapbank.model.*;

public class ContaFactory {
    private static ContaFactory instance;

    private ContaFactory() {
    }

    public static synchronized ContaFactory getInstance() {
        if (instance == null) {
            instance = new ContaFactory();
        }
        return instance;
    }

    public Conta criarContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        if (cliente == null || contaAcesso == null || saldoInicial == null) {
            throw new IllegalArgumentException("Parâmetros não podem ser nulos");
        }
        return new ContaCorrente(cliente, contaAcesso, saldoInicial);
    }

    public Conta criarContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        if (cliente == null || contaAcesso == null || saldoInicial == null) {
            throw new IllegalArgumentException("Parâmetros não podem ser nulos");
        }
        return new ContaPoupanca(cliente, contaAcesso, saldoInicial);
    }
}
