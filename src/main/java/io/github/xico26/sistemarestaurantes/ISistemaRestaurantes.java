package io.github.xico26.sistemarestaurantes;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;
import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;
import io.github.xico26.sistemarestaurantes.produtos.Menu;
import io.github.xico26.sistemarestaurantes.produtos.Produto;
import io.github.xico26.sistemarestaurantes.restaurante.EstatisticasRestaurante;
import io.github.xico26.sistemarestaurantes.restaurante.PostoTrabalho;
import io.github.xico26.sistemarestaurantes.restaurante.Restaurante;

import java.util.List;

public interface ISistemaRestaurantes {
    List<Restaurante> getRestaurantes();

    List<Produto> getTodosProdutos();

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

    Ingrediente getIngrediente (String id);

    void adicionaProduto (Produto produto);

    void adicionaFuncionario(Funcionario f, String restauranteId);

    boolean isGestorRestaurante(String managerId, String restauranteId);

    Restaurante getRestaurante(String restauranteId);

    EstatisticasRestaurante getEstatisticasRestaurante(String restauranteId);

    Funcionario getFuncionario(String funcionarioId);

    List<Tarefa> getTarefasPendentes(String restauranteId, String postoTrabalhoId);

    boolean concluirTarefa(Tarefa tarefa, String restauranteId);

    void adicionaStockIngrediente(String restauranteId, String ingredienteId, int quantidade);

    List<Pedido> getPedidosRestaurante(String restauranteId);

    Produto getProduto(String produtoId);

    List<Funcionario> getFuncionariosRestaurante(String restauranteId);

    List<PostoTrabalho> getPostosTrabalho(String restauranteId);

    void atribuiPostoTrabalho(String restauranteId, String funcionarioId, String postoTrabalhoId);

    EstatisticasRestaurante getEstatisticasGlobais();

    Pedido getPedido(String pedidoId, String restauranteId);

    void enviaComunicado(String restauranteId, String msg);

    String getComunicado (String restauranteId);

    void atrasaPedido(String pedidoId, String restauranteId);
}
