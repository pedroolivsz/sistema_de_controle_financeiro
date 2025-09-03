package org.pedro.com.br.model;

public class Email {

    private String enderecoEmail;

    public Email(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    public Email() {}

    public String getEnderecoEmail() {
        return enderecoEmail;
    }

    public void setEnderecoEmail(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public String toString() {
        return getEnderecoEmail();
    }
}
