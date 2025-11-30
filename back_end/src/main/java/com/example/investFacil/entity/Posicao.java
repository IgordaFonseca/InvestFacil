package com.example.investFacil.entity;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Posicao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "ativo_ticker")
    private Ativo ativo;
    private int quantidade;
    private double precoMedio;
    private double valorTotal;
    private LocalDate dataAtualizacao;

    @ManyToOne
    @JoinColumn(name = "carteira_id")
    private Carteira carteira;
    @OneToMany
    @JoinColumn(name = "posicao_id")
    private List<Transacao> transacoes;
    @OneToMany
    @JoinColumn(name = "posicao_id")
    private List<Dividendo> dividendos;


    private Double totalDividendos;
    private Double rentabilidade;


    public Posicao() {
    }

    public Posicao(Ativo ativo, int quantidade, double precoMedio, double valorTotal) {
        this.ativo = ativo;
        this.quantidade = quantidade;
        this.precoMedio = precoMedio;
        this.valorTotal = valorTotal;
        this.dataAtualizacao = LocalDate.now();
        transacoes = new ArrayList<>();
        dividendos = new ArrayList<>();
    }


    public void addTransacao(Transacao transacao){
        transacoes.add(transacao);
        calcularValorTotal(transacao);
        addQuantidade(transacao.getQuantidade());
        calcularPrecoMedio(transacao);
        atualizarDataAtualizacao();
    }

    public void removerTransacao(Transacao transacao){
        transacoes.remove(transacao);
        calcularValorTotal(transacao);
        removerQuantidade(transacao.getQuantidade());
        calcularPrecoMedio(transacao);
        atualizarDataAtualizacao();
    }

    public void removerTransacao(int idTrnsacao){
        for(Transacao t: transacoes){
            if(t.getId()==idTrnsacao){
                calcularValorTotal(t);
                removerQuantidade(t.getQuantidade());
                calcularPrecoMedio(t);
                transacoes.remove(t);
                atualizarDataAtualizacao();
            }
        }
    }

    public void listarTransacoes(){
        for(Transacao t:transacoes){
            t.toString();
        }
    }

    public void calcularValorTotal(Transacao t){
        if(t.getTipo()==TipoTransacao.COMPRA){
            this.valorTotal += t.getPrecoTotal();
        }
        else{
            this.valorTotal -= t.getPrecoTotal();

        }
    }

    public void calcularPrecoMedio(Transacao t){
        this.precoMedio = getValorTotal()/getQuantidade();

    }

    public void addQuantidade(int quantidadeCompra){
        this.quantidade += quantidadeCompra;
    }

    public void removerQuantidade(int quantidadeVenda){
        this.quantidade -= quantidadeVenda;
    }

    public void adicioarDividendo(Dividendo dividendo){
        dividendos.add(dividendo);
        atualizarDataAtualizacao();
    }

    public void removerDividndo(Dividendo dividendo){
        dividendos.remove(dividendo);
        atualizarDataAtualizacao();
    }

    public void removerDividendo(int idDividendo){
        for(Dividendo d: dividendos){
            if(d.getId()==idDividendo){
                dividendos.remove(d);
                atualizarDataAtualizacao();
            }
        }
    }

    public void atualizarDataAtualizacao(){
        this.dataAtualizacao = LocalDate.now();
    }

    public double calcularRentabilidade(){
        double rentabilidade = 0;
        if(ativo instanceof RendaFixa){
            for(Transacao t: transacoes){
                Period periodo = Period.between(LocalDate.now(), t.getData());
                rentabilidade += (t.getPrecoUnitario()*(periodo.getMonths()*(((RendaFixa) ativo).getTaxa())/12));
            }
        }
        else{
            rentabilidade += (precoMedio * quantidade) - ((RendaVariavel) ativo).getValorAtual();
            for(Dividendo d: dividendos){
                rentabilidade += d.getValorPago()*quantidade;
            }
        }

        return rentabilidade;
    }

    public Double getTotalDividendos() { return totalDividendos; }

    public void setTotalDividendos(Double totalDividendos) { this.totalDividendos = totalDividendos; }

    public Double getRentabilidade() { return rentabilidade; }

    public void setRentabilidade(Double rentabilidade) { this.rentabilidade = rentabilidade; }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoMedio() {
        return precoMedio;
    }

    public void setPrecoMedio(double precoMedio) {
        this.precoMedio = precoMedio;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public LocalDate getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDate dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public Ativo getAtivo() {
        return ativo;
    }

    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }

    public List<Transacao> getTransacoes() {
        return transacoes;
    }

    public void setTransacoes(List<Transacao> transacoes) {
        this.transacoes = transacoes;
    }

    public List<Dividendo> getDividendos() {
        return dividendos;
    }

    public void setDividendos(List<Dividendo> dividendos) {
        this.dividendos = dividendos;
    }

    public Carteira getCarteira() {
        return carteira;
    }

    public void setCarteira(Carteira carteira) {
        this.carteira = carteira;
    }
}



