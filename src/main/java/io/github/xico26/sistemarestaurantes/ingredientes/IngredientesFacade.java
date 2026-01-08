package io.github.xico26.sistemarestaurantes.ingredientes;

import io.github.xico26.data.AlergenioDAO;
import io.github.xico26.data.IngredienteDAO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class IngredientesFacade implements IGestIngredientes {
    private Map<String,Ingrediente> ingredientes;
    private Map<String,Alergenio> alergenios;

    public IngredientesFacade() {
        this.ingredientes = IngredienteDAO.getInstance();
        this.alergenios = AlergenioDAO.getInstance();
    }

    @Override
    public void adicionarIngrediente(Ingrediente ingrediente) {
        this.ingredientes.put(ingrediente.getId(),ingrediente);
    }

    @Override
    public void adicionarAlergenio(Alergenio a) {
        this.alergenios.put(a.getId(), a);
    }

    @Override
    public Ingrediente getIngrediente(String id) {
        return this.ingredientes.get(id);
    }

    @Override
    public List<Ingrediente> getIngredientes() {
        return new ArrayList<>(this.ingredientes.values());
    }

    @Override
    public List<Alergenio> getAlergenios() {
        return new ArrayList<>(this.alergenios.values());
    }

}
