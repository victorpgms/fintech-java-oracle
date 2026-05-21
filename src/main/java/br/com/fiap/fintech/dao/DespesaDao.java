package br.com.fiap.fintech.dao;

import br.com.fiap.fintech.factory.ConnectionFactory;
import br.com.fiap.fintech.model.Despesa;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DespesaDao {

    private Connection conexao;

    public DespesaDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    public void insert(Despesa despesa) throws SQLException {

        MovimentacaoDao movimentacaoDao = new MovimentacaoDao();

        String idGerado = movimentacaoDao.insert(despesa);

        PreparedStatement stmt = conexao.prepareStatement(
                "INSERT INTO T_FINT_DESPESA " +
                        "(id_movimentacao, categoria_despesa, dt_despesa, pago) " +
                        "VALUES (?, ?, ?, ?)"
        );

        stmt.setString(1, idGerado);
        stmt.setString(2, despesa.getCategoriaDespesa());
        stmt.setDate(3, Date.valueOf(despesa.getDtDespesa()));
        stmt.setString(4, despesa.getPago());

        stmt.executeUpdate();
        stmt.close();
    }

    public List<Despesa> getAll() throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "SELECT m.id_movimentacao, m.id_conta, m.id_tipo, m.valor_mov, " +
                        "m.dt_mov, m.descricao_mov, m.dt_atualizacao_mov, m.status_mov, " +
                        "d.categoria_despesa, d.dt_despesa, d.pago " +
                        "FROM T_FINT_MOVIMENTACAO m " +
                        "JOIN T_FINT_DESPESA d ON m.id_movimentacao = d.id_movimentacao " +
                        "ORDER BY m.dt_mov DESC"
        );

        ResultSet rs = stmt.executeQuery();

        List<Despesa> lista = new ArrayList<>();

        while (rs.next()) {

            LocalDate dtMov = rs.getDate("dt_mov").toLocalDate();
            LocalDate dtAtualizacao = rs.getDate("dt_atualizacao_mov").toLocalDate();
            LocalDate dtDespesa = rs.getDate("dt_despesa").toLocalDate();

            Despesa despesa = new Despesa(
                    rs.getString("id_movimentacao"),
                    rs.getString("id_conta"),
                    rs.getString("id_tipo"),
                    rs.getDouble("valor_mov"),
                    dtMov,
                    rs.getString("descricao_mov"),
                    dtAtualizacao,
                    rs.getString("status_mov"),
                    rs.getString("categoria_despesa"),
                    dtDespesa,
                    rs.getString("pago")
            );

            lista.add(despesa);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}