package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.data.ProdutoDAO;
import io.github.xico26.data.RestauranteDAO;
import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.funcionarios.FuncionariosFacade;
import io.github.xico26.sistemarestaurantes.funcionarios.IGestFuncionarios;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.pedidos.EstadoPedido;
import io.github.xico26.sistemarestaurantes.pedidos.IGestPedidos;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.PedidosFacade;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.EstadoTarefa;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;
import io.github.xico26.sistemarestaurantes.produtos.EstagioPreparacao;
import io.github.xico26.sistemarestaurantes.produtos.IngredienteProduto;
import io.github.xico26.sistemarestaurantes.produtos.Menu;
import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.util.ArrayList;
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
    public EstatisticasRestaurante getEstatisticasRestaurante() {
        List<Pedido> pedidosRealizados = this.pedidos.getPedidosByRestaurante(this.restaurante.getId());

        int totalPedidos = pedidosRealizados.size();
        double faturacao = pedidosRealizados.stream().mapToDouble(Pedido::getValor).sum();
        double tempoMedioEspera = (pedidosRealizados.stream().mapToDouble(Pedido::getTempoEfetivo).sum()) / totalPedidos;

        EstatisticasRestaurante er = new EstatisticasRestaurante(totalPedidos, faturacao, tempoMedioEspera);

        return er;
    }

    @Override
    public List<Pedido> getPedidosAtuais() {
        List<Pedido> todosPedidos = this.pedidos.getPedidosByRestaurante(this.restaurante.getId());

        return new ArrayList<>(todosPedidos.stream().filter(p -> !(p.getEstadoPedido().equals(EstadoPedido.PRONTO))).toList());
    }

    @Override
    public void atribuirPedido(Pedido p, PostoTrabalho pt) {

    }

    @Override
    public boolean existemMenus() {
        List<Produto> todosProdutos = new ArrayList<>(ProdutoDAO.getInstance().getTodos());

        return todosProdutos.stream()
                .filter(p -> (p instanceof Menu))
                .map(p -> (Menu) p)
                .anyMatch(m -> m.getProdutos().stream()
                    .allMatch(p -> haStockIngredientesProduto(p)));
    }

    @Override
    public boolean existemProdutos() {
        List<Produto> todosProdutos = new ArrayList<>(ProdutoDAO.getInstance().getTodos());

        return todosProdutos.stream()
                .filter(p -> !(p instanceof Menu))
                .anyMatch(p -> haStockIngredientesProduto(p));
    }

    @Override
    public boolean haStockIngredientesProduto(Produto p) {
        for (IngredienteProduto ip: p.getIngredientes()) {
            Ingrediente i = ip.getIngrediente();
            if (!this.restaurante.temStockIngrediente(i.getId(), ip.getQuantidade())) {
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

    @Override
    public boolean isGestorRestaurante(String funcionarioId) {
        return this.restaurante.getGestorRestaurante().equals(funcionarioId);
    }

    @Override
    public Restaurante getRestaurante() {
        return this.restaurante;
    }

    @Override
    public List<Tarefa> getTarefasPendentes(String postoTrabalhoId) {
        return this.restaurante.getTarefas().values().stream()
                .flatMap(List::stream)
                .filter(t -> t.getPostoTrabalho().equals(postoTrabalhoId))
                .filter(t -> t.getEstado() != EstadoTarefa.CONCLUIDO)
                .toList();
    }

    @Override
    public List<Tarefa> getTarefasPedido (String pedidoId) {
        return this.restaurante.getTarefas().values().stream()
                .flatMap(List::stream)
                .filter(t -> t.getPedidoId().equals(pedidoId))
                .toList();
    }

    @Override
    public void concluirTarefa(Tarefa tarefa) {
        tarefa.setEstado(EstadoTarefa.CONCLUIDO);

        String pedidoId = tarefa.getPedidoId();

        List<Tarefa> tarefasPedido = getTarefasPedido(pedidoId);

        boolean pedidoCompleto = tarefasPedido.stream().allMatch(t -> t.getEstado().equals(EstadoTarefa.CONCLUIDO));

        if (pedidoCompleto) {
            this.pedidos.concluirPedido(pedidoId);
            this.restaurante.removeTarefas(pedidoId);
        }
    }

    @Override
    public void adicionaStockIngrediente(String ingredienteId, int quantidade) {
        this.restaurante.adicionarStockIngrediente(ingredienteId, quantidade);

        RestauranteDAO.getInstance().put(this.restaurante.getId(), this.restaurante);
    }
}
