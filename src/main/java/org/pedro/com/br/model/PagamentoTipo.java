package org.pedro.com.br.model;

public enum PagamentoTipo {
    DINHEIRO(1, "Pagamento em espécie"),
    PIX(2, "Pagamento no Pix"),
    CARTAO_DEBITO(3, "Pagamento no débito"),
    CARTAO_CREDITO(4, "Pagamento no crédito");

    private final int numPagamento;
    private final String tipoPagamento;

    PagamentoTipo(int numPagamento, String tipoPagamento) {
        this.numPagamento = numPagamento;
        this.tipoPagamento = tipoPagamento;
    }

    public int getNumPagamento() {
        return numPagamento;
    }

    public String getTipoPagamento() {
        return tipoPagamento;
    }
}
