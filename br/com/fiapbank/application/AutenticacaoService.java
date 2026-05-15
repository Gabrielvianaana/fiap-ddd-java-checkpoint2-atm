package br.com.fiapbank.application;

import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.ContaAcesso;

public class AutenticacaoService {
    private Conta contaAtual;

    public AutenticacaoService(Conta conta) {
        this.contaAtual = conta;
    }

    public Boolean autenticar(String senha) {
        if (contaAtual == null) {
            throw new IllegalStateException("Conta não inicializada");
        }

        ContaAcesso acesso = contaAtual.getContaAcesso();
        
        if (acesso.isBloqueada()) {
            throw new IllegalStateException("Conta bloqueada por excesso de tentativas");
        }

        Boolean autenticado = acesso.autenticar(senha);

        if (!autenticado) {
            // Decrementar tentativas e atualizar a conta
            ContaAcesso novaAcesso = acesso.decrementarTentativas();
            // Note: em um cenário real, isso seria persistido em BD
            // Por enquanto, apenas retornamos o resultado
        }

        return autenticado;
    }

    public Conta getContaAtual() {
        return contaAtual;
    }

    public void setContaAtual(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("Conta não pode ser nula");
        }
        this.contaAtual = conta;
    }
}
