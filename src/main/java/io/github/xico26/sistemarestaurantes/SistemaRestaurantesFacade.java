package io.github.xico26.sistemarestaurantes;

import io.github.xico26.data.FuncionarioDAO;
import io.github.xico26.data.RestauranteDAO;
import io.github.xico26.sistemarestaurantes.funcionarios.CargoFuncionario;
import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.IGestIngredientes;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.ingredientes.IngredientesFacade;
import io.github.xico26.sistemarestaurantes.pedidos.EstadoPedido;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.EstadoTarefa;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;
import io.github.xico26.sistemarestaurantes.produtos.*;
import io.github.xico26.sistemarestaurantes.restaurante.EstatisticasRestaurante;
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
    private Map<String, Funcionario> funcionarios;

    public SistemaRestaurantesFacade() {
        this.produtos = new ProdutosFacade();
        this.restaurantes = new HashMap<>();
        this.ingredientes = new IngredientesFacade();
        this.funcionarios = FuncionarioDAO.getInstance();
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
    public List<Produto> getTodosProdutos() {
        return new ArrayList<>(this.produtos.getProdutos());
    }

    @Override
    public List<Restaurante> getRestaurantes() {
        return new ArrayList<>(RestauranteDAO.getInstance().values());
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
        pedido.setEstadoPedido(EstadoPedido.EM_FILA);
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
        Funcionario f = ((FuncionarioDAO) this.funcionarios).getFuncionarioByUsername(username);

        if (f == null) {
            return null;
        }

        if (!f.getPassword().equals(password)) {
            return null;
        }

        return f.getId();
    }

    @Override
    public String getRestauranteFuncionario (String funcionarioId) {
        return this.funcionarios.get(funcionarioId).getRestauranteId();
    }

    @Override
    public String getPostoTrabalhoFuncionario(String restauranteId, String funcionarioId) {
        return this.restaurantes.get(restauranteId).getPostoTrabalhoFuncionario(funcionarioId);
    }

    @Override
    public String getCargo(String funcionarioId) {
        return this.funcionarios.get(funcionarioId).getCargo().toString();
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

        this.funcionarios.put(f.getId(), f);
    }

    @Override
    public boolean isGestorRestaurante(String managerId, String restauranteId) {
        Funcionario f = this.funcionarios.get(managerId);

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
        return this.funcionarios.get(funcionarioId);
    }

    @Override
    public List<Tarefa> getTarefasPendentes(String restauranteId, String postoTrabalhoId) {
        return this.restaurantes.get(restauranteId).getTarefasPendentes(postoTrabalhoId);
    }

    @Override
    public void concluirTarefa(Tarefa tarefa, String restauranteId) {
        this.restaurantes.get(restauranteId).concluirTarefa(tarefa);
    }

    @Override
    public void adicionaStockIngrediente(String restauranteId, String ingredienteId, int quantidade) {
        this.restaurantes.get(restauranteId).adicionaStockIngrediente(ingredienteId, quantidade);
    }

    @Override
    public List<Pedido> getPedidosRestaurante(String restauranteId) {
        return this.restaurantes.get(restauranteId).getPedidosAtuais();
    }
}
