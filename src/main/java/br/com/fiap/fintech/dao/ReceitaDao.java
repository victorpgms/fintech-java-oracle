package br.com.fiap.fintech.dao;

import br.com.fiap.fintech.factory.ConnectionFactory;
import br.com.fiap.fintech.model.Receita;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReceitaDao {

    private Connection conexao;

    public ReceitaDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    public void insert(Receita receita) throws SQLException {

        MovimentacaoDao movimentacaoDao = new MovimentacaoDao();

        String idGerado = movimentacaoDao.insert(receita);

        PreparedStatement stmt = conexao.prepareStatement(
                "INSERT INTO T_FINT_RECEITA " +
                        "(id_movimentacao, origem_receita, rec_recorrente) " +
                        "VALUES (?, ?, ?)"
        );

        stmt.setString(1, idGerado);
        stmt.setString(2, receita.getOrigemReceita());
        stmt.setString(3, receita.getRecorrente());

        stmt.executeUpdate();
        stmt.close();
    }

    public List<Receita> getAll() throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "SELECT m.id_movimentacao, m.id_conta, m.id_tipo, m.valor_mov, " +
                        "m.dt_mov, m.descricao_mov, m.dt_atualizacao_mov, m.status_mov, " +
                        "r.origem_receita, r.rec_recorrente " +
                        "FROM T_FINT_MOVIMENTACAO m " +
                        "JOIN T_FINT_RECEITA r ON m.id_movimentacao = r.id_movimentacao " +
                        "ORDER BY m.dt_mov DESC"
        );

        ResultSet rs = stmt.executeQuery();

        List<Receita> lista = new ArrayList<>();

        while (rs.next()) {

            LocalDate dtMov = rs.getDate("dt_mov").toLocalDate();
            LocalDate dtAtualizacao = rs.getDate("dt_atualizacao_mov").toLocalDate();

            Receita receita = new Receita(
                    rs.getString("id_movimentacao"),
                    rs.getString("id_conta"),
                    rs.getString("id_tipo"),
                    rs.getDouble("valor_mov"),
                    dtMov,
                    rs.getString("descricao_mov"),
                    dtAtualizacao,
                    rs.getString("status_mov"),
                    rs.getString("origem_receita"),
                    rs.getString("rec_recorrente")
            );

            lista.add(receita);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}