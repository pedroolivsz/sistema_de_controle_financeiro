package org.pedro.com.br.view;

import org.pedro.com.br.controller.ContaController;
import org.pedro.com.br.model.Conta;
import org.pedro.com.br.util.InputHelper;

import java.util.List;

public class ContaView {

    private final ContaController contaController;

    public ContaView(ContaController contaController) {
        this.contaController = contaController;
    }

    public static void cabecalho() {
        UtilView.separador();
        UtilView.exibirMensagem("      CONTROLE DE CONTAS");
        UtilView.separador();
    }

    public static void menu() {
        System.out.println("1️⃣ - Adicionar conta");
        System.out.println("2️⃣ - Sacar dinheiro");
        System.out.println("3️⃣ - Depositar dinheiro");
        System.out.println("4️⃣ - Listar contas");
        System.out.println("5️⃣ - Atualizar conta");
        System.out.println("6️⃣ - Deletar conta");
        System.out.println("0️⃣ - Sair");
    }

    public boolean checkExistenceOfAccount() {
        if(contaController.checkAccounts()) {
            UtilView.exibirMensagemErro("Nenhuma conta registrada. Crie uma conta para continuar.");
            return true;
        }
        return false;
    }

    public void create() {

        String nameAccount = InputHelper.lerNome("Nome completo: ");

        double currentBalance = InputHelper.lerDouble("Saldo atual: ");

        if(nameAccount == null) {
            UtilView.exibirMensagemErro("Preencha os campos corretamente.");
            return;
        }

        if(contaController.createAccount(nameAccount, currentBalance)) {
            UtilView.exibirMensagemSucesso("Conta criada com sucesso.");
            return;
        }

        UtilView.exibirMensagemErro("Erro ao criar conta.");

    }

    public void list() {

        List<Conta> accounts = contaController.listAccounts();

        if (accounts.isEmpty()) {
            UtilView.exibirMensagemErro("Lista vazia.");
            return;
        }

        for (Conta showAccount : accounts) {
            System.out.println(showAccount);
        }

    }

    public void updateName() {

        int searchId = InputHelper.lerInt("Insira o ID da conta que deseja alterar: ");

        if (contaController.searchId(searchId) == null) {
            UtilView.exibirMensagemErro("Conta não encontrada.");
            return;
        }

        String name = InputHelper.lerNome("Nome completo: ");

        if(name == null) {
            UtilView.exibirMensagemErro("Preecha os campos corretamente.");
            return;
        }

        contaController.updateAccountName(searchId, name);

        UtilView.exibirMensagemSucesso("Conta alterada com sucesso.");

    }

    public void delete() {

        int searchId = InputHelper.lerInt("Insira o ID da conta que deseja excluir: ");

        if(contaController.deleteAccount(searchId)) {

            UtilView.exibirMensagemSucesso("Conta excluída com sucesso.");
            return;

        }

        UtilView.exibirMensagemErro("Conta não encontrada.");

    }

    public void depositMoney() {

        int id = InputHelper.lerInt("Insira o ID da conta que deseja depositar: ");

        double depositValue = InputHelper.lerDouble("Insira o valor que deseja depositar: ");

        if(contaController.depositMoney(id, depositValue)) {

            UtilView.exibirMensagemSucesso("Valor depositado com sucesso.");
            return;

        }

        UtilView.exibirMensagemErro("Conta não encontrada.");

    }

    public void withdrawMoney() {

        int id = InputHelper.lerInt("Insira o ID da conta que deseja sacar: ");

        double value = InputHelper.lerDouble("Insira o valor que deseja sacar: ");

        if (contaController.searchId(id) == null) {
            UtilView.exibirMensagemErro("Conta não encontrada.");
            return;
        }

        if(contaController.withdrawMoney(id, value)) {

            UtilView.exibirMensagemSucesso("Valor sacado com sucesso.");
            return;

        }

        UtilView.exibirMensagemErro("Saldo insuficiente.");

    }

    public void iniciar() {
        int opcao;

        do {
            cabecalho();
            menu();
            UtilView.separador();
            opcao = InputHelper.lerInt("Escolha: ");
            UtilView.separador();
            switch(opcao) {
                case 0 -> UtilView.exibirMensagemSucesso("Saindo...");
                case 1 -> create();
                case 2 -> {
                    if(checkExistenceOfAccount()) {
                        UtilView.exibirMensagemErro("Nenhuma conta registrada. Crie uma conta para continuar.");
                        break;
                    }
                    withdrawMoney();
                }
                case 3 -> {
                    if(checkExistenceOfAccount()) { break; }
                    depositMoney();
                }
                case 4 -> list();
                case 5 -> {
                    if(checkExistenceOfAccount()) { break; }
                    updateName();
                }
                case 6 -> {
                    if(checkExistenceOfAccount()) { break; }
                    delete();
                }
                default -> UtilView.exibirMensagemErro("Opção inválida");
            }
        } while(opcao!=0);
    }
}
