package io.github.xico26.sistemarestaurantes.pedidos;

import java.util.List;

public interface IGestPedidos {
    void adicionarPedido (Pedido pedido);

    List<Pedido> getPedidos();

    List<Pedido> getPedidosByRestaurante (String restauranteId);

    void concluirPedido(String pedidoId);

    Pedido getPedido(String pedidoId);
}
