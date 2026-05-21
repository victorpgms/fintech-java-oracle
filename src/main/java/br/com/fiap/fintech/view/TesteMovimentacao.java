package br.com.fiap.fintech.view;

import br.com.fiap.fintech.dao.MovimentacaoDao;
import br.com.fiap.fintech.model.Movimentacao;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TesteMovimentacao {

    public static void main(String[] args) {

        try {
            MovimentacaoDao dao = new MovimentacaoDao();

            System.out.println("==== MOVIMENTAÇÕES CADASTRADAS ====");
            System.out.println("Observação: para inserir novas movimentações, utilize TesteReceita, TesteDespesa ou TesteInvestimento.");
            System.out.println();

            List<Movimentacao> movimentacoes = dao.getAll();

            for (Movimentacao movimentacao : movimentacoes) {
                System.out.println(movimentacao);
            }
            System.out.println("\nObservação: para inserir novas movimentações, utilize TesteReceita, TesteDespesa ou TesteInvestimento.");

        } catch (SQLException e) {
            System.err.println("Erro ao acessar o banco");
            System.err.println(e.getMessage());
        }
    }
}
