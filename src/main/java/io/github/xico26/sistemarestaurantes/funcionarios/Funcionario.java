package io.github.xico26.sistemarestaurantes.funcionarios;

import java.util.UUID;

public class Funcionario {
    private String id;
    private String nome;
    private String contacto;

    public Funcionario(String nome, String contacto) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.contacto = contacto;
    }

    public Funcionario(Funcionario f) {
        this.id = f.getId();
        this.nome = f.getNome();
        this.contacto = f.getContacto();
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

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() +  this.nome.hashCode() + this.contacto.hashCode() * 7;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Funcionario f = (Funcionario) obj;
        return this.id.equals(f.getId()) && this.nome.equals(f.getNome()) && this.contacto.equals(f.getContacto());
    }

    @Override
    public Object clone() {
        return new Funcionario(this);
    }

    @Override
    public String toString() {
        return "Funcionário " + this.nome;
    }
}
