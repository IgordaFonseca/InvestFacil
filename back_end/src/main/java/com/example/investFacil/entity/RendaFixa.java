package com.example.investFacil.entity;
import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class RendaFixa extends Ativo {


    private Double taxa;

    private LocalDate vencimento;

    private String indexador;


    public RendaFixa() {
    }

    public Double getTaxa() { return taxa; }
    public void setTaxa(Double taxa) { this.taxa = taxa; }

    public LocalDate getVencimento() { return vencimento; }
    public void setVencimento(LocalDate vencimento) { this.vencimento = vencimento; }

    public String getIndexador() { return indexador; }
    public void setIndexador(String indexador) { this.indexador = indexador; }
}
