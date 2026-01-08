package io.github.xico26.sistemarestaurantes.pedidos.processamento;

public class Tarefa {
    private String pedidoId;
    private String nome;
    private String postoTrabalho;
    private String notas;
    private EstadoTarefa estado;

    public Tarefa (String pedidoId, String nome, String postoTrabalho, String notas) {
        this.pedidoId = pedidoId;
        this.nome = nome;
        this.postoTrabalho = postoTrabalho;
        this.notas = notas;
        this.estado = EstadoTarefa.PENDENTE;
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
}
