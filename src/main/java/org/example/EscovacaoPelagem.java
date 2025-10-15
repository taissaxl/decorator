package org.example;

public class EscovacaoPelagem extends ServicoPetDecorator {

    public EscovacaoPelagem(ServicoPet servico) {
        super(servico);
    }

    @Override
    protected String getNomeExtra() {
        return "Escovação de Pelagem";
    }

    @Override
    protected float getAcrescimo() {
        return 25.0f;
    }
}
