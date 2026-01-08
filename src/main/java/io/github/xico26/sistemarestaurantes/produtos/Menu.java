package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Menu extends Produto {
    private List<Produto> produtos;

    public Menu (String nome, double preco, int peso, List<Alergenio> alergenios, List<Produto> produtos) {
        super(nome, preco, peso, alergenios);
        this.produtos = new ArrayList<>(produtos);
        this.setEstagiosPreparacao(new ArrayList<>(getTodosEstagios()));
        this.setAlergenios(new ArrayList<>(getTodosAlergenios()));
        this.setIngredientes(new ArrayList<>(getTodosIngredientes()));
    }

    public Menu () {
        super();
        this.produtos = new ArrayList<>();
    }

    public List<EstagioPreparacao> getTodosEstagios () {
        List<EstagioPreparacao> estagios = new ArrayList<>();
        for (Produto p: this.produtos) {
            estagios.addAll(p.getEstagiosPreparacao());
        }

        return estagios;
    }

    public List<Alergenio> getTodosAlergenios () {
        List<Alergenio> alergenios = new ArrayList<>();
        for (Produto p: this.produtos) {
            alergenios.addAll(p.getAlergenios());
        }

        return alergenios;
    }

    public List<IngredienteProduto> getTodosIngredientes () {
        List<IngredienteProduto> ingredientes = new ArrayList<>();
        for (Produto p: this.produtos) {
            ingredientes.addAll(p.getIngredientes());
        }

        return ingredientes;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = new ArrayList<>(produtos);
    }
}
