package org.pedro.com.br.repository;

import org.pedro.com.br.model.Lancamento;
import org.pedro.com.br.model.PagamentoTipo;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LancamentoRepository{

    public void create(Lancamento release) {

        String sqlInsert = "INSERT INTO lancamentos(nome, valor, data, categoria_id, forma_de_pagamento, conta_id, observacao) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlInsert)) {

            preparedStatement.setString(1, release.getNome());
            preparedStatement.setDouble(2, release.getValor());
            preparedStatement.setDate(3, Date.valueOf(release.getData()));
            preparedStatement.setInt(4, release.getCategoria());
            preparedStatement.setString(5, release.getFormaDePagamento().name());
            preparedStatement.setInt(6, release.getConta());
            preparedStatement.setString(7, release.getObservacao());

            preparedStatement.executeUpdate();

        } catch (SQLException sqlException) {

            sqlException.printStackTrace();

        }
    }

    public List<Lancamento> list() {

        List<Lancamento> releases = new ArrayList<>();
        String sqlSelect = "SELECT * FROM lancamentos";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlSelect)) {

            while(resultSet.next()) {

                releases.add(map(resultSet));

            }

        } catch (SQLException sqlException) {

            sqlException.printStackTrace();

        }

        return releases;

    }

    public List<Lancamento> listByIdAccount(int idAccount) {

        List<Lancamento> releases = new ArrayList<>();
        String sqlSelect = "SELECT * FROM lancamentos WHERE conta_id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlSelect)) {

            preparedStatement.setInt(1, idAccount);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()) {

                releases.add(map(resultSet));

            }

            return releases;

        } catch (SQLException sqlException) {

            sqlException.printStackTrace();

        }

        return Collections.emptyList();

    }

    public void update(int id, Lancamento newRelease) {

        String sqlUpdate = "UPDATE lancamentos SET nome = ?, valor = ?, data = ?, categoria_id = ?, forma_de_pagamento = ?, observacao = ? WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdate)) {

            preparedStatement.setString(1, newRelease.getNome());
            preparedStatement.setDouble(2, newRelease.getValor());
            preparedStatement.setDate(3, Date.valueOf(newRelease.getData()));
            preparedStatement.setInt(4, newRelease.getCategoria());
            preparedStatement.setString(5, newRelease.getFormaDePagamento().name());
            preparedStatement.setString(6, newRelease.getObservacao());
            preparedStatement.setInt(7, id);

            preparedStatement.executeUpdate();

        } catch (SQLException sqlException) {

            sqlException.printStackTrace();

        }
    }

    public void delete(int id) {

        String sqlDelete = "DELETE FROM lancamentos WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlDelete)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();


        } catch (SQLException sqlException) {

            sqlException.printStackTrace();

        }
    }

    public Lancamento searchById(int id) {

        String sqlSelectSearch = "SELECT * FROM lancamentos WHERE id = ?";

        try(Connection connection = DriverManager.getConnection(ConfigRepository.getUrl(),
                ConfigRepository.getUser(), ConfigRepository.getPassword());
            PreparedStatement preparedStatement = connection.prepareStatement(sqlSelectSearch)) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()) {

                Lancamento release = new Lancamento();
                release.setId(resultSet.getInt("id"));
                release.setNome(resultSet.getString("nome"));
                release.setValor(resultSet.getDouble("valor"));
                Date data = resultSet.getDate("data");
                release.setData(data.toLocalDate());
                release.setCategoria(resultSet.getInt("categoria_id"));
                release.setFormaDePagamento(PagamentoTipo.valueOf(resultSet.getString("forma_de_pagamento")));
                release.setConta(resultSet.getInt("conta_id"));
                release.setObservacao(resultSet.getString("observacao"));
                return release;

            }

        } catch (SQLException sqlException) {

            sqlException.printStackTrace();

        }

        return null;

    }

    public Lancamento map(ResultSet resultSet) throws SQLException {
        Lancamento release = new Lancamento();
        release.setId(resultSet.getInt("id"));
        release.setNome(resultSet.getString("nome"));
        release.setValor(resultSet.getDouble("valor"));
        Date data = resultSet.getDate("data");
        release.setData(data.toLocalDate());
        release.setCategoria(resultSet.getInt("categoria_id"));
        release.setFormaDePagamento(PagamentoTipo.valueOf(resultSet.getString("forma_de_pagamento")));
        release.setConta(resultSet.getInt("conta_id"));
        release.setObservacao(resultSet.getString("observacao"));
        return release;
    }
}
