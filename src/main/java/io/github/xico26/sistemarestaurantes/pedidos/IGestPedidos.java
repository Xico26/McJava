package io.github.xico26.sistemarestaurantes.pedidos;

import io.github.xico26.sistemarestaurantes.pedidos.pagamentos.Pagamento;
import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.util.List;

public interface IGestPedidos {
    int calcularTempoEstimado (Pedido p);

    Pedido criarPedido (String clienteId, List<Produto> produtos, Pagamento pagamento, TipoEntrega tipoEntrega, String notas);

    void processarPedido (Pedido p);

    Pedido getPedido (String numero);
}
