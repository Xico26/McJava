package io.github.xico26.sistemarestaurantes.pedidos;

import io.github.xico26.sistemarestaurantes.produtos.Produto;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static io.github.xico26.sistemarestaurantes.pedidos.EstadoPedido.EM_PREPARACAO;

public class Pedido {
    private static int numPedidos = 0;
    private String id;
    private int numero;
    private int posicaoOrdem;
    private int tempoEstimado;
    private int tempoEfetivo;
    private String nifCliente;
    private String notasPedido;
    private List<Produto> produtos;
    private Pagamento pagamento;
    private TipoEntrega tipoEntrega;
    private EstadoPedido estadoPedido;
    private String restauranteId;
    LocalDateTime dataPedido;

    public Pedido (String nifCliente, String notasPedido, List<Produto> produtos, Pagamento pagamento, TipoEntrega tipoEntrega, String restauranteId) {
        this.id = UUID.randomUUID().toString();
        this.numero = numPedidos;
        this.nifCliente = nifCliente;
        this.notasPedido = notasPedido;
        this.produtos = new ArrayList<>(produtos);
        this.pagamento = pagamento;
        this.tipoEntrega = tipoEntrega;
        this.estadoPedido = EM_PREPARACAO;
        this.dataPedido = LocalDateTime.now();
        this.restauranteId = restauranteId;

        numPedidos++;
    }

    public Pedido () {
        this.id = UUID.randomUUID().toString();
        this.numero = numPedidos;
        this.nifCliente = "";
        this.notasPedido = "";
        this.produtos = new ArrayList<>();
        this.pagamento = new Pagamento(0, null);
        this.tipoEntrega = null;
        this.estadoPedido = null;
        this.dataPedido = LocalDateTime.now();
        this.restauranteId = null;

        numPedidos++;
    }

    public Pedido (Pedido pedido) {
        this.id = pedido.getId();
        this.numero = pedido.getNumero();
        this.posicaoOrdem = pedido.getPosicaoOrdem();
        this.tempoEstimado = pedido.getTempoEstimado();
        this.tempoEfetivo = pedido.getTempoEfetivo();
        this.nifCliente = pedido.getNifCliente();
        this.notasPedido = pedido.getNotasPedido();
        this.produtos = new ArrayList<>(pedido.getProdutos());
        this.pagamento = pedido.getPagamento();
        this.tipoEntrega = pedido.getTipoEntrega();
        this.estadoPedido = pedido.getEstadoPedido();
        this.dataPedido = pedido.getDataPedido();
        this.restauranteId = pedido.getRestauranteId();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getPosicaoOrdem() {
        return posicaoOrdem;
    }

    public void setPosicaoOrdem(int posicaoOrdem) {
        this.posicaoOrdem = posicaoOrdem;
    }

    public int getTempoEstimado() {
        return tempoEstimado;
    }

    public void setTempoEstimado(int tempoEstimado) {
        this.tempoEstimado = tempoEstimado;
    }

    public int getTempoEfetivo() {
        return tempoEfetivo;
    }

    public void setTempoEfetivo(int tempoEfetivo) {
        this.tempoEfetivo = tempoEfetivo;
    }

    public String getNifCliente() {
        return nifCliente;
    }

    public void setNifCliente(String nifCliente) {
        this.nifCliente = nifCliente;
    }

    public String getNotasPedido() {
        return notasPedido;
    }

    public void setNotasPedido(String notasPedido) {
        this.notasPedido = notasPedido;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public TipoEntrega getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(TipoEntrega tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public EstadoPedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }

    public String getRestauranteId() {
        return restauranteId;
    }

    public void setRestauranteId(String restauranteId) {
        this.restauranteId = restauranteId;
    }

    public double getValor() {
        return this.pagamento.getValor();
    }

    public void pagarPedido() {
    }

    public void adicionarProduto (Produto produto) {
        this.produtos.add(produto);
        this.pagamento.aumentaTotal(produto.getPreco());
    }

    public double getPreco () {
        return this.pagamento.getValor();
    }

    public void setMetodoPagamento (MetodoPagamento metodoPagamento) {
        this.pagamento.setMetodoPagamento(metodoPagamento);
        this.pagamento.setEfetuado(true);
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * 3 + this.numero +  this.posicaoOrdem;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Pedido p = (Pedido) obj;
        return this.id.equals(p.getId()) && this.nifCliente.equals(p.getNifCliente());
    }

    @Override
    protected Object clone() {
        return new Pedido(this);
    }

    @Override
    public String toString() {

        return "Pedido " + this.numero + "\n" +
                "Posição na ordem:  " + this.posicaoOrdem + "\n" +
                "Tempo estimado:  " + this.tempoEstimado + "\n";
    }
}
