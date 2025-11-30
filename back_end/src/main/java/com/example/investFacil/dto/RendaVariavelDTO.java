package com.example.investFacil.dto;

public class RendaVariavelDTO {

    private String ticker;
    private String nome;
    private String setor;
    private String bolsa;
    private Long classeId;

    private Double valorAtual;


    public RendaVariavelDTO() {
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getBolsa() {
        return bolsa;
    }

    public Double getValorAtual() {
        return valorAtual;
    }

    public void setValorAtual(Double valorAtual) {
        this.valorAtual = valorAtual;
    }

    public void setBolsa(String bolsa) {
        this.bolsa = bolsa;
    }

    public Long getClasseId() {
        return classeId;
    }

    public void setClasseId(Long classeId) {
        this.classeId = classeId;
    }
}
