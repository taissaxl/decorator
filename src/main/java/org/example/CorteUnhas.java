package org.example;


public class CorteUnhas extends ServicoPetDecorator {

    public CorteUnhas(ServicoPet servico) {
        super(servico);
    }

    @Override
    protected String getNomeExtra() {
        return "Corte de Unhas";
    }

    @Override
    protected float getAcrescimo() {
        return 15.0f;
    }
}