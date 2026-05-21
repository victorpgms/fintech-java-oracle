package br.com.fiap.fintech.view;

import br.com.fiap.fintech.dao.ReceitaDao;
import br.com.fiap.fintech.model.Receita;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class TesteReceita {

    public static void main(String[] args) {

        try {
            ReceitaDao dao = new ReceitaDao();

            dao.insert(new Receita(
                    "CONTA001",
                    "TP001", // Receita
                    3000.00,
                    LocalDate.of(2026, 4, 1),
                    "Salário",
                    LocalDate.now(),
                    "Ativa",
                    "Empresa",
                    "S"
            ));

            dao.insert(new Receita(
                    "CONTA001",
                    "TP001",
                    500.00,
                    LocalDate.of(2026, 4, 10),
                    "Freelance",
                    LocalDate.now(),
                    "Ativa",
                    "Projeto",
                    "N"
            ));


            List<Receita> receitas = dao.getAll();

            System.out.println("==== RECEITAS ====");

            for (Receita receita : receitas) {
                System.out.println(receita);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao acessar o banco:");
            System.err.println(e.getMessage());
        }
    }
}