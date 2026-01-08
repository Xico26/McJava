package io.github.xico26.sistemarestaurantes;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.produtos.Menu;
import io.github.xico26.sistemarestaurantes.produtos.Produto;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.List;

public interface ISistemaRestaurantes {
    Pedido iniciarPedido (String clienteId, String restauranteId);

    void consultarEstatisticasGlobais();

    List<Produto> getProdutosFiltrados (String restauranteId, List<Alergenio> alergenios);

    List<Restaurante> getRestaurantes();

    List<Produto> getProdutosIndividuais(String restauranteId);

    List<Menu> getMenus(String restauranteId);

    void adicionaRestaurante (String localizacao);

    boolean existemRestaurantes ();

    boolean existemMenus (String restauranteId);

    boolean existemProdutos (String restauranteId);

    void finalizarPedido (Pedido pedido, String restauranteId);

    List<Ingrediente> getIngredientes();

    List<Alergenio> getAlergenios();

    String validaAcesso (String username, String password);

    String getRestauranteFuncionario (String funcionarioId);

    String getPostoTrabalhoFuncionario (String restauranteId, String funcionarioId);

    String getCargo (String funcionarioId);

    void adicionaIngrediente (String nome);

    void adicionaAlergenio (String nome);
}
