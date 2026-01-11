package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;

import java.util.*;

public class Restaurante {
    private String id;
    private String localizacao;
    private String gestorRestaurante;
    private Armazem armazem;
    private List<PostoTrabalho> postosTrabalho;
    private Map<String, Funcionario> funcionarios;
    private Map<String, Pedido> pedidos;
    private String comunicados;
    private Map<String, List<Tarefa>> tarefas;

    public Restaurante (String localizacao) {
        this.id = UUID.randomUUID().toString();
        this.localizacao = localizacao;
        this.gestorRestaurante = null;
        this.armazem = new Armazem();
        this.postosTrabalho = new ArrayList<>();
        this.funcionarios = new HashMap<>();
        this.pedidos = new HashMap<>();
        this.comunicados = "";
        this.tarefas = new HashMap<>();

        criarPostosTrabalho();
    }

    public Restaurante (Restaurante r) {
        this.id = r.getId();
        this.localizacao = r.getLocalizacao();
        this.gestorRestaurante = r.getGestorRestaurante();
        this.armazem = r.getArmazem();
        this.postosTrabalho = new ArrayList<>(r.getPostosTrabalho());
        this.funcionarios = new HashMap<>(r.getFuncionarios());
        this.pedidos = new HashMap<>(r.getPedidos());
        this.comunicados = r.getComunicados();
        this.tarefas = new HashMap<>(r.getTarefas());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getGestorRestaurante() {
        return gestorRestaurante;
    }

    public void setGestorRestaurante(String gestorRestaurante) {
        this.gestorRestaurante = gestorRestaurante;
    }

    public Armazem getArmazem() {
        return armazem;
    }

    public void setArmazem(Armazem armazem) {
        this.armazem = armazem;
    }

    public List<PostoTrabalho> getPostosTrabalho() {
        return new ArrayList<>(postosTrabalho);
    }

    public void setPostosTrabalho(List<PostoTrabalho> postosTrabalho) {
        this.postosTrabalho = new ArrayList<>(postosTrabalho);
    }

    public Map<String, Funcionario> getFuncionarios() {
        return new HashMap<>(funcionarios);
    }

    public void setFuncionarios(Map<String, Funcionario> funcionarios) {
        this.funcionarios = new HashMap<>(funcionarios);
    }

    public Map<String, Pedido> getPedidos() {
        return new HashMap<>(this.pedidos);
    }

    public void setPedidos(Map<String, Pedido> pedidos) {
        this.pedidos = new HashMap<>(pedidos);
    }

    public String getComunicados() {
        return comunicados;
    }

    public void setComunicados(String comunicados) {
        this.comunicados = comunicados;
    }

    public Map<String, List<Tarefa>> getTarefas() {
        return new HashMap<>(tarefas);
    }

    public void setTarefas(Map<String, List<Tarefa>> tarefas) {
        this.tarefas = new HashMap<>(tarefas);
    }

    public boolean temStockIngrediente (String nomeIngrediente, int quantidade) {
        return this.armazem.temStockIngrediente(nomeIngrediente, quantidade);
    }

    public void addTarefa (String pedidoId, Tarefa tarefa) {
        if (!this.tarefas.containsKey(pedidoId)) {
            this.tarefas.put(pedidoId, new ArrayList<>());
        }

        List<Tarefa> tarefas = this.tarefas.get(pedidoId);
        tarefas.add(tarefa);
    }

    public void removeTarefas (String pedidoId) {
        this.tarefas.remove(pedidoId);
    }

    public String getPostoTrabalhoFuncionario (String funcionarioId) {
        for (PostoTrabalho p : this.postosTrabalho) {
            if (p.getFuncionarioId() != null && p.getFuncionarioId().equals(funcionarioId)) {
                return p.getId();
            }
        }

        return null;
    }

    public PostoTrabalho getPostoTrabalho (String postoTrabalhoId) {
        for (PostoTrabalho p : this.postosTrabalho) {
            if (p.getId().equals(postoTrabalhoId)) {
                return p;
            }
        }

        return null;
    }

    public void adicionarStockIngrediente(String ingredienteId, int quantidade) {
        this.getArmazem().adicionarStockIngrediente(ingredienteId, quantidade);
    }

    public void removerStockIngrediente(String ingredienteId, int qty) {
        this.getArmazem().removerStockIngrediente(ingredienteId, qty);
    }

    public void criarPostosTrabalho() {
        PostoTrabalho grelha = new PostoTrabalho("Grelha");
        PostoTrabalho forno = new PostoTrabalho("Forno");
        PostoTrabalho fritadeira = new PostoTrabalho("Fritadeira");
        PostoTrabalho preparacao = new  PostoTrabalho("Preparação");

        this.postosTrabalho.add(grelha);
        this.postosTrabalho.add(forno);
        this.postosTrabalho.add(fritadeira);
        this.postosTrabalho.add(preparacao);
    }

    public void addPedido(Pedido pedido) {
        if (!this.pedidos.containsKey(pedido.getId())) {
            this.pedidos.put(pedido.getId(), pedido);
        }
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * 17 +  this.localizacao.hashCode() * 7;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Restaurante r = (Restaurante) obj;
        return this.id.equals(r.getId()) && this.localizacao.equals(r.getLocalizacao());
    }

    @Override
    protected Object clone() {
        return new Restaurante(this);
    }

    @Override
    public String toString() {
        return "Restaurante " + this.localizacao;
    }
}
