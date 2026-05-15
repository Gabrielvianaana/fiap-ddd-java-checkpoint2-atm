package br.com.fiapbank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimentacao {
    
    public enum TipoMovimentacao {
        DEPOSITO("DEPOSITO"),
        SAQUE("SAQUE"),
        TAXA("TAXA"),
        RENDIMENTO("RENDIMENTO");

        private final String descricao;

        TipoMovimentacao(String descricao) {
            this.descricao = descricao;
        }

        public String getDescricao() {
            return descricao;
        }
    }

    private final LocalDateTime dataHora;
    private final TipoMovimentacao tipo;
    private final Dinheiro valor;

    public Movimentacao(TipoMovimentacao tipo, Dinheiro valor) {
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de movimentação não pode ser nulo");
        }
        if (valor == null) {
            throw new IllegalArgumentException("Valor não pode ser nulo");
        }
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public Dinheiro getValor() {
        return valor;
    }

    public String getDataHoraFormatada() {
        return dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Movimentacao that = (Movimentacao) obj;
        return tipo == that.tipo && 
               valor.equals(that.valor) && 
               dataHora.equals(that.dataHora);
    }

    @Override
    public int hashCode() {
        return tipo.hashCode() ^ valor.hashCode() ^ dataHora.hashCode();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s", getDataHoraFormatada(), tipo.descricao, valor);
    }
}
