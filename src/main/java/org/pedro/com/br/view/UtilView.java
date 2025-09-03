package org.pedro.com.br.view;

public class UtilView {

    public static final String RESET = "\u001B[0m";
    public static final String BLUE = "\u001B[34m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";

    public static void separador() {
        System.out.println("===============================");
    }

    public static void separadorSimples() {
        System.out.println("-------------------------------");
    }

    public static void menuDePermissoes() {
        separadorSimples();
        System.out.println("Níveis de permissão:");
        separadorSimples();
        System.out.println(" 1️⃣ - Usuário");
        System.out.println(" 2️⃣ - Gerente");
        System.out.println(" 3️⃣ - Administrador");
        separadorSimples();

    }

    public static void menuTipos() {
        separadorSimples();
        System.out.println(" 1️⃣ - Receita");
        System.out.println(" 2️⃣ - Despesa");
        separadorSimples();

    }

    public static void menuTiposPagamento() {
        separadorSimples();
        System.out.println(" 1️⃣ - Dinheiro em espécie");
        System.out.println(" 2️⃣ - Pix");
        System.out.println(" 3️⃣ - Débito");
        System.out.println(" 4️⃣ - Crédito");
        separadorSimples();
    }

    public static void exibirMensagemSucesso(String mensagem) {
        System.out.println("✅ " + mensagem);
    }

    public static void exibirMensagemErro(String mensagem) { System.out.println("❌ " + mensagem); }

    public static void exibirMensagem(String mensagem) { System.out.println(mensagem); }
}
