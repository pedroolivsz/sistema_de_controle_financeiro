package org.pedro.com.br.view;

import org.pedro.com.br.controller.ContaController;
import org.pedro.com.br.controller.LoginController;
import org.pedro.com.br.model.Usuario;
import org.pedro.com.br.util.InputHelper;

import java.time.LocalDate;

public class SistemaDeControleView {

    private final LoginController loginController;
    private final ContaController contaController;
    private final ContaView contaView;
    private final CategoriaView categoriaView;
    private final LancamentoView lancamentoView;

    public SistemaDeControleView(LoginController loginController, ContaController contaController,
                                 ContaView contaView, CategoriaView categoriaView,
                                 LancamentoView lancamentoView) {
        this.loginController = loginController;
        this.contaController = contaController;
        this.contaView = contaView;
        this.categoriaView = categoriaView;
        this.lancamentoView = lancamentoView;
    }

    public static void cabecalho(Usuario usuario, double saldo) {
        UtilView.separador();
        UtilView.exibirMensagem("     \uD83D\uDCCA SISTEMA FINACEIRO");
        UtilView.separador();
        UtilView.exibirMensagem("\uD83D\uDC64 Usuário: " + usuario.getNome());
        UtilView.exibirMensagem("\uD83D\uDCB0 Saldo: R$" + saldo);
        UtilView.exibirMensagem("\uD83D\uDCC5: " + LocalDate.now());
        UtilView.separador();
    }

    public static void menu() {
        System.out.println(" 1️⃣ - Gestão de lançamentos");
        System.out.println(" 2️⃣ - Gestão de categorias");
        System.out.println(" 3️⃣ - Gestão de contas (Saldo)");
        UtilView.separadorSimples();
        System.out.println(" 0️⃣ - Logout");
    }

    public void startCruds() {
        int opcao;

        do {
            SistemaDeControleView.cabecalho(loginController.loggedUser(), contaController.totalAccountBalance());
            SistemaDeControleView.menu();
            UtilView.separador();
            opcao = InputHelper.lerInt("Escolha: ");
            UtilView.separador();
            switch(opcao) {
                case 0 -> UtilView.exibirMensagemSucesso("Saindo...");
                case 1 -> {
                    if(contaView.checkExistenceOfAccount()) { break; }
                    lancamentoView.iniciar();
                }
                case 2 -> {
                    if(contaView.checkExistenceOfAccount()) { break; }
                    categoriaView.iniciar();
                }
                case 3 -> contaView.iniciar();
                default -> UtilView.exibirMensagemErro("Opção inválida");
            }
        } while(opcao!=0);

    }

}
