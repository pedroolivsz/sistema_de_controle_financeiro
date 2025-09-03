package org.pedro.com.br.repository;

import org.pedro.com.br.model.Conta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContaRepository {

    public void create(Conta newAccount) {

        String sqlInsert = "INSERT INTO contas(nome, saldo, id_usuario) VALUES(?, ?, ?)";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)) {

            preparedStatement.setString(1, newAccount.getNome());
            preparedStatement.setDouble(2, newAccount.getSaldo());
            preparedStatement.setInt(3, newAccount.getIdUsuario());

            preparedStatement.executeUpdate();

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }

    }

    public List<Conta> list() {

        List<Conta> accounts = new ArrayList<>();

        String sqlSelect = "SELECT * FROM contas";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlSelect)) {

            while (resultSet.next()) {
                Conta conta = new Conta();
                conta.setId(resultSet.getInt("id"));
                conta.setNome(resultSet.getString("nome"));
                conta.setSaldo(resultSet.getDouble("saldo"));
                conta.setIdUsuario(resultSet.getInt("id_usuario"));
                accounts.add(conta);
            }
            return accounts;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
            return null;
        }
    }

    public List<Conta> listByUser(int idUser) {

        List<Conta> accounts = new ArrayList<>();

        String sqlSelect = "SELECT * FROM contas WHERE id_usuario = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlSelect)) {

            preparedStatement.setInt(1, idUser);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Conta conta = new Conta();
                conta.setId(resultSet.getInt("id"));
                conta.setNome(resultSet.getString("nome"));
                conta.setSaldo(resultSet.getDouble("saldo"));
                conta.setIdUsuario(resultSet.getInt("id_usuario"));
                accounts.add(conta);
            }
            return accounts;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
            return null;
        }
    }

    public void updateName(int id, String name) {

        Conta oldAccount = searchId(id);

        if(oldAccount != null) {

            String sqlUpdate = "UPDATE contas SET nome = ? WHERE id = ?";

            try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                    ConfigRepository.getUser(), ConfigRepository.getPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)) {

                preparedStatement.setString(1, name);
                preparedStatement.setInt(2, id);

                preparedStatement.executeUpdate();

            } catch (SQLException sqlException) {

                sqlException.printStackTrace();

            }
        }
    }

    public void delete(int id) {

        String sqlDelete = "DELETE FROM contas WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlDelete)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

        } catch (SQLException sqlException) {

            sqlException.printStackTrace();

        }
    }

    public Conta searchId(int id) {

        String sqlSelect = "SELECT * FROM contas WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlSelect)) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()) {
                Conta conta = new Conta();
                conta.setId(resultSet.getInt("id"));
                conta.setNome(resultSet.getString("nome"));
                conta.setSaldo(resultSet.getDouble("saldo"));
                return conta;
            }
        } catch(SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    public void deposit(int id, double value) {

        Conta account = searchId(id);

        if(account != null && value > 0) {

            String sqlDepositar = "UPDATE contas SET saldo = saldo + ? WHERE id = ?";

            try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                    ConfigRepository.getUser(), ConfigRepository.getPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(sqlDepositar)) {

                preparedStatement.setDouble(1, value);
                preparedStatement.setInt(2, id);

                preparedStatement.executeUpdate();

            } catch (SQLException sqlException) {

                sqlException.printStackTrace();

            }
        }

    }

    public boolean withdraw(int id, double valor) {

        Conta account = searchId(id);

        if(account != null && valor <= account.getSaldo()) {

            String sqlWithdraw = "UPDATE contas SET saldo = saldo - ? WHERE id = ? AND saldo >= ?";

            try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                    ConfigRepository.getUser(), ConfigRepository.getPassword());
                PreparedStatement preparedStatement = connection.prepareStatement(sqlWithdraw)) {

                preparedStatement.setDouble(1, valor);
                preparedStatement.setInt(2, id);
                preparedStatement.setDouble(3, valor);

                return preparedStatement.executeUpdate() > 0;

            } catch (SQLException sqlException) {

                sqlException.printStackTrace();

            }
        }
        return false;
    }

}
