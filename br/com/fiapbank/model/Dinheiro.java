package br.com.fiapbank.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Dinheiro {
    private final BigDecimal valor;

    public Dinheiro(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor não pode ser nulo ou negativo");
        }
        this.valor = valor.setScale(2, RoundingMode.HALF_UP);
    }

    public Dinheiro(String valor) {
        try {
            BigDecimal parsedValue = new BigDecimal(valor).setScale(2, RoundingMode.HALF_UP);
            if (parsedValue.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Valor não pode ser negativo");
            }
            this.valor = parsedValue;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor inválido: " + valor);
        }
    }

    public Dinheiro(Integer valor) {
        this(new BigDecimal(valor));
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Dinheiro somar(Dinheiro outro) {
        if (outro == null) {
            throw new IllegalArgumentException("Outro valor não pode ser nulo");
        }
        return new Dinheiro(this.valor.add(outro.valor));
    }

    public Dinheiro subtrair(Dinheiro outro) {
        if (outro == null) {
            throw new IllegalArgumentException("Outro valor não pode ser nulo");
        }
        BigDecimal resultado = this.valor.subtract(outro.valor);
        if (resultado.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Resultado não pode ser negativo");
        }
        return new Dinheiro(resultado);
    }

    public Boolean isPositivo() {
        return valor.compareTo(BigDecimal.ZERO) > 0;
    }

    public Boolean isMaiorOuIgual(Dinheiro outro) {
        if (outro == null) {
            throw new IllegalArgumentException("Outro valor não pode ser nulo");
        }
        return valor.compareTo(outro.valor) >= 0;
    }

    public Boolean ehMenorQue(Dinheiro outro) {
        if (outro == null) {
            throw new IllegalArgumentException("Outro valor não pode ser nulo");
        }
        return valor.compareTo(outro.valor) < 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dinheiro dinheiro = (Dinheiro) obj;
        return valor.compareTo(dinheiro.valor) == 0;
    }

    @Override
    public int hashCode() {
        return valor.hashCode();
    }

    @Override
    public String toString() {
        return String.format("R$ %.2f", valor);
    }
}
