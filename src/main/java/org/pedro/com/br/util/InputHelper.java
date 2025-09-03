package org.pedro.com.br.util;

import org.pedro.com.br.model.Categoria;
import org.pedro.com.br.model.NivelPermissao;
import org.pedro.com.br.model.PagamentoTipo;
import org.pedro.com.br.model.Tipo;
import org.pedro.com.br.service.PagamentoService;
import org.pedro.com.br.service.ValidarInput;
import org.pedro.com.br.view.UtilView;

import java.util.Scanner;

public class InputHelper {
    private static final Scanner scan = new Scanner(System.in);
    public static final ValidarInput VALIDADOR_INPUT = new ValidarInput();

    public static String lerNome(String mensagem) {
        String nome;
        do {
            System.out.print(mensagem);
            nome = scan.nextLine().trim();
        } while(!VALIDADOR_INPUT.validarNome(nome));
        return nome;
    }

    public static NivelPermissao lerNivelDePermissao(String mensagem) {
        int nivel;
        do {
            System.out.print(mensagem);
            nivel = scan.nextInt();
            switch(nivel) {
                case 1 -> {
                    return NivelPermissao.USUARIO;
                }
                case 2 -> {
                    return NivelPermissao.GERENTE;
                }
                case 3 -> {
                    return NivelPermissao.ADMINISTRADOR;
                }
                default -> UtilView.exibirMensagemErro("Insira uma opção válida.");
            }
        } while(true);
    }

    public static Tipo lerTipagem(String mensagem) {
        int numTipo;
        do {
            numTipo = lerInt(mensagem);
            switch(numTipo) {
                case 1 -> { return Tipo.RECEITA; }
                case 2 -> { return Tipo.DESPESA; }
                default -> UtilView.exibirMensagemErro("Insira uma opção válida.");
            }
        } while(true);
    }

    public static Categoria lerCategoria(String mensagem) {
        Tipo tipoCategotia = lerTipagem(mensagem);
        String nomeCategoria = lerNome("Nome da categoria: ");
        return new Categoria(nomeCategoria, tipoCategotia);
    }

    public static PagamentoTipo lerPagamento(String mensagem) {
        PagamentoService pagamentoService = new PagamentoService();
        int opcao = lerInt(mensagem);
        return pagamentoService.escolherFormaDePagamento(opcao);
    }

    public static String lerEmail(String mensagem) {
        System.out.print(mensagem);
        return scan.nextLine();
    }

    public static int lerInt(String mensagem) {
        while(true) {
            System.out.print(mensagem);
            if(scan.hasNextInt()) {
                int quantidade = scan.nextInt();
                scan.nextLine();
                if(VALIDADOR_INPUT.validarInt(quantidade)) {
                    return quantidade;
                }
            } else {
                UtilView.exibirMensagemErro("Valor inválido. Insira um valor inteiro!");
                scan.nextLine();
            }
        }
    }

    public static double lerDouble(String mensagem) {
        while(true) {
            System.out.print(mensagem);
            String entrada = scan.next().replace(",", ".");
            scan.nextLine();
            try {
                double valor = Double.parseDouble(entrada);
                if(valor >= 0) {
                    return valor;
                } else {
                    UtilView.exibirMensagemErro("Valor inválido. Insira um valor positivo.");
                }
            } catch(NumberFormatException e) {
                UtilView.exibirMensagemErro("Valor inválido. Insira um valor decimal!");
                e.printStackTrace();
            }
        }
    }

    public static String lerConfirmacao(String mensagem) {
        String resposta;
        do {
            UtilView.exibirMensagem(mensagem + " (s/n): ");
            resposta = scan.next().trim().toLowerCase();
            if(!resposta.equals("s") && !resposta.equals("n")) {
                UtilView.exibirMensagemErro("Resposta inválida. Responda apenas com 's' ou 'n'.");
            }
        } while(!resposta.equals("s") && !resposta.equals("n"));
        scan.nextLine();
        return resposta;
    }

    public static void fecharScanner() {
        scan.close();
    }
}
