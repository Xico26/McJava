package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Armazem {
    private String id;
    private Map<String,Integer> inventario;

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

    public Map<String, Integer> getInventario() {
        return new HashMap<>(inventario);
    }

    public void setInventario(Map<String, Integer> inventario) {
        this.inventario = new HashMap<>(inventario);
    }

    public void adicionarStockIngrediente(String ingredienteId, int quantidade) {
        this.inventario.merge(ingredienteId, quantidade, Integer::sum);
    }

    public boolean temStockIngrediente (String ingredienteId, int quantidade) {
        return this.inventario.getOrDefault(ingredienteId, 0) >= quantidade;
    }
}
