package io.github.xico26.sistemarestaurantes.produtos;

import java.util.UUID;

public class EstagioPreparacao {
    private String id;
    private String nome;
    private String postoTrabalho;
    private String ingredienteId;
    private int duracao;
    private int quantidade;

    public EstagioPreparacao(String nome, String postoTrabalho, int duracao, String ingredienteId) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.postoTrabalho = postoTrabalho;
        this.duracao = duracao;
        this.ingredienteId = ingredienteId;
    }

    public EstagioPreparacao(EstagioPreparacao ep) {
        this.id = ep.getId();
        this.nome = ep.getNome();
        this.duracao = ep.getDuracao();
        this.postoTrabalho = ep.getPostoTrabalho();
        this.ingredienteId = ep.getIngredienteId();
        this.quantidade = ep.getQuantidade();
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

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getPostoTrabalho() {
        return postoTrabalho;
    }

    public void setPostoTrabalho(String postoTrabalho) {
        this.postoTrabalho = postoTrabalho;
    }

    public String getIngredienteId() {
        return ingredienteId;
    }

    public void setIngredienteId(String ingredienteId) {
        this.ingredienteId = ingredienteId;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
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
    protected Object clone() {
        return new EstagioPreparacao(this);
    }

    @Override
    public String toString() {
        return "Estágio " + this.nome;
    }
}
