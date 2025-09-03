package org.pedro.com.br.view;

import org.pedro.com.br.controller.ContaController;
import org.pedro.com.br.controller.LancamentoController;
import org.pedro.com.br.model.Lancamento;
import org.pedro.com.br.model.PagamentoTipo;
import org.pedro.com.br.util.InputHelper;

import java.util.List;

public class LancamentoView {
    private final LancamentoController lancamentoController;
    private final ContaController contaController;

    public LancamentoView(LancamentoController lancamentoController, ContaController contaController) {
        this.lancamentoController = lancamentoController;
        this.contaController = contaController;
    }

    public static void cabecalho() {
        UtilView.separador();
        System.out.println("     CONTROLE FINANCEIRO");
        UtilView.separador();
    }

    public static void menu() {
        System.out.println(" 1️⃣ - Adicionar lançamento");
        System.out.println(" 2️⃣ - Listar lançamentos por conta");
        System.out.println(" 3️⃣ - Listar todos os lançamentos");
        System.out.println(" 4️⃣ - Atualizar lançamento");
        System.out.println(" 5️⃣ - Deletar lançamento");
        UtilView.separadorSimples();
        System.out.println(" 0️⃣ - Sair");
    }

    public void create() {

        int idAccount = InputHelper.lerInt("ID da conta relacionada ao lançamento: ");

        if(contaController.searchId(idAccount) == null) {
            UtilView.exibirMensagemErro("Conta não encontrada.");
            return;
        }

        String nameRelease = InputHelper.lerNome("Nome do lançamento: ");

        double value = InputHelper.lerDouble("Valor: ");

        int idCategoryRelease = InputHelper.lerInt("Id da categoria: ");

        UtilView.menuTiposPagamento();
        PagamentoTipo paymentMethod = InputHelper.lerPagamento("Forma de pagamento: ");

        String observationRelease = InputHelper.lerNome("Observação sobre o lançamento: ");

        if(nameRelease == null || paymentMethod == null || observationRelease == null) {
            UtilView.exibirMensagemErro("Entrada inválida. Tente novamente.");
            return;
        }

        if(lancamentoController.createRelease(idAccount, nameRelease, value, idCategoryRelease, paymentMethod, observationRelease)) {
            UtilView.exibirMensagemSucesso("Lançamento criado com sucesso.");
            return;
        }

        UtilView.exibirMensagemErro("Erro ao criar lançamento. Categoria não encontrada.");

    }

    public void listByIdAccount() {

        int idAccount = InputHelper.lerInt("ID da conta relacionada aos lançamentos: ");

        if(contaController.searchId(idAccount) == null) {
            UtilView.exibirMensagemErro("Conta não encontrada.");
            return;
        }

        List<Lancamento> releases = lancamentoController.listAllByIdAccount(idAccount);

        if(releases.isEmpty()) {
            UtilView.exibirMensagemErro("Não há lançamentos registrados");
            return;
        }

        for(Lancamento showRelease : releases) {
            System.out.println(showRelease);
        }

    }

    public void listAll() {

        List<Lancamento> releases = lancamentoController.listAll();

        if(releases.isEmpty()) {
            UtilView.exibirMensagemErro("Não hà lançamentos registrados");
            return;
        }

        for(Lancamento showRelease : releases) {
            System.out.println(showRelease);
        }

    }

    public void update() {

        int idAccount = InputHelper.lerInt("ID da conta relacionada ao lançamento: ");

        if(contaController.searchId(idAccount) == null) {
            UtilView.exibirMensagemErro("Conta não encontrada.");
            return;
        }

        int idRelease = InputHelper.lerInt("Insira o ID do lançamento que deseja alterar: ");

        String nameRelease = InputHelper.lerNome("Nome do lançamento: ");

        double value = InputHelper.lerDouble("Valor: ");

        String option = InputHelper.lerConfirmacao("Deseja atualizar a data do lançamento [s/n]?");

        int idCategoryRelease = InputHelper.lerInt("Id da categoria: ");

        UtilView.menuTiposPagamento();
        PagamentoTipo paymentMethod = InputHelper.lerPagamento("Forma de pagamento: ");

        String observationRelease = InputHelper.lerNome("Observação sobre o lançamento: ");

        if(nameRelease == null || option == null || paymentMethod == null || observationRelease == null) {
            UtilView.exibirMensagemErro("Entrada inválida. Tente novamente.");
            return;
        }

        if(lancamentoController.updateRelease(idAccount, idRelease, nameRelease, value, option, idCategoryRelease,
                paymentMethod, observationRelease)) {
            UtilView.exibirMensagemSucesso("Lançamento atualizado com sucesso.");
            return;
        }

        UtilView.exibirMensagemErro("Erro ao atualizar lançamento. Verifique os dados informados.");
    }

    public void delete() {

        int idAccount = InputHelper.lerInt("ID da conta relacionada ao lançamento: ");

        if(contaController.searchId(idAccount) == null) {
            UtilView.exibirMensagemErro("Conta não encontrada.");
            return;
        }

        int idRelease = InputHelper.lerInt("Insira o ID do lançamento que deseja deletar: ");

        if(lancamentoController.deleteRelease(idRelease)) {
            UtilView.exibirMensagemSucesso("Lançamento deletado com sucesso.");
            return;
        }

        UtilView.exibirMensagemErro("Erro ao deletar lançamento. Verifique os dados informados.");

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
                case 0 -> UtilView.exibirMensagemSucesso("Encerrando sistema...");
                case 1 -> create();
                case 2 -> listByIdAccount();
                case 3 -> listAll();
                case 4 -> update();
                case 5 -> delete();
                default -> UtilView.exibirMensagemErro("Opção inválida.");
            }
        } while(opcao!=0);
    }
}
