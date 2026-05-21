package br.com.fiap.fintech.model;

import java.time.LocalDate;

public class Movimentacao {

    private String idMovimentacao;
    private String idConta;
    private String idTipo;
    private double valorMov;
    private LocalDate dtMov;
    private String descricaoMov;
    private LocalDate dtAtualizacaoMov;
    private String statusMov;

    public Movimentacao() {}

    public Movimentacao(String idMovimentacao, String idConta, String idTipo,
                        double valorMov, LocalDate dtMov, String descricaoMov,
                        LocalDate dtAtualizacaoMov, String statusMov) {
            this.idMovimentacao = idMovimentacao;
            this.idConta = idConta;
            this.idTipo = idTipo;
            this.valorMov = valorMov;
            this.dtMov = dtMov;
            this.descricaoMov = descricaoMov;
            this.dtAtualizacaoMov = dtAtualizacaoMov;
            this.statusMov = statusMov;
    }

    public Movimentacao(String idConta, String idTipo, double valorMov,
                        LocalDate dtMov, String descricaoMov,
                        LocalDate dtAtualizacaoMov, String statusMov) {
        this.idConta = idConta;
        this.idTipo = idTipo;
        this.valorMov = valorMov;
        this.dtMov = dtMov;
        this.descricaoMov = descricaoMov;
        this.dtAtualizacaoMov = dtAtualizacaoMov;
        this.statusMov = statusMov;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %s | Tipo: %s | Valor: R$ %.2f | Descrição: %s",
                idMovimentacao, idTipo, valorMov, descricaoMov
        );
    }

    public String getIdMovimentacao() {
        return idMovimentacao;
    }

    public void setIdMovimentacao(String idMovimentacao) {
        this.idMovimentacao = idMovimentacao;
    }

    public String getIdConta() {
        return idConta;
    }

    public void setIdConta(String idConta) {
        this.idConta = idConta;
    }

    public String getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(String idTipo) {
        this.idTipo = idTipo;
    }

    public double getValorMov() {
        return valorMov;
    }

    public void setValorMov(double valorMov) {
        this.valorMov = valorMov;
    }

    public LocalDate getDtMov() {
        return dtMov;
    }

    public void setDtMov(LocalDate dtMov) {
        this.dtMov = dtMov;
    }

    public String getDescricaoMov() {
        return descricaoMov;
    }

    public void setDescricaoMov(String descricaoMov) {
        this.descricaoMov = descricaoMov;
    }

    public LocalDate getDtAtualizacaoMov() {
        return dtAtualizacaoMov;
    }

    public void setDtAtualizacaoMov(LocalDate dtAtualizacaoMov) {
        this.dtAtualizacaoMov = dtAtualizacaoMov;
    }

    public String getStatusMov() {
        return statusMov;
    }

    public void setStatusMov(String statusMov) {
        this.statusMov = statusMov;
    }
}