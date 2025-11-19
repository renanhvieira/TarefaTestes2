package br.com.rpires.model;

import java.util.Objects;

public class Contrato {
    private Long id;
    private String descricao;

    public Contrato() {}

    public Contrato(Long id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contrato)) return false;
        Contrato contrato = (Contrato) o;
        return Objects.equals(id, contrato.id) &&
                Objects.equals(descricao, contrato.descricao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, descricao);
    }

    @Override
    public String toString() {
        return "Contrato{id=" + id + ", descricao='" + descricao + "'}";
    }
}
