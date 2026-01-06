package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.restaurante.armazem.Alergenio;

import java.util.List;

public class ProdutosFacade implements IGestProdutos {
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
}
