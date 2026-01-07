package io.github.xico26.sistemarestaurantes.restaurante;

import java.util.UUID;

public class EstagioPreparacao {
    private String id;
    private String nome;
    private int duracaoEstimada;
    private EstadoEstagio estado;
    private String pedidoId;
    private String postoTrabalho;
    private String notas;

    public EstagioPreparacao(String nome, String pedidoId, String postoTrabalho, String notas) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.pedidoId = pedidoId;
        this.estado = EstadoEstagio.PENDENTE;
        this.postoTrabalho = postoTrabalho;
        this.notas = notas;
    }

    public EstagioPreparacao(EstagioPreparacao ep) {
        this.id = ep.getId();
        this.nome = ep.getNome();
        this.duracaoEstimada = ep.getDuracaoEstimada();
        this.estado = ep.getEstado();
        this.pedidoId = ep.getEstagioPreparacaoId();
        this.postoTrabalho = ep.getPostoTrabalho();
        this.notas = ep.getNotas();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDuracaoEstimada() {
        return duracaoEstimada;
    }

    public void setDuracaoEstimada(int duracaoEstimada) {
        this.duracaoEstimada = duracaoEstimada;
    }

    public EstadoEstagio getEstado() {
        return estado;
    }

    public void setEstado(EstadoEstagio estado) {
        this.estado = estado;
    }

    public String getEstagioPreparacaoId() {
        return pedidoId;
    }

    public void setEstagioPreparacaoId(String pedidoId) {
        this.pedidoId = pedidoId;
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

    public String getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(String pedidoId) {
        this.pedidoId = pedidoId;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        EstagioPreparacao ep = (EstagioPreparacao) obj;
        return this.id.equals(ep.getId());
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return new EstagioPreparacao(this);
    }

    @Override
    public String toString() {
        return "Estágio " + this.nome + "-- Estado " + this.estado;
    }
}
