package io.github.xico26.sistemarestaurantes.pedidos;

import io.github.xico26.data.PedidoDAO;
import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PedidosFacade implements IGestPedidos {
    private Map<String, Pedido> pedidos;

    public PedidosFacade() {
        this.pedidos = PedidoDAO.getInstance();
    }

    @Override
    public int calcularTempoEstimado(Pedido p) {
        return 0;
    }

    @Override
    public Pedido criarPedido(String clienteId, List<Produto> produtos, Pagamento pagamento, TipoEntrega tipoEntrega, String notas, String restauranteId) {
        Pedido p = new Pedido(clienteId, notas, produtos, pagamento, tipoEntrega, restauranteId);

        return p;
    }

    @Override
    public void processarPedido(Pedido p) {

    }

    @Override
    public Pedido getPedido(String id) {
        return this.getPedido(id);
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
            this.pedidos.put(pedidoId, p);
        }
    }
}
