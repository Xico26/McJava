package io.github.xico26.sistemarestaurantes.pedidos.processamento;

import java.util.UUID;

public class Tarefa {
    private String id;
    private String pedidoId;
    private String nome;
    private String postoTrabalho;
    private String notas;
    private EstadoTarefa estado;

    public Tarefa (String pedidoId, String nome, String postoTrabalho, String notas) {
        this.id = UUID.randomUUID().toString();
        this.pedidoId = pedidoId;
        this.nome = nome;
        this.postoTrabalho = postoTrabalho;
        this.notas = notas;
        this.estado = EstadoTarefa.PENDENTE;
    }

    public Tarefa (Tarefa t) {
        this.id = t.getId();
        this.pedidoId = t.getPedidoId();
        this.nome = t.getNome();
        this.postoTrabalho = t.getPostoTrabalho();
        this.notas = t.getNotas();
        this.estado = t.getEstado();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(String pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPostoTrabalho() {
        return postoTrabalho;
    }

    public void setPostoTrabalho(String postoTrabalho) {
        this.postoTrabalho = postoTrabalho;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public EstadoTarefa getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarefa estado) {
        this.estado = estado;
    }

    public void iniciarTarefa () {
        this.estado = EstadoTarefa.EM_EXECUCAO;
    }

    public void terminarTarefa () {
        this.estado = EstadoTarefa.CONCLUIDO;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * 5;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Tarefa t = (Tarefa) obj;
        return this.id.equals(t.getId());
    }

    @Override
    protected Object clone() {
        return new Tarefa(this);
    }

    @Override
    public String toString() {
        return "Tarefa " + this.nome;
    }
}
