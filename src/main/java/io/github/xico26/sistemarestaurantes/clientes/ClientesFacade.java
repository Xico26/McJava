package io.github.xico26.sistemarestaurantes.clientes;

import io.github.xico26.data.ClienteDAO;

import java.util.Map;

public class ClientesFacade implements IGestClientes {
    private Map<String,ClienteComConta> clientes;

    public ClientesFacade() {
        this.clientes = ClienteDAO.getInstance();
    }

    @Override
    public ClienteComConta registarCliente(String nif, String nome, String email, String telemovel) {
        ClienteComConta c =  new ClienteComConta(nif, nome, email, telemovel);

        this.clientes.put(nif, c);

        return c;
    }

    @Override
    public ClienteComConta getCliente(String nif) {
        return this.clientes.get(nif);
    }
}
