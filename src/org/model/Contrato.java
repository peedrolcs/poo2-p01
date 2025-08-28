package org.model;

import java.util.ArrayList;
import java.util.List;

public class Contrato {
    private long id;
    private Cliente cliente;
    private List<Locacao> locacao;
    private Pagamento pagamento;
    private String clausulas;

    public Contrato() {
        this.id = 0;
        this.cliente = new Cliente();
        this.locacao = new ArrayList<>();
        this.pagamento = new Pagamento();
        this.clausulas = "";
    }

    public Contrato(long id, Cliente cliente, List<Locacao> locacao, Pagamento pagamento, String clausulas) {
        this.id = 0;
        this.cliente = new Cliente();
        this.locacao = new ArrayList<>();
        this.pagamento = new Pagamento();
        this.clausulas = "";
    }
}
