package io.github.xico26.sistemarestaurantes;

import io.github.xico26.data.RestauranteDAO;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.IGestIngredientes;
import io.github.xico26.sistemarestaurantes.ingredientes.IngredientesFacade;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.produtos.*;
import io.github.xico26.sistemarestaurantes.restaurante.IGestRestaurante;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;
import io.github.xico26.sistemarestaurantes.restaurante.RestauranteFacade;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaRestaurantesFacade implements ISistemaRestaurantes {
    private IGestProdutos produtos;
    private Map<String,IGestRestaurante> restaurantes;
    private IGestIngredientes ingredientes;

    public SistemaRestaurantesFacade() {
        this.produtos = new ProdutosFacade();
        this.restaurantes = new HashMap<>();
        this.ingredientes = new IngredientesFacade();
        criarMapRestaurantes();
    }

    private void criarMapRestaurantes() {
        Map<String,Restaurante> map = RestauranteDAO.getInstance();
        map.forEach((id, restaurante) -> {
            this.restaurantes.put(id, new RestauranteFacade(restaurante));
        });
    }

    @Override
    public Pedido iniciarPedido(String clienteId, String restauranteId) {
        return null;
    }

    @Override
    public void consultarEstatisticasGlobais() {

    }

    @Override
    public List<Produto> getProdutosFiltrados(String restauranteId, List<Alergenio> alergenios) {
        return List.of();
    }

    @Override
    public List<Restaurante> getRestaurantes() {
        return List.of();
    }

    @Override
    public List<Produto> getProdutosIndividuais(String restauranteId) {
        List<Produto> produtos = this.produtos.getProdutos();
        List<Produto> produtosDisponiveis = new ArrayList<>();

        for (Produto produto : produtos) {
            if (this.restaurantes.get(restauranteId).haStockIngredientesProduto(produto) && !(produto instanceof Menu)) {
                produtosDisponiveis.add(produto);
            }
        }

        return produtosDisponiveis;
    }

    @Override
    public List<Menu> getMenus(String restauranteId) {
        List<Menu> menus = this.produtos.getMenus();
        List<Menu> menusDisponiveis = new ArrayList<>();

        for (Menu m: menus) {
            if (this.restaurantes.get(restauranteId).haStockIngredientesProduto(m)) {
                menusDisponiveis.add(m);
            }
        }

        return menusDisponiveis;
    }

    @Override
    public void adicionaRestaurante(String localizacao) {
        Restaurante r = new Restaurante(localizacao);

        this.restaurantes.put(r.getId(), new RestauranteFacade(r));
    }

    @Override
    public boolean existemRestaurantes() {
        return !this.restaurantes.isEmpty();
    }

    @Override
    public boolean existemMenus(String restauranteId) {
        return this.restaurantes.get(restauranteId).existemMenus();
    }

    @Override
    public boolean existemProdutos(String restauranteId) {
        return false;
    }

    @Override
    public void finalizarPedido (Pedido pedido, String restauranteId) {
        this.restaurantes.get(restauranteId).adicionarPedido(pedido);
    }
}
