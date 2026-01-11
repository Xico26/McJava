package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.pedidos.processamento.Tarefa;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PostoTrabalho {
    private String id;
    private String funcionarioId;
    private List<Tarefa> tarefas;
    private String nome;

    public PostoTrabalho() {
        this.id = UUID.randomUUID().toString();
        this.tarefas = new ArrayList<>();
    }

    public PostoTrabalho (String nome) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.tarefas = new ArrayList<>();
    }

    public PostoTrabalho (PostoTrabalho pt) {
        this.id = pt.getId();
        this.funcionarioId = pt.getFuncionarioId();
        this.tarefas = new ArrayList<>(pt.getTarefas());
        this.nome = pt.getNome();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFuncionarioId() {
        return funcionarioId;
    }

    public void setFuncionarioId(String funcionarioId) {
        this.funcionarioId = funcionarioId;
    }

    public List<Tarefa> getTarefas() {
        return new ArrayList<>(tarefas);
    }

    public void setTarefas(List<Tarefa> tarefas) {
        this.tarefas = new ArrayList<>(tarefas);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * 17;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        PostoTrabalho pt = (PostoTrabalho) obj;
        return this.id.equals(pt.getId());
    }

    @Override
    protected Object clone() {
        return new PostoTrabalho (this);
    }

    @Override
    public String toString() {
        return "Posto Trabalho - " + this.getNome();
    }
}
