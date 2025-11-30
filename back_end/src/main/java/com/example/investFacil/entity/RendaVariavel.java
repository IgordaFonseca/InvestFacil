package com.example.investFacil.entity;

import jakarta.persistence.Entity;

@Entity
public class RendaVariavel extends Ativo {

    private String setor;

    private String bolsa;

    private Double valorAtual;


    public RendaVariavel() {
    }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }

    public String getBolsa() { return bolsa; }
    public void setBolsa(String bolsa) { this.bolsa = bolsa; }

    public Double getValorAtual() { return valorAtual; }
    public void setValorAtual(Double valorAtual) { this.valorAtual = valorAtual; }
}
