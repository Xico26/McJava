package io.github.xico26.sistemarestaurantes.restaurante;

import java.util.UUID;

public class PostoTrabalho {
    private String id;
    private String funcionarioId;

    public PostoTrabalho() {
        this.id = UUID.randomUUID().toString();
    }

    public PostoTrabalho (PostoTrabalho pt) {
        this.id = pt.getId();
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
        return super.toString();
    }
}
