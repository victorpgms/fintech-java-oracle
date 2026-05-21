package br.com.fiap.fintech.view;

import br.com.fiap.fintech.dao.InvestimentoDao;
import br.com.fiap.fintech.model.Investimento;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TesteInvestimento {

    public static void main(String[] args) {

        try {
            InvestimentoDao dao = new InvestimentoDao();

            dao.insert(new Investimento(
                    "CONTA001",
                    "TP003",
                    500.00,
                    LocalDate.of(2026, 4, 12),
                    "Aplicação Tesouro Direto",
                    LocalDate.now(),
                    "Ativa",
                    "Tesouro Selic",
                    "Nubank",
                    5.75
            ));

            dao.insert(new Investimento(
                    "CONTA001",
                    "TP003",
                    1000.00,
                    LocalDate.of(2026, 4, 20),
                    "Aplicação CDB",
                    LocalDate.now(),
                    "Ativa",
                    "CDB",
                    "Nubank",
                    12.30
            ));

            List<Investimento> investimentos = dao.getAll();

            System.out.println("==== INVESTIMENTOS ====");

            for (Investimento investimento : investimentos) {
                System.out.println(investimento);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao acessar o banco:");
            System.err.println(e.getMessage());
        }
    }
}