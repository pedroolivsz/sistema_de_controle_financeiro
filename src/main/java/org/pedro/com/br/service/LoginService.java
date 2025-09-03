package org.pedro.com.br.service;

import org.pedro.com.br.model.Usuario;
import org.pedro.com.br.repository.LoginRepository;

public class LoginService {

    private final LoginRepository loginRepository;
    private Usuario loggedUser;

    public LoginService(LoginRepository loginRepository) {
        this.loginRepository = loginRepository;
    }

    public boolean createNewUser(Usuario newUser) {

        if(authenticateUser(newUser.getNome(), newUser.getEmail()) != null) {
            return false;
        }

        loginRepository.register(newUser);

        return true;

    }

    public Usuario loginUser(String email, String password) {

        Usuario user = loginRepository.login(email, password);

        if(user != null) {
            return this.loggedUser = user;
        }

        return null;

    }

    public Usuario getLoggedUser() {
        return loggedUser;
    }

    public Usuario authenticateUser(String name, String email) {

        return loginRepository.authenticate(name, email);

    }

}
