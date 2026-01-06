package io.github.xico26.sistemarestaurantes.clientes;

import java.util.UUID;

public abstract class Cliente {
    private String id;
    private String nif;

    public Cliente (String nif) {
        this.id = UUID.randomUUID().toString();
        this.nif = nif;
    }

    public Cliente (Cliente c) {
        this.id = c.getId();
        this.nif = c.getNif();
    }

    public String getId() {
        return id;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() * this.nif.hashCode() * 13;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        Cliente c = (Cliente) obj;
        return this.id.equals(c.id) && this.nif.equals(c.nif);
    }

    @Override
    public abstract Cliente clone();

    @Override
    public String toString() {
        return "Cliente nº." + this.id + "-- NIF: " + this.nif;
    }
}
