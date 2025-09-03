package org.pedro.com.br.model;

public enum Tipo {
    RECEITA(1, "Receita"),
    DESPESA(2, "Despesa");

    private final int numTipo;
    private final String descricao;

    Tipo(int numTipo, String descricao) {
        this.numTipo = numTipo;
        this.descricao = descricao;
    }

    public int getNumTipo() {
        return numTipo;
    }

    public String getDescricao() {
        return descricao;
    }
}
