package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;
import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.util.List;
import java.util.Map;

public interface IGestRestaurante {
    Map<String, Funcionario> getFuncionarios();

    boolean verificarStockIngrediente(String ingredienteId);

    List<PostoTrabalho> getPostosTrabalho();

    EstatisticasRestaurante getEstatisticasRestaurante();

    List<Pedido> getPedidosAtuais();

    void atribuirPedido (Pedido p, PostoTrabalho pt);

    boolean existemMenus ();

    boolean existemProdutos ();

    boolean haStockIngredientesProduto(Produto p);

    void adicionarPedido(Pedido pedido);

    String getPostoTrabalhoFuncionario (String funcionarioId);

    boolean isGestorRestaurante (String funcionarioId);

    Restaurante getRestaurante ();

    List<Tarefa> getTarefasPendentes(String postoTrabalhoId);

    List<Tarefa> getTarefasPedido(String pedidoId);

    void concluirTarefa(Tarefa tarefa);

    void adicionaStockIngrediente(String ingredienteId, int quantidade);
}
