package io.github.xico26.sistemarestaurantes;

import io.github.xico26.sistemarestaurantes.clientes.ClienteComConta;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.produtos.Produto;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.List;

public interface ISistemaRestaurantes {
    Pedido iniciarPedido (String clienteId, String restauranteId);

    void consultarEstatisticasGlobais();

    List<Produto> getProdutosFiltrados (List<Alergenio> alergenios);

    List<Restaurante> getRestaurantes();

    List<ClienteComConta> getClientesComConta();

    List<Produto> getProdutos();

    void adicionaRestaurante (Restaurante restaurante);

    boolean existemRestaurantes ();
}
