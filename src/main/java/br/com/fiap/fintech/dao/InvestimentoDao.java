package br.com.fiap.fintech.dao;

import br.com.fiap.fintech.factory.ConnectionFactory;
import br.com.fiap.fintech.model.Investimento;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InvestimentoDao {

    private Connection conexao;

    public InvestimentoDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    public void insert(Investimento investimento) throws SQLException {

        MovimentacaoDao movimentacaoDao = new MovimentacaoDao();

        String idGerado = movimentacaoDao.insert(investimento);

        PreparedStatement stmt = conexao.prepareStatement(
                "INSERT INTO T_FINT_INVESTIMENTO " +
                        "(id_movimentacao, inv_tipo_ativo, inv_instituicao, inv_vl_rendimento) " +
                        "VALUES (?, ?, ?, ?)"
        );

        stmt.setString(1, idGerado);
        stmt.setString(2, investimento.getTipoAtivo());
        stmt.setString(3, investimento.getInstituicao());
        stmt.setDouble(4, investimento.getValorRendimento());

        stmt.executeUpdate();
        stmt.close();
    }

    public List<Investimento> getAll() throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "SELECT m.id_movimentacao, m.id_conta, m.id_tipo, m.valor_mov, " +
                        "m.dt_mov, m.descricao_mov, m.dt_atualizacao_mov, m.status_mov, " +
                        "i.inv_tipo_ativo, i.inv_instituicao, i.inv_vl_rendimento " +
                        "FROM T_FINT_MOVIMENTACAO m " +
                        "JOIN T_FINT_INVESTIMENTO i ON m.id_movimentacao = i.id_movimentacao " +
                        "ORDER BY m.dt_mov DESC"
        );

        ResultSet rs = stmt.executeQuery();

        List<Investimento> lista = new ArrayList<>();

        while (rs.next()) {

            LocalDate dtMov = rs.getDate("dt_mov").toLocalDate();
            LocalDate dtAtualizacao = rs.getDate("dt_atualizacao_mov").toLocalDate();

            Investimento investimento = new Investimento(
                    rs.getString("id_movimentacao"),
                    rs.getString("id_conta"),
                    rs.getString("id_tipo"),
                    rs.getDouble("valor_mov"),
                    dtMov,
                    rs.getString("descricao_mov"),
                    dtAtualizacao,
                    rs.getString("status_mov"),
                    rs.getString("inv_tipo_ativo"),
                    rs.getString("inv_instituicao"),
                    rs.getDouble("inv_vl_rendimento")
            );

            lista.add(investimento);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}