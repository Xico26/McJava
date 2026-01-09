package io.github.xico26.sistemarestaurantes.pedidos;

import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.util.List;

public interface IGestPedidos {
    int calcularTempoEstimado (Pedido p);

    Pedido criarPedido (String clienteId, List<Produto> produtos, Pagamento pagamento, TipoEntrega tipoEntrega, String notas, String restauranteId);

    void processarPedido (Pedido p);

    Pedido getPedido (String numero);

    void adicionarPedido (Pedido pedido);

    List<Pedido> getPedidos();

    List<Pedido> getPedidosByRestaurante (String restauranteId);

    void concluirPedido(String pedidoId);
}
