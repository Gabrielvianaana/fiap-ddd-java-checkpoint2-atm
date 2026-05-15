package br.com.fiapbank.presentation;

import br.com.fiapbank.model.*;
import br.com.fiapbank.application.AutenticacaoService;
import br.com.fiapbank.application.ContaService;

public class TerminalBancarioController {
    private ContaService contaService;
    private AutenticacaoService autenticacaoService;

    public TerminalBancarioController(ContaService contaService, AutenticacaoService autenticacaoService) {
        if (contaService == null || autenticacaoService == null) {
            throw new IllegalArgumentException("Services não podem ser nulos");
        }
        this.contaService = contaService;
        this.autenticacaoService = autenticacaoService;
    }

    public void exibirMenuPrincipal() {
        System.out.println("\n=============================");
        System.out.println("  FIAP BANK - MENU PRINCIPAL");
        System.out.println("=============================");
        System.out.println("[ 1 ] Consultar Saldo");
        System.out.println("[ 2 ] Fazer Depósito");
        System.out.println("[ 3 ] Fazer Saque");
        System.out.println("[ 4 ] Histórico de Movimentações");
        System.out.println("[ 5 ] Sair");
        System.out.println("=============================");
    }

    public void exibirSaldo() {
        Dinheiro saldo = contaService.obterSaldo();
        System.out.printf("\nSaldo atual: %s%n%n", saldo);
    }

    public void exibirMovimentacoes() {
        System.out.println("\n========== HISTÓRICO DE MOVIMENTAÇÕES ==========");
        java.util.List<Movimentacao> movimentacoes = contaService.obterMovimentacoes();
        
        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.\n");
            return;
        }

        for (Movimentacao mov : movimentacoes) {
            System.out.printf("[%s] %s - %s%n", 
                mov.getDataHoraFormatada(),
                mov.getTipo().getDescricao(),
                mov.getValor());
        }
        System.out.println("==============================================\n");
    }

    public void realizarDeposito(Dinheiro valor) {
        try {
            contaService.realizarDeposito(valor);
            System.out.printf("Depósito de %s realizado com sucesso!%n", valor);
            System.out.printf("Novo saldo: %s%n%n", contaService.obterSaldo());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Erro no depósito: %s%n%n", e.getMessage());
        }
    }

    public void realizarSaque(Dinheiro valor) {
        try {
            contaService.realizarSaque(valor);
            System.out.printf("Saque de %s realizado com sucesso!%n", valor);
            System.out.printf("Novo saldo: %s%n%n", contaService.obterSaldo());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Erro no saque: %s%n%n", e.getMessage());
        }
    }
}
