package io.github.xico26.sistemarestaurantes.ingredientes;

import io.github.xico26.data.IngredienteDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class IngredientesFacade implements IGestIngredientes {
    private Map<String,Ingrediente> ingredientes;

    public IngredientesFacade() {
        this.ingredientes = IngredienteDAO.getInstance();
    }

    @Override
    public void adicionarIngrediente(Ingrediente ingrediente) {
        this.ingredientes.put(ingrediente.getId(),ingrediente);
    }

    @Override
    public Ingrediente getIngrediente(String id) {
        return this.ingredientes.get(id);
    }

    @Override
    public List<Ingrediente> getIngredientes() {
        return new ArrayList<>(this.ingredientes.values());
    }
}
