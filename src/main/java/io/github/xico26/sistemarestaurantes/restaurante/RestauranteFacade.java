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
    public List<Funcionario> getFuncionarios() {
        return this.funcionarios.getFuncionariosByRestaurante(this.restaurante.getId());
    }

    @Override
    public List<PostoTrabalho> getPostosTrabalho() {
        return this.restaurante.getPostosTrabalho();
    }

    @Override
    public EstatisticasRestaurante getEstatisticasRestaurante() {
        List<Pedido> pedidosRealizados = this.pedidos.getPedidosByRestaurante(this.restaurante.getId());

        int totalPedidos = pedidosRealizados.size();
        double faturacao = pedidosRealizados.stream().mapToDouble(Pedido::getPreco).sum();
        double tempoMedioEspera = (pedidosRealizados.stream().mapToDouble(Pedido::getTempoEfetivo).sum()) / totalPedidos;

        return new EstatisticasRestaurante(totalPedidos, faturacao, tempoMedioEspera);
    }

    @Override
    public List<Pedido> getPedidosAtuais() {
        List<Pedido> todosPedidos = this.pedidos.getPedidosByRestaurante(this.restaurante.getId());

        return new ArrayList<>(todosPedidos.stream().filter(p -> !(p.getEstadoPedido().equals(EstadoPedido.PRONTO))).toList());
    }

    @Override
    public boolean existemMenus() {
        List<Produto> todosProdutos = new ArrayList<>(ProdutoDAO.getInstance().getTodos());

        return todosProdutos.stream()
                .filter(p -> (p instanceof Menu))
                .map(p -> (Menu) p)
                .anyMatch(m -> m.getProdutos().stream()
                    .allMatch(this::haStockIngredientesProduto));
    }

    @Override
    public boolean existemProdutos() {
        List<Produto> todosProdutos = new ArrayList<>(ProdutoDAO.getInstance().getTodos());

        return todosProdutos.stream()
                .filter(p -> !(p instanceof Menu))
                .anyMatch(this::haStockIngredientesProduto);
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
        pedido.setEstadoPedido(EstadoPedido.EM_FILA);

        int tempoEstimado = processarPedido(pedido);
        pedido.setTempoEstimado(tempoEstimado);

        this.restaurante.addPedido(pedido);
        this.pedidos.adicionarPedido(pedido);
        save();
    }

    private int processarPedido(Pedido p) {
        int tempoEstimado = 0;

        for (Map.Entry<String,Integer> entry: p.getProdutos().entrySet()) {
            Produto prod = ProdutoDAO.getInstance().get(entry.getKey());
            int qty = entry.getValue();
            int tempoProduto = 0;

            for (EstagioPreparacao e: prod.getEstagiosPreparacao()) {
                int d = e.getDuracao() * qty;
                Tarefa t = new Tarefa(p.getId(), e.getNome(), e.getPostoTrabalho(), p.getNotasPedido(), d, qty);
                this.restaurante.addTarefa(p.getId(), t);
                tempoProduto += d;
            }

            for (IngredienteProduto ip: prod.getIngredientes()) {
                int totalQty = ip.getQuantidade() * qty;
                this.restaurante.removerStockIngrediente(ip.getIngrediente().getId(), totalQty);
            }

            if (tempoProduto > tempoEstimado) {
                tempoEstimado = tempoProduto;
            }
        }

        return tempoEstimado;
    }

    public void save() {
        RestauranteDAO.getInstance().put(this.restaurante.getId(), this.restaurante);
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

    public String getNomePosto(String postoTrabalhoId) {
        return this.restaurante.getPostoTrabalho(postoTrabalhoId).getNome();
    }

    @Override
    public List<Tarefa> getTarefasPendentes(String postoTrabalhoId) {
        return this.restaurante.getTarefas().values().stream()
                .flatMap(List::stream)
                .filter(t -> t.getPostoTrabalho().equals(getNomePosto(postoTrabalhoId)))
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
    public boolean concluirTarefa(Tarefa tarefa) {
        tarefa.terminarTarefa();

        String pedidoId = tarefa.getPedidoId();

        List<Tarefa> tarefasPedido = getTarefasPedido(pedidoId);

        boolean pedidoCompleto = tarefasPedido.stream().allMatch(t -> t.getEstado().equals(EstadoTarefa.CONCLUIDO));

        if (pedidoCompleto) {
            this.pedidos.concluirPedido(pedidoId);
            this.restaurante.removeTarefas(pedidoId);
        }

        return pedidoCompleto;
    }

    @Override
    public void adicionaStockIngrediente(String ingredienteId, int quantidade) {
        this.restaurante.adicionarStockIngrediente(ingredienteId, quantidade);

        save();
    }

    @Override
    public void atribuiPostoTrabalho(String funcionarioId, String postoTrabalhoId) {
        PostoTrabalho atual = null;
        String postoAtualId =  this.restaurante.getPostoTrabalhoFuncionario(funcionarioId);

        if (postoAtualId != null) {
            atual = this.restaurante.getPostoTrabalho(getPostoTrabalhoFuncionario(funcionarioId));
        }

        PostoTrabalho pt = this.restaurante.getPostoTrabalho(postoTrabalhoId);

        if (pt != null) {
            pt.setFuncionarioId(funcionarioId);
            RestauranteDAO.getInstance().updateFuncionarioPostoTrabalho(postoTrabalhoId, funcionarioId);
            if (atual != null) {
                atual.setFuncionarioId(null);
                RestauranteDAO.getInstance().updateFuncionarioPostoTrabalho(postoAtualId, null);
            }
        } else {
            throw new IllegalArgumentException("Posto de trabalho inválido!");
        }
    }

    @Override
    public void enviaComunicado(String msg) {
        this.restaurante.setComunicados(msg);
    }

    @Override
    public String getComunicado() {
        return this.restaurante.getComunicados();
    }

    @Override
    public void atrasaPedido(String pedidoId) {
        Pedido p = this.pedidos.getPedido(pedidoId);

        p.setTempoEstimado(p.getTempoEstimado() + 600);
        p.setPosicaoOrdem(p.getPosicaoOrdem() + 5);
    }

    @Override
    public List<Produto> filtrarProdutosDisponiveis(List<Produto> produtos) {
        return produtos.stream()
                .filter(p -> !(p instanceof Menu))
                .filter(this::haStockIngredientesProduto)
                .toList();
    }

    @Override
    public List<Menu> filtrarMenusDisponiveis(List<Menu> menus) {
        return menus.stream()
                .filter(this::haStockIngredientesProduto)
                .toList();
    }

    @Override
    public Pedido getPedido(String pedidoId) {
        return this.restaurante.getPedidos().get(pedidoId);
    }
}
