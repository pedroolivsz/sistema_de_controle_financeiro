package org.pedro.com.br.model;

import java.util.Objects;

public class Categoria {
    private int id;
    private String nome;
    private Tipo tipo;

    public Categoria(String nome, Tipo tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public Categoria() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Tipo: " + tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(), tipo);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Categoria objComp = (Categoria) obj;
        return this.nome.equalsIgnoreCase(objComp.getNome()) && this.tipo == objComp.getTipo();
    }
}
