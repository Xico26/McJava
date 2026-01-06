package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.restaurante.armazem.Alergenio;

import java.util.ArrayList;
import java.util.List;

public class Menu extends Produto {
    private List<Produto> produtos;

    public Menu (String nome, double preco, int peso, List<Alergenio> alergenios, List<Produto> produtos) {
        super(nome, preco, peso, alergenios);
        this.produtos = new ArrayList<>(produtos);
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = new ArrayList<>(produtos);
    }
}
