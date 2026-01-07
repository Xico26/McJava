package io.github.xico26.sistemarestaurantes.clientes;

public class ClienteOcasional extends Cliente {
    public ClienteOcasional(String nif) {
        super(nif);
    }

    public ClienteOcasional (ClienteOcasional c) {
        super(c);
    }

    @Override
    public Cliente clone() {
        return new ClienteOcasional(this);
    }
}
