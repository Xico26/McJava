package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.restaurante.armazem.Alergenio;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Produto {
    private String id;
    private String nome;
    private double preco;
    private int peso;
    private List<Alergenio> alergenios;

    public Produto (String nome, double preco, int peso, List<Alergenio> alergenios) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.preco = preco;
        this.peso = peso;
        this.alergenios = new ArrayList<>(alergenios);
    }

    public Produto (Produto p) {
        this.id = p.getId();
        this.nome = p.getNome();
        this.preco = p.getPreco();
        this.peso = p.getPeso();
        this.alergenios = new ArrayList<>(p.getAlergenios());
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
        return alergenios;
    }

    public void setAlergenios(List<Alergenio> alergenios) {
        this.alergenios = new ArrayList<>(alergenios);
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
