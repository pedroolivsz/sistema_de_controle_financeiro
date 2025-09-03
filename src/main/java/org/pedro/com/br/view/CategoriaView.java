package org.pedro.com.br.view;

import org.pedro.com.br.controller.CategoriaController;
import org.pedro.com.br.model.Categoria;
import org.pedro.com.br.model.Tipo;
import org.pedro.com.br.util.InputHelper;

import java.util.List;

public class CategoriaView {

    private final CategoriaController categoriaController;

    public CategoriaView(CategoriaController categoriaController) {
        this.categoriaController = categoriaController;
    }

    public static void cabecalho() {
        UtilView.separador();
        UtilView.exibirMensagem("    CONTROLE DE CATEGORIAS");
        UtilView.separador();
    }

    public static void menu() {
        System.out.println(" 1️⃣ - Adicionar categoria");
        System.out.println(" 2️⃣ - Listar categoria");
        System.out.println(" 3️⃣ - Atualizar categoria");
        System.out.println(" 4️⃣ - Deletar categoria");
        UtilView.separadorSimples();
        System.out.println(" 0️⃣ - Sair");
    }

    public void create() {

        String nameCategory = InputHelper.lerNome("Nome: ");

        UtilView.menuTipos();

        Tipo typeCategory = InputHelper.lerTipagem("Tipo da categoria: ");

        if(nameCategory == null || typeCategory == null) {
            UtilView.exibirMensagemErro("Erro, preecha todos os campos.");
            return;
        }

        if(categoriaController.createCategory(nameCategory, typeCategory)) {

            UtilView.exibirMensagemSucesso("Categoria criada com sucesso.");

            return;

        }

        UtilView.exibirMensagemErro("Erro. Uma categoria com esses dados já existe.");

    }

    public void list() {

        List<Categoria> categorias = categoriaController.listCategories();

        if(categorias.isEmpty()) {
            UtilView.exibirMensagemErro("Lista vazia.");
            return;
        }

        for(Categoria exibirCategoria : categorias) {
            System.out.println(exibirCategoria);
        }

    }

    public void update() {

        int searchId = InputHelper.lerInt("Insira o ID da categoria que deseja alterar: ");

        if(categoriaController.buscarPorId(searchId) == null) {

            UtilView.exibirMensagemErro("Categoria não encontrada.");
            return;

        }

        String nameCategory = InputHelper.lerNome("Nome: ");

        UtilView.menuTipos();
        Tipo typeCategory = InputHelper.lerTipagem("Tipo da categoria: ");

        if(nameCategory == null || typeCategory == null) {
            UtilView.exibirMensagemErro("Erro, preecha todos os campos corretamente.");
            return;
        }

        if(categoriaController.updateCategories(searchId, nameCategory, typeCategory)){

            UtilView.exibirMensagemSucesso("Categoria atualizada com sucesso.");
            return;

        }

        UtilView.exibirMensagemErro("Erro. Já existe uma categoria com esses dados.");

    }

    public void delete() {

        int searchId = InputHelper.lerInt("Insira o ID da categoria que deseja excluir: ");

        if(categoriaController.deleteCategory(searchId)) {

            UtilView.exibirMensagemSucesso("Categoria deletada com sucesso.");
            return;

        }

        UtilView.exibirMensagemErro("Categoria não encontrada.");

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
                case 2 -> list();
                case 3 -> update();
                case 4 -> delete();
                default -> UtilView.exibirMensagemErro("Opção inválida");
            }
        } while(opcao!=0);

    }
}
