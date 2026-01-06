package io.github.xico26.sistemarestaurantes.clientes;

public class ClienteComConta extends Cliente {
    public String nome;
    public String email;
    public String telemovel;

    public ClienteComConta(String nome, String email, String telemovel, String nif) {
        super(nif);
        this.nome = nome;
        this.email = email;
        this.telemovel = telemovel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelemovel() {
        return telemovel;
    }

    public void setTelemovel(String telemovel) {
        this.telemovel = telemovel;
    }
}
