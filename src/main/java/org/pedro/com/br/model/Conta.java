package org.pedro.com.br.model;

public class Conta {
    private int id;
    private int idUsuario;
    private String nome;
    private double saldo;

    public Conta(int idUsuario, String nome, double saldo) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.saldo = saldo;
    }

    public Conta() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Saldo: R$" + saldo;
    }
}
