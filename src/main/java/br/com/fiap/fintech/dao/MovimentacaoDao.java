package br.com.fiap.fintech.dao;

import br.com.fiap.fintech.factory.ConnectionFactory;
import br.com.fiap.fintech.model.Movimentacao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoDao {

    private Connection conexao;

    public MovimentacaoDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    public String insert(Movimentacao movimentacao) throws SQLException {  //Usar para apoio

        PreparedStatement stmt = conexao.prepareStatement(
                "INSERT INTO T_FINT_MOVIMENTACAO " +
                        "(id_movimentacao, id_conta, id_tipo, valor_mov, dt_mov, descricao_mov, dt_atualizacao_mov, status_mov) " +
                        "VALUES (SEQ_MOVIMENTACAO.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)"
        );

        stmt.setString(1, movimentacao.getIdConta());
        stmt.setString(2, movimentacao.getIdTipo());
        stmt.setDouble(3, movimentacao.getValorMov());
        stmt.setDate(4, Date.valueOf(movimentacao.getDtMov()));
        stmt.setString(5, movimentacao.getDescricaoMov());
        stmt.setDate(6, Date.valueOf(movimentacao.getDtAtualizacaoMov()));
        stmt.setString(7, movimentacao.getStatusMov());

        stmt.executeUpdate();
        stmt.close();

        PreparedStatement stmtId = conexao.prepareStatement(
                "SELECT SEQ_MOVIMENTACAO.CURRVAL FROM DUAL"
        );

        ResultSet rs = stmtId.executeQuery();

        String idGerado = null;

        if (rs.next()) {
            idGerado = rs.getString(1);
        }

        rs.close();
        stmtId.close();

        return idGerado;

    }

    public List<Movimentacao> getAll() throws SQLException {

        PreparedStatement stmt = conexao.prepareStatement(
                "SELECT * FROM T_FINT_MOVIMENTACAO ORDER BY dt_mov DESC"
        );

        ResultSet rs = stmt.executeQuery();

        List<Movimentacao> lista = new ArrayList<>();

        while (rs.next()) {
            String idMovimentacao = rs.getString("id_movimentacao");
            String idConta = rs.getString("id_conta");
            String idTipo = rs.getString("id_tipo");
            double valorMov = rs.getDouble("valor_mov");
            LocalDate dtMov = rs.getDate("dt_mov").toLocalDate();
            String descricaoMov = rs.getString("descricao_mov");
            LocalDate dtAtualizacaoMov = rs.getDate("dt_atualizacao_mov").toLocalDate();
            String statusMov = rs.getString("status_mov");

            Movimentacao movimentacao = new Movimentacao(
                    idMovimentacao,
                    idConta,
                    idTipo,
                    valorMov,
                    dtMov,
                    descricaoMov,
                    dtAtualizacaoMov,
                    statusMov
            );

            lista.add(movimentacao);
        }

        rs.close();
        stmt.close();

        return lista;
    }
}