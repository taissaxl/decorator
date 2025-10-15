package org.example;

public class Banho implements ServicoPet {

    private final float preco;

    public Banho() {
        this.preco = 50.0f;
    }

    public Banho(float preco) {
        this.preco = preco;
    }

    @Override
    public float getPreco() {
        return this.preco;
    }

    @Override
    public String getDescricao() {
        return "Banho";
    }
}