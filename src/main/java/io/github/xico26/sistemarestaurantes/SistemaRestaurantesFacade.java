package io.github.xico26.sistemarestaurantes;

import io.github.xico26.data.RestauranteDAO;
import io.github.xico26.sistemarestaurantes.funcionarios.CargoFuncionario;
import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.funcionarios.FuncionariosFacade;
import io.github.xico26.sistemarestaurantes.funcionarios.IGestFuncionarios;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.IGestIngredientes;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.ingredientes.IngredientesFacade;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;
import io.github.xico26.sistemarestaurantes.produtos.*;
import io.github.xico26.sistemarestaurantes.restaurante.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SistemaRestaurantesFacade implements ISistemaRestaurantes {
    private IGestProdutos produtos;
    private Map<String,IGestRestaurante> restaurantes;
    private IGestIngredientes ingredientes;
    private IGestFuncionarios funcionarios;

    public SistemaRestaurantesFacade() {
        this.produtos = new ProdutosFacade();
        this.restaurantes = new HashMap<>();
        this.ingredientes = new IngredientesFacade();
        this.funcionarios = new FuncionariosFacade();
        criarMapRestaurantes();
    }

    private void criarMapRestaurantes() {
        Map<String,Restaurante> map = RestauranteDAO.getInstance();
        map.forEach((id, restaurante) -> this.restaurantes.put(id, new RestauranteFacade(restaurante)));
    }

    @Override
    public List<Produto> getTodosProdutos() {
        return new ArrayList<>(this.produtos.getProdutos());
    }

    @Override
    public List<Restaurante> getRestaurantes() {
        return this.restaurantes.values().stream()
                .map(IGestRestaurante::getRestaurante)
                .toList();
    }

    @Override
    public List<Produto> getProdutosIndividuais(String restauranteId) {
        List<Produto> produtos = this.produtos.getProdutos();

        return this.restaurantes.get(restauranteId).filtrarProdutosDisponiveis(produtos);
    }

    @Override
    public List<Menu> getMenus(String restauranteId) {
        List<Menu> menus = this.produtos.getMenus();

        return this.restaurantes.get(restauranteId).filtrarMenusDisponiveis(menus);
    }

    @Override
    public void adicionaRestaurante(String localizacao) {
        Restaurante r = new Restaurante(localizacao);

        RestauranteDAO.getInstance().put(r.getId(), r);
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
        return this.restaurantes.get(restauranteId).existemProdutos();
    }

    @Override
    public void finalizarPedido (Pedido pedido, String restauranteId) {
        this.restaurantes.get(restauranteId).adicionarPedido(pedido);
    }

    @Override
    public List<Ingrediente> getIngredientes() {
        return new ArrayList<>(this.ingredientes.getIngredientes());
    }

    @Override
    public List<Alergenio> getAlergenios() {
        return new ArrayList<>(this.ingredientes.getAlergenios());
    }

    @Override
    public String validaAcesso(String username, String password) {
        return this.funcionarios.validaAcesso(username, password);
    }

    @Override
    public String getRestauranteFuncionario (String funcionarioId) {
        return this.funcionarios.getFuncionario(funcionarioId).getRestauranteId();
    }

    @Override
    public String getPostoTrabalhoFuncionario(String restauranteId, String funcionarioId) {
        return this.restaurantes.get(restauranteId).getPostoTrabalhoFuncionario(funcionarioId);
    }

    @Override
    public String getCargo(String funcionarioId) {
        return this.funcionarios.getFuncionario(funcionarioId).getCargo().toString();
    }

    @Override
    public void adicionaIngrediente(String nome) {
        Ingrediente i = new Ingrediente(nome);
        this.ingredientes.adicionarIngrediente(i);
    }

    @Override
    public void adicionaAlergenio(String nome) {
        Alergenio a = new Alergenio(nome);
        this.ingredientes.adicionarAlergenio(a);
    }

    @Override
    public Ingrediente getIngrediente(String id) {
        return this.ingredientes.getIngrediente(id);
    }

    @Override
    public void adicionaProduto(Produto produto) {
        this.produtos.adicionarProduto(produto);
    }

    @Override
    public void adicionaFuncionario(Funcionario f, String restauranteId) {
        if (restauranteId != null) {
            f.setRestauranteId(restauranteId);
        }

        this.funcionarios.saveFuncionario(f);
    }

    @Override
    public boolean isGestorRestaurante(String managerId, String restauranteId) {
        Funcionario f = this.funcionarios.getFuncionario(managerId);

        if (f == null) {
            return false;
        }

        if (f.getCargo().equals(CargoFuncionario.ADMINISTRADOR)) {
            return true;
        }

        return this.restaurantes.get(restauranteId).isGestorRestaurante(managerId);
    }

    @Override
    public Restaurante getRestaurante(String restauranteId) {
        return this.restaurantes.get(restauranteId).getRestaurante();
    }

    @Override
    public EstatisticasRestaurante getEstatisticasRestaurante(String restauranteId) {
        return this.restaurantes.get(restauranteId).getEstatisticasRestaurante();
    }

    @Override
    public Funcionario getFuncionario(String funcionarioId) {
        return this.funcionarios.getFuncionario(funcionarioId);
    }

    @Override
    public List<Tarefa> getTarefasPendentes(String restauranteId, String postoTrabalhoId) {
        return this.restaurantes.get(restauranteId).getTarefasPendentes(postoTrabalhoId);
    }

    @Override
    public boolean concluirTarefa(Tarefa tarefa, String restauranteId) {
        return this.restaurantes.get(restauranteId).concluirTarefa(tarefa);
    }

    @Override
    public void adicionaStockIngrediente(String restauranteId, String ingredienteId, int quantidade) {
        this.restaurantes.get(restauranteId).adicionaStockIngrediente(ingredienteId, quantidade);
    }

    @Override
    public List<Pedido> getPedidosRestaurante(String restauranteId) {
        return this.restaurantes.get(restauranteId).getPedidosAtuais();
    }

    @Override
    public Produto getProduto(String produtoId) {
        return this.produtos.getProduto(produtoId);
    }

    @Override
    public List<Funcionario> getFuncionariosRestaurante(String restauranteId) {
        return this.restaurantes.get(restauranteId).getFuncionarios();
    }

    @Override
    public List<PostoTrabalho> getPostosTrabalho(String restauranteId) {
        return this.restaurantes.get(restauranteId).getPostosTrabalho();
    }

    @Override
    public void atribuiPostoTrabalho(String restauranteId, String funcionarioId, String postoTrabalhoId) {
        this.restaurantes.get(restauranteId).atribuiPostoTrabalho(funcionarioId, postoTrabalhoId);
    }

    @Override
    public EstatisticasRestaurante getEstatisticasGlobais() {
        double tempoMedioEsperaTotal = 0;
        int totalPedidos = 0;
        double faturacaoTotal = 0;

        for (Map.Entry<String,IGestRestaurante> entry: this.restaurantes.entrySet()) {
            EstatisticasRestaurante estatisticasRestaurante = entry.getValue().getEstatisticasRestaurante();
            tempoMedioEsperaTotal += estatisticasRestaurante.getTempoMedioEspera();
            totalPedidos += estatisticasRestaurante.getTotalPedidos();
            faturacaoTotal += estatisticasRestaurante.getFaturacao();
        }

        return new EstatisticasRestaurante(totalPedidos, faturacaoTotal, tempoMedioEsperaTotal);
    }

    @Override
    public Pedido getPedido(String pedidoId, String restauranteId) {
        return this.restaurantes.get(restauranteId).getPedido(pedidoId);
    }

    @Override
    public void enviaComunicado(String restauranteId, String msg) {
        this.restaurantes.get(restauranteId).enviaComunicado(msg);
    }

    @Override
    public String getComunicado(String restauranteId) {
        return this.restaurantes.get(restauranteId).getComunicado();
    }

    @Override
    public void atrasaPedido(String pedidoId, String restauranteId) {
        this.restaurantes.get(restauranteId).atrasaPedido(pedidoId);
    }
}
