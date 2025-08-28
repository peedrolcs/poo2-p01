package org.model;

import java.util.ArrayList;
import java.util.List;

public class Vistoria {
    private long id;
    private List<Pagamento> pagamentos;
    private List<Veiculo> veiculos;
    private float valorManutencao;


    public Vistoria() {
        this.id = 0;
        this.pagamentos = new ArrayList<>();
        this.veiculos = new ArrayList<>();
        this.valorManutencao = 0;
    }

    public Vistoria(long id, List<Pagamento> pagamentos, List<Veiculo> veiculos, float valorManutencao) {
        this.id = 0;
        this.pagamentos = new ArrayList<>();
        this.veiculos = new ArrayList<>();
        this.valorManutencao = 0;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public List<Pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<Pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    public void setVeiculos(List<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }

    public float getValorManutencao() {
        return valorManutencao;
    }

    public void setValorManutencao(float valorManutencao) {
        this.valorManutencao = valorManutencao;
    }
}
