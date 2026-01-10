package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Menu extends Produto {
    private List<Produto> produtos;

    public Menu (String nome, double preco, int peso, List<Alergenio> alergenios, List<Produto> produtos) {
        super(nome, preco, peso, alergenios);
        this.produtos = new ArrayList<>(produtos);
    }

    public Menu () {
        super();
        this.produtos = new ArrayList<>();
    }

    @Override
    public int getPeso() {
        return this.produtos.stream()
                .mapToInt(Produto::getPeso)
                .sum();
    }

    @Override
    public List<Alergenio> getAlergenios() {
        Set<Alergenio> alergenios = new HashSet<>();
        for (Produto p: this.produtos) {
            alergenios.addAll(p.getAlergenios());
        }

        return new ArrayList<>(alergenios);
    }

    @Override
    public List<EstagioPreparacao> getEstagiosPreparacao() {
        List<EstagioPreparacao> estagios = new ArrayList<>();
        for (Produto p: this.produtos) {
            estagios.addAll(p.getEstagiosPreparacao());
        }

        return estagios;
    }

    @Override
    public List<IngredienteProduto> getIngredientes() {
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
