package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.data.RestauranteDAO;
import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;

import java.util.List;
import java.util.Map;

public class RestauranteFacade implements IGestRestaurante {
    private Map<String, Restaurante> restaurantes;

    public RestauranteFacade() {
        this.restaurantes = RestauranteDAO.getInstance();
    }

    @Override
    public Map<String, Funcionario> getFuncionarios() {
        return Map.of();
    }

    @Override
    public boolean verificarStockIngrediente(String ingredienteId) {
        return false;
    }

    @Override
    public List<PostoTrabalho> getPostosTrabalho() {
        return List.of();
    }

    @Override
    public EstatisticasRestaurante getEstatisticasRestaurante(String funcionarioId) {
        return null;
    }

    @Override
    public List<Pedido> getPedidosAtuais() {
        return List.of();
    }

    @Override
    public void adicionarPedido(Pedido p) {

    }

    @Override
    public void atribuirPedido(Pedido p, PostoTrabalho pt) {

    }
}
