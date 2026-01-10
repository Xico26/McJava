package io.github.xico26.sistemarestaurantes.produtos;

import java.util.List;

public interface IGestProdutos {
    Produto getProduto (String id);

    List<Produto> getProdutos ();

    List<Menu> getMenus();

    List<Bebida> getBebidas();

    void adicionarProduto (Produto produto);
}
