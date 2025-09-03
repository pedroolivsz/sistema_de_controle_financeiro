package org.pedro.com.br.repository;

import org.pedro.com.br.model.Categoria;
import org.pedro.com.br.model.Tipo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepository {

    public void create(Categoria categoria) {

        String slqInsert = "INSERT INTO categorias(nome, tipo) VALUES (?, ?)";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(slqInsert)) {

            preparedStatement.setString(1, categoria.getNome());
            preparedStatement.setString(2, categoria.getTipo().name());

            preparedStatement.executeUpdate();

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    public List<Categoria> list() {

        List<Categoria> categorias = new ArrayList<>();

        String sqlSelect = "SELECT * FROM categorias";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlSelect)) {

            while(resultSet.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(resultSet.getInt("id"));
                categoria.setNome(resultSet.getString("nome"));
                categoria.setTipo(Tipo.valueOf(resultSet.getString("tipo")));
                categorias.add(categoria);
            }

        } catch(SQLException sqlException) {
            sqlException.printStackTrace();
        }

        return categorias;
    }

    public void update(int id, Categoria novaCategoria) {

        String sqlUpdate = "UPDATE categorias SET nome = ?, tipo = ? WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)) {

            preparedStatement.setString(1, novaCategoria.getNome());
            preparedStatement.setString(2, novaCategoria.getTipo().name());
            preparedStatement.setInt(3, id);

            preparedStatement.executeUpdate();

        } catch(SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    public void delete(int id) {

        String sqlDelete = "DELETE FROM categorias WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlDelete)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

        } catch(SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    public Categoria searchIdCategory(int id) {

        String sqlSelectBusca = "SELECT * FROM categorias WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlSelectBusca)) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(resultSet.getInt("id"));
                categoria.setNome(resultSet.getString("nome"));
                categoria.setTipo(Tipo.valueOf(resultSet.getString("tipo")));
                return categoria;
            }
        } catch(SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }
}
