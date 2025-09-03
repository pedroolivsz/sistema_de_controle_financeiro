package org.pedro.com.br.service;

import org.pedro.com.br.model.Lancamento;
import org.pedro.com.br.model.Tipo;
import org.pedro.com.br.repository.LancamentoRepository;

import java.util.List;

public class LancamentoService {

    private final ContaService contaService;
    private final LancamentoRepository lancamentoRepository;

    public LancamentoService(ContaService contaService, LancamentoRepository lancamentoRepository) {
        this.contaService = contaService;
        this.lancamentoRepository = lancamentoRepository;
    }

    public void create(Lancamento release) {

        lancamentoRepository.create(release);

    }

    public List<Lancamento> listAll() {

        return lancamentoRepository.list();

    }

    public List<Lancamento> listByIdAccount(int idAccount) {

        return lancamentoRepository.listByIdAccount(idAccount);

    }

    public void update(int id, Lancamento release) {

        lancamentoRepository.update(id, release);

    }

    public void delete(int id) {

        lancamentoRepository.delete(id);

    }

    public Lancamento searchById(int id) {
        return lancamentoRepository.searchById(id);
    }

    public void changeBalanceCreate(Tipo tipo, int idConta, double valor) {

        switch (tipo) {
            case DESPESA -> contaService.withdraw(idConta, valor);
            case RECEITA -> contaService.deposit(idConta, valor);
        }

    }

    public void changeBalanceDelete(Tipo tipo, int idConta, double valor) {

        switch (tipo) {
            case DESPESA -> contaService.deposit(idConta, valor);
            case RECEITA -> contaService.withdraw(idConta, valor);
        }

    }

    public void atualizarSaldo(Tipo tipo, int idConta, double antigoValor, double novoValor) {

        if(novoValor > antigoValor && tipo == Tipo.DESPESA) {

            double diferencaDeValor = novoValor - antigoValor;

            contaService.withdraw(idConta, diferencaDeValor);

        } else if(novoValor < antigoValor && tipo == Tipo.DESPESA) {

            double diferencaDeValor = antigoValor - novoValor;

            contaService.deposit(idConta, diferencaDeValor);

        } else if(novoValor > antigoValor && tipo == Tipo.RECEITA) {

            double diferencaDeValor = novoValor - antigoValor;

            contaService.deposit(idConta, diferencaDeValor);

        } else if(novoValor < antigoValor && tipo == Tipo.RECEITA) {

            double diferencaDeValor = antigoValor - novoValor;

            contaService.withdraw(idConta, diferencaDeValor);

        }

    }

}
