package io.github.xico26.sistemarestaurantes.produtos;

import io.github.xico26.sistemarestaurantes.restaurante.armazem.Ingrediente;

public class IngredienteRefeicao {
    private int quantidade;
    private String notasIngrediente;
    private Ingrediente ingrediente;

    public IngredienteRefeicao(int quantidade, String notasIngrediente, Ingrediente ingrediente) {
        this.quantidade = quantidade;
        this.notasIngrediente = notasIngrediente;
        this.ingrediente = ingrediente;
    }

    public IngredienteRefeicao(IngredienteRefeicao ir) {
        this.quantidade = ir.getQuantidade();
        this.notasIngrediente = ir.getNotasIngrediente();
        this.ingrediente = ir.getIngrediente();
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getNotasIngrediente() {
        return notasIngrediente;
    }

    public void setNotasIngrediente(String notasIngrediente) {
        this.notasIngrediente = notasIngrediente;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    @Override
    public int hashCode() {
        return this.quantidade * 7 + this.notasIngrediente.hashCode() * 13 + this.ingrediente.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;
        }

        IngredienteRefeicao ir = (IngredienteRefeicao) obj;
        return this.quantidade == ir.getQuantidade() &&  this.notasIngrediente.equals(ir.getNotasIngrediente()) && this.ingrediente.equals(ir.getIngrediente());
    }

    @Override
    protected Object clone() {
        return new IngredienteRefeicao(this);
    }
}
