package org.pedro.com.br.model;

import java.util.Objects;

public class Usuario {

    private int id;
    private String nome;
    private Email email = new Email();
    private Senha senha = new Senha();
    private NivelPermissao nivelDePermissao;

    public Usuario(String nome, String email, String senha, NivelPermissao nivelDePermissao) {
        this.nome = nome;
        this.email = new Email(email);
        this.senha = new Senha(senha);
        this.nivelDePermissao = nivelDePermissao;
    }

    public Usuario() {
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

    public String getEmail() {
        return email.getEnderecoEmail();
    }

    public void setEmail(String emailEntrada) {
        if(this.email == null) this.email = new Email(emailEntrada);
        this.email.setEnderecoEmail(emailEntrada);
    }

    public Email getEmailObj() { return email; }

    public Senha getSenhaObj() { return senha; }

    public String getSenha() {
        return senha.getSenhaTexto();
    }

    public void setSenha(String senha) {
        if(this.senha == null) this.senha = new Senha(senha);
        this.senha.setSenhaTexto(senha);
    }

    public NivelPermissao getNivelDePermissao() {
        return nivelDePermissao;
    }

    public void setNivelDePermissao(NivelPermissao nivelDePermissao) {
        this.nivelDePermissao = nivelDePermissao;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public boolean equals(Object userComp) {
        if(this == userComp) return true;
        if(!(userComp instanceof Usuario usuario)) return false;
        return getId() == usuario.getId();
    }
}
