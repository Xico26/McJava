package io.github.xico26.sistemarestaurantes.pedidos;

import java.time.LocalDateTime;
import java.util.UUID;

public class Pagamento {
    private String id;
    private double valor;
    private LocalDateTime data;
    private MetodoPagamento metodoPagamento;
    private boolean efetuado;

    public Pagamento (double valor, MetodoPagamento metodoPagamento) {
        this.id = UUID.randomUUID().toString();
        this.valor = valor;
        this.data = LocalDateTime.now();
        this.metodoPagamento = metodoPagamento;
        this.efetuado = false;
    }

    public Pagamento (Pagamento p) {
        this.id = p.getId();
        this.valor = p.getValor();
        this.data = p.getData();
        this.metodoPagamento = p.getMetodoPagamento();
        this.efetuado = p.isEfetuado();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public MetodoPagamento getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(MetodoPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public boolean isEfetuado() {
        return efetuado;
    }

    public void setEfetuado(boolean efetuado) {
        this.efetuado = efetuado;
    }

    public void efetuarPagamento () {
        this.efetuado = true;
    }

    public void aumentaTotal (double valor) {
        this.valor += valor;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Pagamento p = (Pagamento) obj;
        return this.id.equals(p.id);
    }

    @Override
    protected Object clone() {
        return new Pagamento(this);
    }

    @Override
    public String toString() {
        return "Pagamento -- Valor: " + this.valor + "€ -- Data: " + this.data;
    }
}
