package br.com.fiapbank.model;

public class Cliente {
    private final String nomeCompleto;
    private final String primeiroNome;

    public Cliente(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome completo não pode ser nulo ou vazio");
        }
        String nomeTrimmed = nomeCompleto.trim();
        if (!nomeTrimmed.contains(" ")) {
            throw new IllegalArgumentException("Nome deve conter pelo menos um sobrenome");
        }
        
        this.nomeCompleto = nomeTrimmed;
        this.primeiroNome = nomeTrimmed.split(" ")[0];
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getPrimeiroNome() {
        return primeiroNome;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cliente cliente = (Cliente) obj;
        return nomeCompleto.equals(cliente.nomeCompleto);
    }

    @Override
    public int hashCode() {
        return nomeCompleto.hashCode();
    }

    @Override
    public String toString() {
        return nomeCompleto;
    }
}
