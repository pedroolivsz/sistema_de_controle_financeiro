package org.pedro.com.br.repository;

import org.pedro.com.br.model.Usuario;
import org.pedro.com.br.model.NivelPermissao;

import java.sql.*;

public class LoginRepository {

    private final Usuario loggedUser = new Usuario();

    public Usuario map(ResultSet resultSet) throws SQLException {
        Usuario user = new Usuario();
        user.setId(resultSet.getInt("id"));
        user.setNome(resultSet.getString("nome"));
        user.setEmail(resultSet.getString("email"));
        user.setSenha(resultSet.getString("senha"));
        user.setNivelDePermissao(NivelPermissao.valueOf(resultSet.getString("nivel_permissao")));
        return user;
    }

    public void register(Usuario newUser) {

        String sqlInsert = "INSERT INTO usuarios(nome, email, senha, nivel_permissao) VALUES (?, ?, ?, ?)";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)) {

            preparedStatement.setString(1, newUser.getNome());
            preparedStatement.setString(2, newUser.getEmail());
            preparedStatement.setString(3, newUser.getSenha());
            preparedStatement.setString(4, newUser.getNivelDePermissao().name());

            preparedStatement.executeUpdate();

        } catch(SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    public Usuario login(String email, String password) {

        String sqlSelect = "SELECT * FROM usuarios WHERE email = ? AND senha = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement statement = connection.prepareStatement(sqlSelect)) {

            statement.setString(1, email);
            statement.setString(2, password);

            try(ResultSet resultSet = statement.executeQuery()) {

                if(resultSet.next()) return map(resultSet);

            }

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }

        return null;
    }

    public Usuario authenticate(String name, String email) {

        String sqlSelect = "SELECT * FROM usuarios WHERE nome = ? AND email = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement statement = connection.prepareStatement(sqlSelect)) {

            statement.setString(1, name);
            statement.setString(2, email);

            try(ResultSet resultSet = statement.executeQuery()) {

                if(resultSet.next()) return map(resultSet);

            }

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }

        return null;
    }

    public Usuario getLoggedUser() {
        return this.loggedUser;
    }

}
