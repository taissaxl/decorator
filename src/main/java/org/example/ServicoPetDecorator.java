package org.example;

public abstract class ServicoPetDecorator implements ServicoPet {

    private ServicoPet servico;

    protected ServicoPetDecorator(ServicoPet servico) {
        this.servico = servico;
    }

    protected ServicoPet getServico() {
        return servico;
    }

    protected void setServico(ServicoPet servico) {
        this.servico = servico;
    }

    protected abstract String getNomeExtra();

    protected abstract float getAcrescimo();

    @Override
    public float getPreco() {
        return this.servico.getPreco() + this.getAcrescimo();
    }

    @Override
    public String getDescricao() {
        return this.servico.getDescricao() + "/" + this.getNomeExtra();
    }
}