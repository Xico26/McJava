package io.github.xico26.sistemarestaurantes;

import io.github.xico26.sistemarestaurantes.clientes.ClienteComConta;
import io.github.xico26.sistemarestaurantes.clientes.ClientesFacade;
import io.github.xico26.sistemarestaurantes.clientes.IGestClientes;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.IGestIngredientes;
import io.github.xico26.sistemarestaurantes.ingredientes.IngredientesFacade;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.produtos.IGestProdutos;
import io.github.xico26.sistemarestaurantes.produtos.Produto;
import io.github.xico26.sistemarestaurantes.produtos.ProdutosFacade;
import io.github.xico26.sistemarestaurantes.restaurante.IGestRestaurante;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaRestaurantesFacade implements ISistemaRestaurantes {
    private IGestClientes clientes;
    private IGestProdutos produtos;
    private Map<String,IGestRestaurante> restaurantes;
    private IGestIngredientes ingredientes;

    public SistemaRestaurantesFacade() {
        this.clientes = new ClientesFacade();
        this.produtos = new ProdutosFacade();
        this.restaurantes = new HashMap<>();
        this.ingredientes = new IngredientesFacade();
    }

    @Override
    public Pedido iniciarPedido(String clienteId, String restauranteId) {
        return null;
    }

    @Override
    public void consultarEstatisticasGlobais() {

    }

    @Override
    public List<Produto> getProdutosFiltrados(List<Alergenio> alergenios) {
        return List.of();
    }

    @Override
    public List<Restaurante> getRestaurantes() {
        return List.of();
    }

    @Override
    public List<ClienteComConta> getClientesComConta() {
        return List.of();
    }

    @Override
    public List<Produto> getProdutos() {
        return List.of();
    }

    @Override
    public void adicionaRestaurante(Restaurante restaurante) {

    }

    @Override
    public boolean existemRestaurantes() {
        return !this.restaurantes.isEmpty();
    }
}
