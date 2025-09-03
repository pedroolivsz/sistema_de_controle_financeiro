package org.pedro.com.br.controller;

import org.pedro.com.br.model.*;
import org.pedro.com.br.service.LancamentoService;

import java.time.LocalDate;
import java.util.List;

public class LancamentoController {


    private final ContaController contaController;
    private final CategoriaController categoriaController;
    private final LancamentoService lancamentoService;

    public LancamentoController(ContaController contaController,
                                CategoriaController categoriaController, LancamentoService lancamentoService) {
        this.contaController = contaController;
        this.categoriaController = categoriaController;
        this.lancamentoService = lancamentoService;
    }

    public boolean createRelease(int idAccount, String name, double value, int idCategoryRelease,
                                 PagamentoTipo paymentMethod, String observationRelease) {

        LocalDate dataLancamento = LocalDate.now();

        Categoria categoria = categoriaController.buscarPorId(idCategoryRelease);

        if (categoria == null) {
            return false;
        }

        lancamentoService.changeBalanceCreate(categoria.getTipo(), idAccount, value);

        Lancamento novoLancamento = new Lancamento(name, value, dataLancamento, idCategoryRelease,
                paymentMethod, idAccount, observationRelease);

        lancamentoService.create(novoLancamento);

        return true;
    }

    public List<Lancamento> listAllByIdAccount(int idAccount) {

        Conta account = contaController.searchId(idAccount);

        if (account == null) {
            return null;
        }

        return lancamentoService.listByIdAccount(idAccount);

    }

    public List<Lancamento> listAll() {
        return lancamentoService.listAll();
    }

    public boolean updateRelease(int idAccount, int idRelease, String nameRelease, double value, String option,
                                 int idCategoryRelease, PagamentoTipo paymentMethod, String observationRelease) {

        Lancamento oldRelease = lancamentoService.searchById(idRelease);

        if (lancamentoService.searchById(idRelease) == null) {
            return false;
        }

        LocalDate dateRelease = oldRelease.getData();

        if (option.equalsIgnoreCase("s")) {
            dateRelease = LocalDate.now();
        }

        Categoria category = categoriaController.buscarPorId(idCategoryRelease);

        if (category == null) {
            return false;
        }

        lancamentoService.atualizarSaldo(category.getTipo(), idAccount, oldRelease.getValor(), value);

        Lancamento newRelease = new Lancamento(nameRelease, value, dateRelease, idCategoryRelease,
                paymentMethod, idAccount, observationRelease);

        lancamentoService.update(idRelease, newRelease);

        return true;
    }


    public boolean deleteRelease(int idRelease) {

        Lancamento lancamento = lancamentoService.searchById(idRelease);

        if(lancamento == null) {
            return false;
        }

        Categoria categoryRelease = categoriaController.buscarPorId(lancamento.getCategoria());

        if(categoryRelease == null) {
            return false;
        }

        lancamentoService.changeBalanceDelete(categoryRelease.getTipo(), lancamento.getConta(), lancamento.getValor());

        lancamentoService.delete(idRelease);

        return true;
    }
}