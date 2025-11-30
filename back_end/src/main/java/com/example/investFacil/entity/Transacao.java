package com.example.investFacil.entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Transacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Enumerated(EnumType.STRING)
    private TipoTransacao tipo;
    private LocalDate data;
    private int quantidade;
    private double precoUnitario;
    private double taxa;
    private double precoTotal;

    @ManyToOne
    @JoinColumn(name = "ativo_ticker")
    private Ativo ativo;

    @ManyToOne
    @JoinColumn(name = "carteira_id")
    private Carteira carteira;

    public Transacao() {
    }

    public Transacao(TipoTransacao tipo, int quantidade, double precoUnitario, double taxa, Ativo ativo, Carteira carteira) {
        this.tipo = tipo;
        this.data = LocalDate.now();
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.taxa = taxa;
        this.ativo = ativo;
        this.carteira = carteira;
        calcularPrecoTotal();
    }

    public void alterarQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

    public void alterarPrecoUnitario(double precoUnitario){
        this.precoUnitario = precoUnitario;
    }

    public void calcularPrecoTotal(){
        precoTotal = quantidade * precoUnitario;
    }

    @Override
    public String toString() {
        return "Transacao{" +
                "id=" + id +
                ", tipo='" + tipo + '\'' +
                ", data=" + data +
                ", quantidade=" + quantidade +
                ", precoUnitario=" + precoUnitario +
                ", taxa=" + taxa +
                ", precoTotal=" + precoTotal +
                ", ativo=" + ativo +
                '}';
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoTransacao tipo) {
        this.tipo = tipo;
    }

    public double getPrecoTotal() {
        return precoTotal;
    }

    public void setPrecoTotal(double precoTotal) {
        this.precoTotal = precoTotal;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }

    public Ativo getAtivo() {
        return ativo;
    }

    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }

    public Carteira getCarteira() {
        return carteira;
    }

    public void setCarteira(Carteira carteira) {
        this.carteira = carteira;
    }
}
