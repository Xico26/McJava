package io.github.xico26.sistemarestaurantes.pedidos;

import io.github.xico26.data.PedidoDAO;
import io.github.xico26.sistemarestaurantes.produtos.Produto;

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
    public Pedido criarPedido(String clienteId, List<Produto> produtos, Pagamento pagamento, TipoEntrega tipoEntrega, String notas) {
        Pedido p = new Pedido(clienteId, notas, produtos, pagamento, tipoEntrega);

        return p;
    }

    @Override
    public void processarPedido(Pedido p) {

    }

    @Override
    public Pedido getPedido(String numero) {
        return null;
    }

    @Override
    public void adicionarPedido(Pedido pedido) {
        this.pedidos.put(pedido.getId(), pedido);
    }
}
