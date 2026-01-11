package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Produto {
    private String id;
    private String nome;
    private double preco;
    private int peso;
    private List<Alergenio> alergenios;
    private List<IngredienteProduto> ingredientes;
    private List<EstagioPreparacao> estagiosPreparacao;

    public Produto (String nome, double preco, int peso, List<Alergenio> alergenios, List<IngredienteProduto> ingredientes, List<EstagioPreparacao> estagiosPreparacao) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.preco = preco;
        this.peso = peso;
        this.alergenios = new ArrayList<>(alergenios);
        this.ingredientes = new ArrayList<>(ingredientes);
        this.estagiosPreparacao = new ArrayList<>(estagiosPreparacao);
    }

    public Produto (String nome, double preco, int peso, List<Alergenio> alergenios) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.preco = preco;
        this.peso = peso;
        this.alergenios = new ArrayList<>(alergenios);
        this.ingredientes = new ArrayList<>();
        this.estagiosPreparacao = new ArrayList<>();
    }

    public Produto (Produto p) {
        this.id = p.getId();
        this.nome = p.getNome();
        this.preco = p.getPreco();
        this.peso = p.getPeso();
        this.alergenios = new ArrayList<>(p.getAlergenios());
        this.ingredientes = new ArrayList<>(p.getIngredientes());
        this.estagiosPreparacao = new ArrayList<>(p.getEstagiosPreparacao());
    }

    public Produto () {
        this.id = UUID.randomUUID().toString();
        this.nome = "";
        this.preco = 0;
        this.peso = 0;
        this.alergenios = new ArrayList<>();
        this.ingredientes = new ArrayList<>();
        this.estagiosPreparacao = new ArrayList<>();
    }

    public Produto (String nome, double preco, int peso) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.preco = preco;
        this.peso = peso;
        this.alergenios = new ArrayList<>();
        this.ingredientes = new ArrayList<>();
        this.estagiosPreparacao = new ArrayList<>();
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

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public List<Alergenio> getAlergenios() {
        return new ArrayList<>(alergenios);
    }

    public void setAlergenios(List<Alergenio> alergenios) {
        this.alergenios = new ArrayList<>(alergenios);
    }

    public List<EstagioPreparacao> getEstagiosPreparacao() {
        return new ArrayList<>(estagiosPreparacao);
    }

    public void setEstagiosPreparacao(List<EstagioPreparacao> estagiosPreparacao) {
        this.estagiosPreparacao = new ArrayList<>(estagiosPreparacao);
    }

    public List<IngredienteProduto> getIngredientes() {
        return new ArrayList<>(ingredientes);
    }

    public void setIngredientes(List<IngredienteProduto> ingredientes) {
        this.ingredientes = new ArrayList<>(ingredientes);
    }

    public boolean contemAlergeniosExcluidos (List<Alergenio> alergenios) {
        for (Alergenio alergenio : alergenios) {
            if (this.alergenios.contains(alergenio)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * 13 + this.nome.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Produto p = (Produto) obj;
        return this.id.equals(p.id) && this.nome.equals(p.nome) && this.preco == p.preco && this.peso == p.peso;
    }

    @Override
    protected Object clone() {
        return new Produto(this);
    }

    @Override
    public String toString() {
        return "Produto: " + this.nome + " -- Peso: " + this.peso + "g -- Preço: " + this.preco + "€";
    }
}
