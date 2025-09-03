package org.pedro.com.br.service;

import org.pedro.com.br.model.PagamentoTipo;

public class PagamentoService {
    public PagamentoTipo escolherFormaDePagamento(int opcao) {
        switch(opcao) {
            case 1 -> {
                return PagamentoTipo.DINHEIRO;
            }
            case 2 -> {
                return PagamentoTipo.PIX;
            }
            case 3 -> {
                return PagamentoTipo.CARTAO_DEBITO;
            }
            case 4 -> {
                return PagamentoTipo.CARTAO_CREDITO;
            }
            default -> {
                return null;
            }
        }
    }
}
