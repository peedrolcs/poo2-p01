package org.model;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private long id;
    private String nome;
    private float valorLocacao;
    private List<Modelo> modelo;

    public Categoria() {
        this.id = 0;
        this.nome = "";
        this.valorLocacao = 0;
    }

    public Categoria(long id, String nome, float valorLocacao, List<Modelo> modelo) {
        this.id = 0;
        this.nome = "";
        this.valorLocacao = 0;
        this.modelo = new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getValorLocacao() {
        return valorLocacao;
    }

    public void setValorLocacao(float valorLocacao) {
        this.valorLocacao = valorLocacao;
    }

    public List<Modelo> getModelo() {
        return modelo;
    }

    public void setModelo(List<Modelo> modelo) {
        this.modelo = modelo;
    }
}
