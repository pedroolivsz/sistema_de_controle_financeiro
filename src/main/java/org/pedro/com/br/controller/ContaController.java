package org.pedro.com.br.controller;

import org.pedro.com.br.model.Conta;
import org.pedro.com.br.model.Usuario;
import org.pedro.com.br.service.ContaService;

import java.util.List;

public class ContaController {

    private final LoginController loginController;
    private final ContaService contaService;

    public ContaController(ContaService contaService, LoginController loginController) {
        this.contaService = contaService;
        this.loginController = loginController;
    }

    public boolean checkAccounts() {
        return contaService.checkAccounts();
    }

    public boolean createAccount(String name, double balance) {

        Usuario loggedUser = loginController.loggedUser();

        if(loggedUser == null) {
            return false;
        }

        Conta novaConta = new Conta(loggedUser.getId(), name, balance);

        contaService.create(novaConta);

        return true;

    }

    public List<Conta> listAccounts() { return contaService.listAll(); }

    public void updateAccountName(int id, String name) {

        contaService.updateName(id, name);

    }

    public boolean deleteAccount(int id) {

        if (contaService.searchId(id) == null) {
            return false;
        }

        contaService.delete(id);

        return true;

    }

    public boolean depositMoney(int id, double value) {

        if (contaService.searchId(id) == null) {
            return false;
        }

        contaService.deposit(id, value);
        return true;
    }

    public boolean withdrawMoney(int id, double balance) {

        return contaService.withdraw(id, balance);

    }

    public double totalAccountBalance() {

        Usuario loggedUser = loginController.loggedUser();

        return contaService.totalBalance(loggedUser.getId());

    }

    public Conta searchId(int id) {
        return contaService.searchId(id);
    }
}
