package io.github.xico26.sistemarestaurantes.ingredientes;

import java.util.List;

public interface IGestIngredientes {
    void adicionarIngrediente (Ingrediente ingrediente);

    void adicionarAlergenio (Alergenio a);

    Ingrediente getIngrediente (String id);

    List<Ingrediente> getIngredientes();

    List<Alergenio> getAlergenios();
}
