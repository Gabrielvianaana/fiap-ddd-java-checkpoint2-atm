package br.com.fiapbank.model;

import java.time.LocalDate;
import java.util.UUID;

public abstract class BaseEntity {
    private final String id;
    private final LocalDate dataCriacao;

    protected BaseEntity() {
        this.id = UUID.randomUUID().toString();
        this.dataCriacao = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BaseEntity that = (BaseEntity) obj;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
