package br.com.fiap.fintech.model;

import java.time.LocalDate;

public class Receita extends Movimentacao {

    private String origemReceita;
    private String recorrente;

    public Receita() {}

    public Receita(String idConta, String idTipo, double valorMov,
                   LocalDate dtMov, String descricaoMov,
                   LocalDate dtAtualizacaoMov, String statusMov,
                   String origemReceita, String recorrente) {

        super(idConta, idTipo, valorMov, dtMov, descricaoMov, dtAtualizacaoMov, statusMov);
        this.origemReceita = origemReceita;
        this.recorrente = recorrente;
    }

    public Receita(String idMovimentacao, String idConta, String idTipo, double valorMov,
                   LocalDate dtMov, String descricaoMov,
                   LocalDate dtAtualizacaoMov, String statusMov,
                   String origemReceita, String recorrente) {

        super(idMovimentacao, idConta, idTipo, valorMov, dtMov, descricaoMov, dtAtualizacaoMov, statusMov);
        this.origemReceita = origemReceita;
        this.recorrente = recorrente;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Origem: " + origemReceita +
                " | Recorrente: " + recorrente;
    }

    public String getOrigemReceita() {
        return origemReceita;
    }

    public void setOrigemReceita(String origemReceita) {
        this.origemReceita = origemReceita;
    }

    public String getRecorrente() {
        return recorrente;
    }

    public void setRecorrente(String recorrente) {
        this.recorrente = recorrente;
    }
}