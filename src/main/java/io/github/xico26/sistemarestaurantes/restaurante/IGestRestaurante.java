package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;

import java.util.List;
import java.util.Map;

public interface IGestRestaurante {
    Map<String, Funcionario> getFuncionarios();

    boolean verificarStockIngrediente(String ingredienteId);

    List<PostoTrabalho> getPostosTrabalho();

    EstatisticasRestaurante getEstatisticasRestaurante(String funcionarioId);

    List<Pedido> getPedidosAtuais();

    void adicionarPedido (Pedido p);

    void atribuirPedido (Pedido p, PostoTrabalho pt);
}
