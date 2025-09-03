package org.pedro.com.br.service;

import org.pedro.com.br.view.UtilView;

public class ValidarInput implements Validador {
    @Override
    public boolean validarNome(String nome) {
        if(nome.isEmpty()) {
            UtilView.exibirMensagemErro("O nome não pode estar vazio.");
            return false;
        } else if(nome.length() < 2) {
            UtilView.exibirMensagemErro("O nome é muito pequeno.");
            return false;
        } else if(nome.matches("\\d+")) {
            UtilView.exibirMensagemErro("O nome não pode conter apenas números.");
            return false;
        } else if(!nome.matches("[A-Za-zÀ-ÖØ-öø-ÿ0-9 ]+")) {
            UtilView.exibirMensagemErro("O nome deve conter apenas letras, números e espaços.");
            return false;
        } else if(!Character.isLetter(nome.charAt(0))) {
            UtilView.exibirMensagemErro("O nome não pode começar com números.");
            return false;
        } else {
            return true;
        }
    }

    @Override
    public boolean validarInt(int inteiro) {
        if(inteiro < 0) {
            UtilView.exibirMensagemErro("A valor não pode ser negativo");
            return false;
        } if(inteiro > 99999) {
            UtilView.exibirMensagemErro("Número muito grande.");
            return false;
        }
        return true;
    }
}
