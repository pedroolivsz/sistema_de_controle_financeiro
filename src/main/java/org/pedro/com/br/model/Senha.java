package org.pedro.com.br.model;

public class Senha {

    private String senhaTexto;

    public Senha(String senhaTexto) {
        this.senhaTexto = senhaTexto;
    }

    public Senha() {}

    public String getSenhaTexto() {
        return senhaTexto;
    }

    public void setSenhaTexto(String senhaTexto) {
        this.senhaTexto = senhaTexto;
    }

    @Override
    public String toString() {
        return getSenhaTexto();
    }
}
