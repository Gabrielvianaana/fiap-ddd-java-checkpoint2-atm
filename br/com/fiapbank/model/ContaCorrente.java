package br.com.fiapbank.model;

public class ContaCorrente extends Conta {
    private static final Dinheiro TAXA_SAQUE = new Dinheiro("5.00");

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        // Se houver saldo disponível para cobrar a taxa
        if (getSaldo().isMaiorOuIgual(TAXA_SAQUE)) {
            cobrarTaxa(TAXA_SAQUE);
        }
    }

    @Override
    public String toString() {
        return String.format("Conta Corrente - Cliente: %s | Saldo: %s", 
            getCliente().getNomeCompleto(), getSaldo());
    }
}
