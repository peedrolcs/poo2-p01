package org.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Locacao {
    private long id;
    private List<Veiculo> veiculos;
    private float valorLocacao;
    private  List<Modelo> modelos;
    private Date dataLocacao;
    private  Date dataLimite;
    private  int qtdVeiculos;

    public Locacao() {
        this.id = 0;
        this.veiculos = veiculos;
        this.valorLocacao = valorLocacao;
        this.modelos = modelos;
        this.dataLocacao = new Date();
        this.dataLimite = new Date();
        this.qtdVeiculos = 0;
    }

    public Locacao(long id, List<Veiculo> veiculos, float valorLocacao, List<Modelo> modelos, Date dataLocacao, Date dataLimite, int qtdVeiculos) {
        this.id = 0;
        this.veiculos = new ArrayList<>();
        this.valorLocacao = 0;
        this.modelos = new ArrayList<>();
        this.dataLocacao = new Date();
        this.dataLimite = new Date();
        this.qtdVeiculos = 0;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    public void setVeiculos(List<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }

    public float getValorLocacao() {
        return valorLocacao;
    }

    public void setValorLocacao(float valorLocacao) {
        this.valorLocacao = valorLocacao;
    }

    public List<Modelo> getModelos() {
        return modelos;
    }

    public void setModelos(List<Modelo> modelos) {
        this.modelos = modelos;
    }

    public Date getDataLocacao() {
        return dataLocacao;
    }

    public void setDataLocacao(Date dataLocacao) {
        this.dataLocacao = dataLocacao;
    }

    public Date getDataLimite() {
        return dataLimite;
    }

    public void setDataLimite(Date dataLimite) {
        this.dataLimite = dataLimite;
    }

    public int getQtdVeiculos() {
        return qtdVeiculos;
    }

    public void setQtdVeiculos(int qtdVeiculos) {
        this.qtdVeiculos = qtdVeiculos;
    }
}
