package org.pedro.com.br.view;

import org.pedro.com.br.controller.LoginController;
import org.pedro.com.br.model.NivelPermissao;
import org.pedro.com.br.model.Usuario;
import org.pedro.com.br.util.InputHelper;

public class LoginView {

    private final LoginController loginController;

    public LoginView(LoginController loginController) {
        this.loginController = loginController;
    }

    public void cabecalho() {

        UtilView.separador();
        System.out.println("      \uD83D\uDC64 MENU DE LOGIN");
        UtilView.separador();

    }

    public void menu() {

        System.out.println(" 1️⃣ - Entrar");
        System.out.println(" 2️⃣ - Cadastrar novo usuário");
        UtilView.separadorSimples();
        System.out.println(" 0️⃣ - Sair");

    }

    public void register() {

        String name = InputHelper.lerNome("Novo usuário: ");
        String email = InputHelper.lerEmail("Novo email: ");
        String password = InputHelper.lerNome("Nova senha: ");
        UtilView.menuDePermissoes();
        NivelPermissao levelPermission = InputHelper.lerNivelDePermissao("Escolha o nivel de permissão: ");

        if(loginController.registerUser(name, email, password, levelPermission)) {
            UtilView.exibirMensagemSucesso("Usuário cadastrado com sucesso.");
            return;
        }

        UtilView.exibirMensagemErro("Usuário indisponível.");

    }

    public boolean logar() {
        String email = InputHelper.lerEmail("Email: ");
        String senha = InputHelper.lerNome("Senha: ");

        Usuario user = loginController.logar(email, senha);

        if(user != null) {
            UtilView.exibirMensagemSucesso("Login efetuado com sucesso.");
            UtilView.exibirMensagem("Seja bem-vindo " + user.getNome() + "!");
            return true;
        }
        UtilView.exibirMensagemErro("Informações inválidas.");
        return false;
    }

    public boolean startLogin() {
        int opcao;

        do {
            cabecalho();
            menu();
            UtilView.separador();
            opcao = InputHelper.lerInt("Escolha: ");
            UtilView.separador();
            switch(opcao) {
                case 1 -> {
                    if(logar()) {
                        return true;
                    }
                }
                case 2 -> register();
                case 0 -> UtilView.exibirMensagem("Saindo...");
            }
        } while (opcao !=0);

        return false;
    }

}
