package org.pedro.com.br;

import org.pedro.com.br.controller.CategoriaController;
import org.pedro.com.br.controller.ContaController;
import org.pedro.com.br.controller.LancamentoController;
import org.pedro.com.br.controller.LoginController;
import org.pedro.com.br.core.SistemaDeControle;
import org.pedro.com.br.repository.CategoriaRepository;
import org.pedro.com.br.repository.ContaRepository;
import org.pedro.com.br.repository.LancamentoRepository;
import org.pedro.com.br.repository.LoginRepository;
import org.pedro.com.br.service.CategoriaService;
import org.pedro.com.br.service.ContaService;
import org.pedro.com.br.service.LancamentoService;
import org.pedro.com.br.service.LoginService;
import org.pedro.com.br.view.*;

public class Main {
    public static void main(String[] args) {

        ContaRepository contaRepository = new ContaRepository();
        LancamentoRepository lancamentoRepository = new LancamentoRepository();

        ContaService contaService = new ContaService(contaRepository);
        CategoriaService categoriaService = new CategoriaService(new CategoriaRepository());
        LancamentoService lancamentoService = new LancamentoService(contaService, lancamentoRepository);
        LoginService loginService = new LoginService(new LoginRepository());


        LoginController loginController = new LoginController(loginService);
        CategoriaController categoriaController = new CategoriaController(categoriaService);
        ContaController contaController = new ContaController(contaService, loginController);
        LancamentoController lancamentoController = new LancamentoController(contaController, categoriaController, lancamentoService);

        CategoriaView categoriaView = new CategoriaView(categoriaController);
        ContaView contaView = new ContaView(contaController);
        LancamentoView lancamentoView = new LancamentoView(lancamentoController, contaController);
        LoginView loginView = new LoginView(loginController);
        SistemaDeControleView sistemaDeControleView = new SistemaDeControleView(loginController, contaController,
                contaView, categoriaView, lancamentoView);

        SistemaDeControle sistemaDeControle = new SistemaDeControle(loginController, categoriaController,
                contaController, lancamentoController, categoriaView, contaView, lancamentoView, loginView, sistemaDeControleView);

        sistemaDeControle.startSystem();
    }
}
