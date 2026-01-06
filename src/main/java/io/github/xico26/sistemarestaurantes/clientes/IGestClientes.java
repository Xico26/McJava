package io.github.xico26.sistemarestaurantes.clientes;

public interface IGestClientes {
    ClienteComConta registarCliente(String nif, String nome, String email, String telemovel);

    ClienteComConta getCliente(String nif);
}
