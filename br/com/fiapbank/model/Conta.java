package br.com.fiapbank.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Conta extends BaseEntity {
    
    public enum StatusConta {
        ATIVA,
        BLOQUEADA,
        ENCERRADA
    }

    private final Cliente cliente;
    private final ContaAcesso contaAcesso;
    private Dinheiro saldo;
    private final List<Movimentacao> movimentacoes;
    private final LocalDate dataAbertura;
    private StatusConta status;

    protected Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super();
        
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo");
        }
        if (contaAcesso == null) {
            throw new IllegalArgumentException("ContaAcesso não pode ser nulo");
        }
        if (saldoInicial == null) {
            throw new IllegalArgumentException("Saldo inicial não pode ser nulo");
        }

        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldoInicial;
        this.movimentacoes = new ArrayList<>();
        this.dataAbertura = LocalDate.now();
        this.status = StatusConta.ATIVA;
    }

    // =============== GETTERS COM ENCAPSULAMENTO ===============
    public Cliente getCliente() {
        return cliente;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public List<Movimentacao> getMovimentacoes() {
        return Collections.unmodifiableList(movimentacoes);
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public StatusConta getStatus() {
        return status;
    }

    // =============== OPERAÇÕES PROTEGIDAS ===============
    protected void setStatus(StatusConta novoStatus) {
        this.status = novoStatus;
    }

    protected void depositar(Dinheiro valor) {
        if (valor == null || !valor.isPositivo()) {
            throw new IllegalArgumentException("Valor de depósito inválido");
        }
        if (status != StatusConta.ATIVA) {
            throw new IllegalStateException("Não é possível depositar em conta inativa");
        }

        this.saldo = saldo.somar(valor);
        registrarMovimentacao(Movimentacao.TipoMovimentacao.DEPOSITO, valor);
    }

    protected void sacar(Dinheiro valor) {
        if (valor == null || !valor.isPositivo()) {
            throw new IllegalArgumentException("Valor de saque inválido");
        }
        if (status != StatusConta.ATIVA) {
            throw new IllegalStateException("Não é possível sacar de conta inativa");
        }
        if (saldo.ehMenorQue(valor)) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        this.saldo = saldo.subtrair(valor);
        registrarMovimentacao(Movimentacao.TipoMovimentacao.SAQUE, valor);
    }

    protected void cobrarTaxa(Dinheiro taxa) {
        if (taxa == null || !taxa.isPositivo()) {
            throw new IllegalArgumentException("Valor de taxa inválido");
        }

        this.saldo = saldo.subtrair(taxa);
        registrarMovimentacao(Movimentacao.TipoMovimentacao.TAXA, taxa);
    }

    protected void adicionarRendimento(Dinheiro rendimento) {
        if (rendimento == null || !rendimento.isPositivo()) {
            throw new IllegalArgumentException("Valor de rendimento inválido");
        }

        this.saldo = saldo.somar(rendimento);
        registrarMovimentacao(Movimentacao.TipoMovimentacao.RENDIMENTO, rendimento);
    }

    private void registrarMovimentacao(Movimentacao.TipoMovimentacao tipo, Dinheiro valor) {
        movimentacoes.add(new Movimentacao(tipo, valor));
    }

    // =============== TEMPLATE METHOD PARA SAQUE ===============
    public final void realizarSaque(Dinheiro valor) {
        // Step 1: Validar saldo
        if (valor == null || !valor.isPositivo()) {
            throw new IllegalArgumentException("Valor de saque inválido");
        }
        if (saldo.ehMenorQue(valor)) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar saque");
        }

        // Step 2: Debitar valor
        sacar(valor);

        // Step 3: Aplicar taxa específica (método abstrato implementado nas subclasses)
        aplicarRegraDeTaxa();
    }

    public final void realizarDeposito(Dinheiro valor) {
        depositar(valor);
    }

    // =============== MÉTODO ABSTRATO PARA TAXA ===============
    protected abstract void aplicarRegraDeTaxa();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        Conta conta = (Conta) obj;
        return cliente.equals(conta.cliente);
    }

    @Override
    public int hashCode() {
        return super.hashCode() ^ cliente.hashCode();
    }
}
