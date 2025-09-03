package org.pedro.com.br.controller;

import org.pedro.com.br.model.Usuario;
import org.pedro.com.br.model.NivelPermissao;
import org.pedro.com.br.service.LoginService;

public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    public boolean registerUser(String name, String email, String password, NivelPermissao levelPermission) {

        Usuario newUser = new Usuario(name, email, password, levelPermission);

        return loginService.createNewUser(newUser);


    }

    public Usuario logar(String email, String password) {

        return loginService.loginUser(email, password);

    }

    public Usuario loggedUser() {

        return loginService.getLoggedUser();

    }
}
