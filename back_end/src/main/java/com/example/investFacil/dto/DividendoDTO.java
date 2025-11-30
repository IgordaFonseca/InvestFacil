package com.example.investFacil.dto;

public class DividendoDTO {
    private String dataCom;
    private String dataPagamento;
    private Double valorPago;

    private String ticker; // opcional, se quiser relacionar ao ativo

    private Long carteiraId;        // FK para Carteira


    public DividendoDTO() {}

    public String getDataCom() {
        return dataCom;
    }

    public void setDataCom(String dataCom) {
        this.dataCom = dataCom;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(String dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public Double getValorPago() {
        return valorPago;
    }

    public void setValorPago(Double valorPago) {
        this.valorPago = valorPago;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public Long getCarteiraId() {
        return carteiraId;
    }

    public void setCarteiraId(Long carteiraId) {
        this.carteiraId = carteiraId;
    }
}
