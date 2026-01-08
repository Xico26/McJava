package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.funcionarios.FuncionariosFacade;
import io.github.xico26.sistemarestaurantes.funcionarios.IGestFuncionarios;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.pedidos.IGestPedidos;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.PedidosFacade;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;
import io.github.xico26.sistemarestaurantes.produtos.EstagioPreparacao;
import io.github.xico26.sistemarestaurantes.produtos.IngredienteProduto;
import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.util.List;
import java.util.Map;

public class RestauranteFacade implements IGestRestaurante {
    private final Restaurante restaurante;
    private IGestFuncionarios funcionarios;
    private IGestPedidos pedidos;

    public RestauranteFacade(Restaurante r) {
        this.restaurante = r;
        this.funcionarios = new FuncionariosFacade();
        this.pedidos = new PedidosFacade();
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
    public void atribuirPedido(Pedido p, PostoTrabalho pt) {

    }

    @Override
    public boolean existemMenus() {
        return false;
    }

    @Override
    public boolean existemProdutos() {
        return false;
    }

    @Override
    public boolean haStockIngredientesProduto(Produto p) {
        for (IngredienteProduto ip: p.getIngredientes()) {
            Ingrediente i = ip.getIngrediente();
            if (!this.restaurante.temStockIngrediente(i.getNome(), ip.getQuantidade())) {
                return false;
            }
        }

        return true;
    }

    @Override
    public void adicionarPedido(Pedido pedido) {
        this.pedidos.adicionarPedido(pedido);

        for (Produto prod: pedido.getProdutos()) {
            for (EstagioPreparacao e: prod.getEstagiosPreparacao()) {
                Tarefa t = new Tarefa(pedido.getId(), e.getNome(), e.getPostoTrabalho(), pedido.getNotasPedido());
                this.restaurante.addTarefa(pedido.getId(), t);
            }
        }
    }

    @Override
    public String getPostoTrabalhoFuncionario(String funcionarioId) {
        return this.restaurante.getPostoTrabalhoFuncionario(funcionarioId);
    }
}
