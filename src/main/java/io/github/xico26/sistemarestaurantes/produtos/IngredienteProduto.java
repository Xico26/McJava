package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.ingredientes.Ingrediente;

public class IngredienteProduto {
    private int quantidade;
    private Ingrediente ingrediente;

    public IngredienteProduto(int quantidade, Ingrediente ingrediente) {
        this.quantidade = quantidade;
        this.ingrediente = ingrediente;
    }

    public IngredienteProduto(IngredienteProduto ir) {
        this.quantidade = ir.getQuantidade();
        this.ingrediente = ir.getIngrediente();
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    @Override
    public int hashCode() {
        return this.quantidade * 7 + this.ingrediente.hashCode() * 3;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        IngredienteProduto ir = (IngredienteProduto) obj;
        return this.quantidade == ir.getQuantidade() && this.ingrediente.equals(ir.getIngrediente());
    }

    @Override
    protected Object clone() {
        return new IngredienteProduto(this);
    }
}
