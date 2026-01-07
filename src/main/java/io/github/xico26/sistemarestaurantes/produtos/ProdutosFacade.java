package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.data.ProdutoDAO;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;

import java.util.List;
import java.util.Map;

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
}
