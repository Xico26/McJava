package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;

import java.util.UUID;

public class StockIngrediente {
    private String id;
    private Ingrediente ingrediente;
    private int quantidade;

    public StockIngrediente(Ingrediente ingrediente, int quantidade) {
        this.id = UUID.randomUUID().toString();
        this.ingrediente = ingrediente;
        this.quantidade = quantidade;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * 17;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        StockIngrediente si = (StockIngrediente) obj;
        return this.id.equals(si.getId()) && this.ingrediente.equals(si.getIngrediente()) && this.quantidade == si.getQuantidade();
    }
}
