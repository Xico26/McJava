package io.github.xico26.sistemarestaurantes.ingredientes;

import java.util.UUID;

public class Ingrediente {
    private String id;
    private String nome;

    public Ingrediente (String nome) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
    }

    public Ingrediente (Ingrediente i) {
        this.id = i.getId();
        this.nome = i.getNome();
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

        Ingrediente i = (Ingrediente) obj;
        return this.id.equals(i.getId()) && this.nome.equals(i.getNome());
    }

    @Override
    protected Object clone() {
        return new Ingrediente(this);
    }

    @Override
    public String toString() {
        return "Ingrediente: " + this.nome;
    }
}
