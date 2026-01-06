package io.github.xico26.sistemarestaurantes.restaurante;

import io.github.xico26.sistemarestaurantes.funcionarios.Funcionario;
import io.github.xico26.sistemarestaurantes.funcionarios.GestorRestaurante;
import io.github.xico26.sistemarestaurantes.pedidos.Pedido;
import io.github.xico26.sistemarestaurantes.restaurante.armazem.Armazem;

import java.util.*;

public class Restaurante {
    private String id;
    private String localizacao;
    private GestorRestaurante gestorRestaurante;
    private Armazem armazem;
    private List<PostoTrabalho> postosTrabalho;
    private Map<String, Funcionario> funcionarios;
    private Map<String, Pedido> pedidos;

    public Restaurante (String localizacao, GestorRestaurante gestorRestaurante) {
        this.id = UUID.randomUUID().toString();
        this.localizacao = localizacao;
        this.gestorRestaurante = gestorRestaurante;
        this.armazem = new Armazem();
        this.postosTrabalho = new ArrayList<>();
        this.funcionarios = new HashMap<>();
        this.pedidos = new HashMap<>();
    }

    public Restaurante (Restaurante r) {
        this.id = r.getId();
        this.localizacao = r.getLocalizacao();
        this.gestorRestaurante = r.getGestorRestaurante();
        this.armazem = r.getArmazem();
        this.postosTrabalho = new ArrayList<>(r.getPostosTrabalho());
        this.funcionarios = new HashMap<>(r.getFuncionarios());
        this.pedidos = new HashMap<>(r.getPedidos());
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

    public GestorRestaurante getGestorRestaurante() {
        return gestorRestaurante;
    }

    public void setGestorRestaurante(GestorRestaurante gestorRestaurante) {
        this.gestorRestaurante = gestorRestaurante;
    }

    public Armazem getArmazem() {
        return armazem;
    }

    public void setArmazem(Armazem armazem) {
        this.armazem = armazem;
    }

    public List<PostoTrabalho> getPostosTrabalho() {
        return postosTrabalho;
    }

    public void setPostosTrabalho(List<PostoTrabalho> postosTrabalho) {
        this.postosTrabalho = postosTrabalho;
    }

    public Map<String, Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(Map<String, Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public Map<String, Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(Map<String, Pedido> pedidos) {
        this.pedidos = pedidos;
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
