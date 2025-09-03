package org.pedro.com.br.model;

import java.time.LocalDate;

public class Lancamento {
    private int id;
    private String nome;
    private double valor;
    private LocalDate data;
    private int categoriaId;
    private PagamentoTipo formaDePagamento;
    private int contaId;
    private String observacao;

    public Lancamento(String nome, double valor, LocalDate data, int categoria, PagamentoTipo formaDePagamento, int conta, String observacao) {
        this.nome = nome;
        this.valor = valor;
        this.data = data;
        this.categoriaId = categoria;
        this.formaDePagamento = formaDePagamento;
        this.contaId = conta;
        this.observacao = observacao;
    }

    public Lancamento() {
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getCategoria() {
        return categoriaId;
    }

    public void setCategoria(int categoria) {
        this.categoriaId = categoria;
    }

    public PagamentoTipo getFormaDePagamento() {
        return formaDePagamento;
    }

    public void setFormaDePagamento(PagamentoTipo formaDePagamento) {
        this.formaDePagamento = formaDePagamento;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getConta() {
        return contaId;
    }

    public void setConta(int conta) {
        this.contaId = conta;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome +
                " | Valor: " +  valor  +
                " | Id conta: " + contaId +
                " | Data: " + data +
                " | Id da categoria: " + categoriaId +
                " | Forma de pagamento: " + formaDePagamento +
                " | Observação: " + observacao;
    }
}
