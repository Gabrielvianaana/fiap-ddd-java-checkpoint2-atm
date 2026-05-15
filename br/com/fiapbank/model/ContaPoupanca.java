package br.com.fiapbank.model;

public class ContaPoupanca extends Conta {
    private static final Dinheiro TAXA_RENDIMENTO = new Dinheiro("0.50");

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial);
    }

    public void aplicarRendimento() {
        // Calcula 0.5% do saldo como rendimento
        Dinheiro saldoAtual = getSaldo();
        if (saldoAtual.isPositivo()) {
            // Rendimento = saldo * (0.5 / 100)
            java.math.BigDecimal percentual = new java.math.BigDecimal("0.005");
            java.math.BigDecimal rendimento = saldoAtual.getValor().multiply(percentual);
            
            if (rendimento.compareTo(java.math.BigDecimal.ZERO) > 0) {
                adicionarRendimento(new Dinheiro(rendimento));
            }
        }
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        // Poupança não tem taxa de saque, apenas rendimento
        // Pode ser aplicado sob demanda via aplicarRendimento()
    }

    @Override
    public String toString() {
        return String.format("Conta Poupança - Cliente: %s | Saldo: %s", 
            getCliente().getNomeCompleto(), getSaldo());
    }
}
