package com.example.investFacil.entity;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Carteira {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;

    @ManyToOne
    @JoinColumn(name = "usuario_cpf")
    private Usuario usuario;
    private LocalDate dataCriacao;

    @OneToMany(mappedBy = "carteira")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<Posicao> posicoes;

    public Carteira() {
    }

    public Carteira(String nome, Usuario usuario,  LocalDate dataCriacao) {
        this.nome = nome;
        this.usuario = usuario;
        this.dataCriacao = dataCriacao;
        this.posicoes = new ArrayList<>();
    }

    public void alterarNome(String nome){
        this.setNome(nome);
    }

    public void adicionarPosicao(Posicao posicao){
        posicoes.add(posicao);
    }

    public void removerPosicao(Posicao posicao){
        posicoes.remove(posicao);
    }

    public void removerPosicao(int idPosicao){
        for(Posicao p: posicoes){
            if(p.getId()== idPosicao){
                posicoes.remove(p);
            }
        }
    }


    @Override
    public String toString() {
        return "Carteira{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", usuario=" + usuario +
                ", dataCriacao=" + dataCriacao +
                ", posicoes=" + posicoes +
                '}';
    }



    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public List<Posicao> getPosicoes() {
        return posicoes;
    }

    public void setPosicoes(List<Posicao> posicoes) {
        this.posicoes = posicoes;
    }


}

