package br.com.fiap.fintech.model;

import java.time.LocalDate;

public class Despesa extends Movimentacao {

    private String categoriaDespesa;
    private LocalDate dtDespesa;
    private String pago;

    public Despesa() {}

    public Despesa(String idConta, String idTipo, double valorMov,
                   LocalDate dtMov, String descricaoMov,
                   LocalDate dtAtualizacaoMov, String statusMov,
                   String categoriaDespesa, LocalDate dtDespesa, String pago) {

        super(idConta, idTipo, valorMov, dtMov, descricaoMov, dtAtualizacaoMov, statusMov);
        this.categoriaDespesa = categoriaDespesa;
        this.dtDespesa = dtDespesa;
        this.pago = pago;
    }

    public Despesa(String idMovimentacao, String idConta, String idTipo, double valorMov,
                   LocalDate dtMov, String descricaoMov,
                   LocalDate dtAtualizacaoMov, String statusMov,
                   String categoriaDespesa, LocalDate dtDespesa, String pago) {

        super(idMovimentacao, idConta, idTipo, valorMov, dtMov, descricaoMov, dtAtualizacaoMov, statusMov);
        this.categoriaDespesa = categoriaDespesa;
        this.dtDespesa = dtDespesa;
        this.pago = pago;
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Categoria: " + categoriaDespesa +
                " | Data despesa: " + dtDespesa +
                " | Pago: " + pago;
    }

    public String getCategoriaDespesa() {
        return categoriaDespesa;
    }

    public void setCategoriaDespesa(String categoriaDespesa) {
        this.categoriaDespesa = categoriaDespesa;
    }

    public LocalDate getDtDespesa() {
        return dtDespesa;
    }

    public void setDtDespesa(LocalDate dtDespesa) {
        this.dtDespesa = dtDespesa;
    }

    public String getPago() {
        return pago;
    }

    public void setPago(String pago) {
        this.pago = pago;
    }
}