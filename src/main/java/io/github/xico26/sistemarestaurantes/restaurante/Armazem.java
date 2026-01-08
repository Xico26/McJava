package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Armazem {
    private String id;
    private Map<String,StockIngrediente> inventario;

    public Armazem() {
        this.id = UUID.randomUUID().toString();
        this.inventario = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Map<String, StockIngrediente> getInventario() {
        return new HashMap<>(inventario);
    }

    public void setInventario(Map<String, StockIngrediente> inventario) {
        this.inventario = new HashMap<>(inventario);
    }

    public void adicionarIngrediente (Ingrediente ingrediente, int quantidade) {
        this.inventario.put(ingrediente.getNome(), new StockIngrediente(ingrediente, quantidade));
    }

    public boolean temStockIngrediente (String nomeIngrediente, int quantidade) {
        return this.inventario.get(nomeIngrediente).getQuantidade() >= quantidade;
    }
}
