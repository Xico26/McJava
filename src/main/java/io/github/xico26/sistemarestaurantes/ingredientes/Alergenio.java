package io.github.xico26.sistemarestaurantes.ingredientes;

import java.util.UUID;

public class Alergenio {
    private String id;
    private String nome;

    public Alergenio (String nome) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
    }

    public Alergenio (Alergenio a) {
        this.id = a.getId();
        this.nome = a.getNome();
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

        Alergenio a = (Alergenio) obj;
        return this.id.equals(a.getId()) && this.nome.equals(a.getNome());
    }

    @Override
    protected Object clone() {
        return new Alergenio(this);
    }

    @Override
    public String toString() {
        return "Alergénio: " + this.nome;
    }
}
