package org.pedro.com.br.service;

import org.pedro.com.br.model.Conta;
import org.pedro.com.br.repository.ContaRepository;

import java.util.List;

public class ContaService {

    private final ContaRepository contaRepository;

    public ContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public boolean checkAccounts() {
        List<Conta> verificarContas = contaRepository.list();
        return verificarContas.isEmpty();
    }

    public void create(Conta account) {

        contaRepository.create(account);

    }

    public List<Conta> listAll() {

        return contaRepository.list();

    }

    public void updateName(int id, String name) {

        contaRepository.updateName(id, name);

    }

    public void delete(int id) {

        contaRepository.delete(id);

    }

    public Conta searchId(int id) {

        return contaRepository.searchId(id);

    }

    public void deposit(int id, double value) {

        contaRepository.deposit(id, value);

    }

    public boolean withdraw(int id, double value) {

        return contaRepository.withdraw(id, value);

    }

    public double totalBalance(int idUser) {

        double totalBalance = 0;

        List<Conta> accounts = contaRepository.listByUser(idUser);

        for(Conta account : accounts) {
            totalBalance += account.getSaldo();
        }

        return totalBalance;
    }
}
