package br.com.fiap.fintech.view;

import br.com.fiap.fintech.dao.DespesaDao;
import br.com.fiap.fintech.model.Despesa;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TesteDespesa {

    public static void main(String[] args) {

        try {
            DespesaDao dao = new DespesaDao();

            dao.insert(new Despesa(
                    "CONTA001",
                    "TP002", // Despesa
                    120.50,
                    LocalDate.of(2026, 4, 5),
                    "Compra no mercado",
                    LocalDate.now(),
                    "Ativa",
                    "Alimentação",
                    LocalDate.of(2026, 4, 5),
                    "S"
            ));

            dao.insert(new Despesa(
                    "CONTA001",
                    "TP002", // Despesa
                    89.90,
                    LocalDate.of(2026, 4, 8),
                    "Conta de internet",
                    LocalDate.now(),
                    "Ativa",
                    "Serviços",
                    LocalDate.of(2026, 4, 8),
                    "S"
            ));

            List<Despesa> despesas = dao.getAll();

            System.out.println("==== DESPESAS ====");

            for (Despesa despesa : despesas) {
                System.out.println(despesa);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao acessar o banco:");
            System.err.println(e.getMessage());
        }
    }
}