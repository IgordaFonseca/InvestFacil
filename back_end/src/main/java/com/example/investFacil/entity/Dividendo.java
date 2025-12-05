package com.example.investFacil.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Dividendo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataCom;
    private LocalDate dataPagamento;
    private Double valorPago;

    @ManyToOne
    @JoinColumn(name = "carteira_id")
    private Carteira carteira;

    @ManyToOne
    @JoinColumn(name = "ativo_ticker")
    private Ativo ativo;

    @Transient
    private Double valorTotalRecebido;

    public Dividendo() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataCom() {
        return dataCom;
    }

    public void setDataCom(LocalDate dataCom) {
        this.dataCom = dataCom;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public Double getValorPago() {
        return valorPago;
    }

    public void setValorPago(Double valorPago) {
        this.valorPago = valorPago;
    }

    public Carteira getCarteira() {
        return carteira;
    }

    public void setCarteira(Carteira carteira) {
        this.carteira = carteira;
    }

    public Ativo getAtivo() {
        return ativo;
    }

    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }

    public Double getValorTotalRecebido() {
        return valorTotalRecebido;
    }

    public void setValorTotalRecebido(Double valorTotalRecebido) {
        this.valorTotalRecebido = valorTotalRecebido;
    }
}
