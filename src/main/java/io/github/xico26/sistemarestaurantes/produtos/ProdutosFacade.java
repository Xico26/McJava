package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.data.ProdutoDAO;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;

import java.sql.Ref;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProdutosFacade implements IGestProdutos {
    private Map<String,Produto> produtos;

    public ProdutosFacade() {
        this.produtos = ProdutoDAO.getInstance();
    }

    @Override
    public boolean validarAlergenios(Produto p, List<Alergenio> alergenios) {
        return false;
    }

    @Override
    public Produto getProduto(String id) {
        return null;
    }

    @Override
    public List<Alergenio> getAlergenios(Produto p) {
        return List.of();
    }

    public List<Produto> getProdutos () {
        return new ArrayList<>(this.produtos.values());
    }

    public List<Menu> getMenus() {
        return new ArrayList<>(this.produtos.values()).stream().filter(produto -> produto instanceof Menu).map(produto -> (Menu) produto).collect(Collectors.toList());
    }

    public List<Bebida> getBebidas() {
        return new ArrayList<>(this.produtos.values()).stream().filter(produto -> produto instanceof Bebida).map(produto -> (Bebida) produto).collect(Collectors.toList());
    }

    @Override
    public void adicionarProduto(Produto produto) {
        this.produtos.put(produto.getId(), produto);
    }
}
