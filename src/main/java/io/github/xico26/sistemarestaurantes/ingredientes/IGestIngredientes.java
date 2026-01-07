package io.github.xico26.sistemarestaurantes.ingredientes;

import java.util.List;

public interface IGestIngredientes {
    void adicionarIngrediente (Ingrediente ingrediente);

    Ingrediente getIngrediente (String id);

    List<Ingrediente> getIngredientes();
}
