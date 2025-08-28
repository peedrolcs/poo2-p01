package org.model;

import java.util.Date;

public class Veiculo {
    private long id;
    private int kmRodado;
    private Date anoFabricacao;
    private String placa;
    private String chassi;
    private String cor;
    private String renavan;
    private Modelo modelo;
    private String status;

    public Veiculo() {
        this.id = 0;
        this.kmRodado = 0;
        this.anoFabricacao = new Date();
        this.placa = placa;
        this.chassi = chassi;
        this.cor = cor;
        this.renavan = renavan;
        this.modelo = modelo;
    }

    public Veiculo(long id, int kmRodado, Date anoFabricacao, String placa, String chassi, String cor, String renavan, Modelo modelo, String status) {
        this.id = 0;
        this.kmRodado = 0;
        this.anoFabricacao = new Date();
        this.placa = "";
        this.chassi = "";
        this.cor = "";
        this.renavan = "";
        this.modelo = modelo;
        this.status = "";
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getKmRodado() {
        return kmRodado;
    }

    public void setKmRodado(int kmRodado) {
        this.kmRodado = kmRodado;
    }

    public Date getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(Date anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getRenavan() {
        return renavan;
    }

    public void setRenavan(String renavan) {
        this.renavan = renavan;
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }
}
