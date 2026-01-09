package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.ingredientes.Alergenio;

import java.util.List;

public class Bebida extends Produto {
    public Bebida (String nome, double preco, int peso, List<Alergenio> alergenios, List<IngredienteProduto> ingredientes, List<EstagioPreparacao> estagiosPreparacao) {
        super(nome, preco, peso, alergenios, ingredientes, estagiosPreparacao);
    }

    public Bebida(String nome, double preco, int peso, List<Alergenio> alergenios) {
        super(nome, preco, peso, alergenios);
    }

    public Bebida() {
        super();
    }

    public Bebida(Produto p) {
        super(p);
    }
}
