package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;

import java.util.List;

public interface IGestProdutos {
    boolean validarAlergenios (Produto p, List<Alergenio> alergenios);

    Produto getProduto (String id);

    List<Alergenio> getAlergenios (Produto p);

    List<Produto> getProdutos ();

    public List<Menu> getMenus();

    public List<Bebida> getBebidas();

    void adicionarProduto (Produto produto);
}
