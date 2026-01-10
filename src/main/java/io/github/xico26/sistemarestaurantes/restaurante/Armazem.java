package io.github.xico26.sistemarestaurantes.restaurante;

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

    public void removerStockIngrediente(String ingredienteId, int qty) {
        int newStock = this.inventario.get(ingredienteId) - qty;
        this.inventario.put(ingredienteId, newStock);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Armazem a = (Armazem) obj;
        return this.id.equals(a.getId());
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * 23;
    }
}
