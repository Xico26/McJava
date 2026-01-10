package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;
import io.github.xico26.sistemarestaurantes.produtos.Menu;
import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.util.List;

public interface IGestRestaurante {
    List<Funcionario> getFuncionarios();

    List<PostoTrabalho> getPostosTrabalho();

    EstatisticasRestaurante getEstatisticasRestaurante();

    List<Pedido> getPedidosAtuais();

    boolean existemMenus ();

    boolean existemProdutos ();

    boolean haStockIngredientesProduto(Produto p);

    void adicionarPedido(Pedido pedido);

    String getPostoTrabalhoFuncionario (String funcionarioId);

    boolean isGestorRestaurante (String funcionarioId);

    Restaurante getRestaurante ();

    List<Tarefa> getTarefasPendentes(String postoTrabalhoId);

    List<Tarefa> getTarefasPedido(String pedidoId);

    boolean concluirTarefa(Tarefa tarefa);

    void adicionaStockIngrediente(String ingredienteId, int quantidade);

    void atribuiPostoTrabalho(String funcionarioId, String postoTrabalhoId);

    void enviaComunicado(String msg);

    String getComunicado();

    void atrasaPedido(String pedidoId);

    List<Produto> filtrarProdutosDisponiveis(List<Produto> produtos);

    List<Menu> filtrarMenusDisponiveis(List<Menu> menus);

    Pedido getPedido(String pedidoId);
}
