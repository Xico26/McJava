package io.github.xico26.sistemarestaurantes.pedidos;

import io.github.xico26.data.PedidoDAO;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PedidosFacade implements IGestPedidos {
    private Map<String, Pedido> pedidos;

    public PedidosFacade() {
        this.pedidos = PedidoDAO.getInstance();
    }

    @Override
    public void adicionarPedido(Pedido pedido) {
        this.pedidos.put(pedido.getId(), pedido);
    }

    @Override
    public List<Pedido> getPedidos() {
        return new ArrayList<>(this.pedidos.values());
    }

    @Override
    public List<Pedido> getPedidosByRestaurante(String restauranteId) {
        return new ArrayList<>(((PedidoDAO) this.pedidos).getPedidosByRestaurante(restauranteId));
    }

    @Override
    public void concluirPedido(String pedidoId) {
        Pedido p = this.pedidos.get(pedidoId);

        if (p != null) {
            p.setEstadoPedido(EstadoPedido.PRONTO);
            p.setTempoEfetivo((int) Duration.between(p.getDataPedido(), LocalDateTime.now()).getSeconds());
            this.pedidos.put(pedidoId, p);
        }
    }

    @Override
    public Pedido getPedido(String pedidoId) {
        return this.pedidos.get(pedidoId);
    }
}
