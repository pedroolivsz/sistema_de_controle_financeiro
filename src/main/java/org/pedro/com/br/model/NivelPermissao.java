package org.pedro.com.br.model;

public enum NivelPermissao {
    ADMINISTRADOR(3, "Acesso total"),
    GERENTE(2, "Acesso intermediario"),
    USUARIO(1, "Acesso básico");

    private final int nivel;
    private final String descricao;

    NivelPermissao(int nivel, String descricao) {
        this.nivel = nivel;
        this.descricao = descricao;
    }

    public int getNivel() { return nivel; }

    public String getDescricao() { return descricao; }
}
