package org.pedro.com.br.core;

import org.pedro.com.br.controller.CategoriaController;
import org.pedro.com.br.controller.ContaController;
import org.pedro.com.br.controller.LancamentoController;
import org.pedro.com.br.controller.LoginController;
import org.pedro.com.br.util.InputHelper;
import org.pedro.com.br.view.*;

public class SistemaDeControle {

    private final LoginController loginController;
    private final CategoriaController categoriaController;
    private final ContaController contaController;
    private final LancamentoController lancamentoController;

    private final CategoriaView categoriaView;
    private final ContaView contaView;
    private final LancamentoView lancamentoView;
    private final LoginView loginView;
    private final SistemaDeControleView sistemaDeControleView;

    public SistemaDeControle(LoginController loginController, CategoriaController categoriaController,
                             ContaController contaController, LancamentoController lancamentoController,
                             CategoriaView categoriaView, ContaView contaView, LancamentoView lancamentoView,
                             LoginView loginView, SistemaDeControleView sistemaDeControleView) {
        this.loginController = loginController;
        this.categoriaController = categoriaController;
        this.contaController = contaController;
        this.lancamentoController = lancamentoController;
        this.categoriaView = categoriaView;
        this.contaView = contaView;
        this.lancamentoView = lancamentoView;
        this.loginView = loginView;
        this.sistemaDeControleView = sistemaDeControleView;
    }

    public void startSystem() {
        if(loginView.startLogin()) {
            sistemaDeControleView.startCruds();
        }
    }

}
