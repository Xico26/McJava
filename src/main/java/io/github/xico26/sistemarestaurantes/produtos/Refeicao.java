package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.restaurante.EstagioPreparacao;
import io.github.xico26.sistemarestaurantes.restaurante.armazem.Alergenio;

import java.util.List;

public class Refeicao extends Produto {
    private List<EstagioPreparacao> estagios;
    private List<IngredienteRefeicao> ingredientes;

    public Refeicao(String nome, double preco, int peso, List<Alergenio> alergenios) {
        super(nome, preco, peso, alergenios);
    }

    public Refeicao(Produto p) {
        super(p);
    }

    public List<EstagioPreparacao> getEstagios() {
        return estagios;
    }

    public void setEstagios(List<EstagioPreparacao> estagios) {
        this.estagios = estagios;
    }

    public List<IngredienteRefeicao> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<IngredienteRefeicao> ingredientes) {
        this.ingredientes = ingredientes;
    }
}
