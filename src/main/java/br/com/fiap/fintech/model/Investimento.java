package br.com.fiap.fintech.model;

import java.time.LocalDate;

public class Investimento extends Movimentacao {

    private String tipoAtivo;
    private String instituicao;
    private double valorRendimento;

    public Investimento() {}

    public Investimento(String idConta, String idTipo, double valorMov,
                        LocalDate dtMov, String descricaoMov,
                        LocalDate dtAtualizacaoMov, String statusMov,
                        String tipoAtivo, String instituicao, double valorRendimento) {

        super(idConta, idTipo, valorMov, dtMov, descricaoMov, dtAtualizacaoMov, statusMov);
        this.tipoAtivo = tipoAtivo;
        this.instituicao = instituicao;
        this.valorRendimento = valorRendimento;
    }

    public Investimento(String idMovimentacao, String idConta, String idTipo, double valorMov,
                        LocalDate dtMov, String descricaoMov,
                        LocalDate dtAtualizacaoMov, String statusMov,
                        String tipoAtivo, String instituicao, double valorRendimento) {

        super(idMovimentacao, idConta, idTipo, valorMov, dtMov, descricaoMov, dtAtualizacaoMov, statusMov);
        this.tipoAtivo = tipoAtivo;
        this.instituicao = instituicao;
        this.valorRendimento = valorRendimento;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Tipo ativo: " + tipoAtivo +
                " | Instituição: " + instituicao +
                " | Rendimento: R$ " + valorRendimento;
    }

    public String getTipoAtivo() {
        return tipoAtivo;
    }

    public void setTipoAtivo(String tipoAtivo) {
        this.tipoAtivo = tipoAtivo;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public double getValorRendimento() {
        return valorRendimento;
    }

    public void setValorRendimento(double valorRendimento) {
        this.valorRendimento = valorRendimento;
    }
}