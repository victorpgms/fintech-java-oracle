package br.com.fiap.fintech.view;

import br.com.fiap.fintech.factory.ConnectionFactory;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) {

        try {
            Connection conexao = ConnectionFactory.getConnection();
            System.out.println("Conexão realizada com sucesso!");
            conexao.close();

        } catch (SQLException e) {
            System.err.println("Erro ao conectar no banco:");
            System.err.println(e.getMessage());
        }
    }
}