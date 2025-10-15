package org.example;

public class Tosa extends ServicoPetDecorator {

    public Tosa(ServicoPet servico) {
        super(servico);
    }

    @Override
    protected String getNomeExtra() {
        return "Tosa";
    }

    @Override
    protected float getAcrescimo() {
        return 40.0f;
    }
}
