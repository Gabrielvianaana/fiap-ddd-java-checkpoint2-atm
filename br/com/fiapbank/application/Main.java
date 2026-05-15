package br.com.fiapbank.application;

import br.com.fiapbank.model.*;
import br.com.fiapbank.presentation.InputCapture;
import br.com.fiapbank.presentation.TerminalBancarioController;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        InputCapture input = new InputCapture();
        
        try {
            // ============================================================
            // FASE A - CADASTRO E AUTENTICAÇÃO
            // ============================================================
            
            // Capturar nome do cliente
            String nomeCompleto = input.capturarNomeCompleto();
            Cliente cliente;
            try {
                cliente = new Cliente(nomeCompleto);
            } catch (IllegalArgumentException e) {
                input.exibirMensagem("Erro ao criar cliente: " + e.getMessage());
                input.fechar();
                return;
            }

            input.exibirMensagem("\nBem-vindo(a), %s!\n", cliente.getPrimeiroNome());

            // Cadastro de senha forte
            input.exibirMensagem("\n--- CADASTRO DE SENHA ---\n");
            input.exibirMensagem("A senha deve ter: mín. 8 caracteres, 1 número, 1 maiúscula e 1 caractere especial (!@#$%^&*()-_+=?><)\n");

            ContaAcesso contaAcesso = null;
            while (contaAcesso == null) {
                String senha = input.capturarSenha();
                try {
                    contaAcesso = new ContaAcesso(senha);
                    input.exibirMensagem("Senha cadastrada com sucesso!\n");
                } catch (IllegalArgumentException e) {
                    input.exibirMensagem("Senha fraca! " + e.getMessage() + "\n");
                }
            }

            // Criar conta inicial (Conta Corrente como exemplo)
            ContaFactory factory = ContaFactory.getInstance();
            Conta conta = factory.criarContaCorrente(cliente, contaAcesso, new Dinheiro("0.00"));

            // Autenticação com 3 tentativas
            input.exibirMensagem("\n--- AUTENTICAÇÃO ---\n");
            Integer tentativasRestantes = 3;
            Boolean autenticado = false;

            while (tentativasRestantes > 0) {
                String senhaLogin = input.capturarSenhaLogin();
                
                if (contaAcesso.autenticar(senhaLogin)) {
                    autenticado = true;
                    input.exibirMensagem("Acesso autorizado!\n");
                    break;
                } else {
                    tentativasRestantes--;
                    if (tentativasRestantes > 0) {
                        input.exibirMensagem("Senha incorreta! Tentativas restantes: %d\n", tentativasRestantes);
                    } else {
                        input.exibirMensagem("ACESSO BLOQUEADO\n");
                    }
                }
            }

            if (!autenticado) {
                input.fechar();
                return;
            }

            // ============================================================
            // FASE B - MENU PRINCIPAL (loop)
            // ============================================================

            ContaService contaService = new ContaService(conta);
            AutenticacaoService autService = new AutenticacaoService(conta);
            TerminalBancarioController controller = new TerminalBancarioController(contaService, autService);

            while (true) {
                controller.exibirMenuPrincipal();
                Integer opcao = input.capturarOpcaoMenu();

                if (opcao == null) {
                    input.exibirMensagem("Opção inválida! Digite um número entre 1 e 5.\n");
                    continue;
                }

                // ============================================================
                // FASE C - OPERAÇÕES BANCÁRIAS
                // ============================================================

                switch (opcao) {
                    case 1:
                        // Consultar Saldo
                        controller.exibirSaldo();
                        break;

                    case 2:
                        // Fazer Depósito
                        BigDecimal valorDeposito = input.capturarValor("Digite o valor do depósito: R$ ");
                        if (valorDeposito == null) {
                            input.exibirMensagem("Valor inválido!\n");
                        } else {
                            try {
                                controller.realizarDeposito(new Dinheiro(valorDeposito));
                            } catch (IllegalArgumentException e) {
                                input.exibirMensagem("Erro no depósito: %s\n", e.getMessage());
                            }
                        }
                        break;

                    case 3:
                        // Fazer Saque
                        BigDecimal valorSaque = input.capturarValor("Digite o valor do saque: R$ ");
                        if (valorSaque == null) {
                            input.exibirMensagem("Valor inválido!\n");
                        } else {
                            try {
                                controller.realizarSaque(new Dinheiro(valorSaque));
                            } catch (IllegalArgumentException e) {
                                input.exibirMensagem("Erro no saque: %s\n", e.getMessage());
                            }
                        }
                        break;

                    case 4:
                        // Histórico de Movimentações
                        controller.exibirMovimentacoes();
                        break;

                    case 5:
                        // Sair
                        input.exibirMensagem("\nO FIAP Bank agradece sua preferência!\n");
                        input.fechar();
                        return;

                    default:
                        input.exibirMensagem("Opção inválida! Digite um número entre 1 e 5.\n");
                }
            }

        } catch (Exception e) {
            input.exibirMensagem("Erro inesperado: %s\n", e.getMessage());
            e.printStackTrace();
        } finally {
            input.fechar();
        }
    }
}
