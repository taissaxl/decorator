package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ServicoPetTest {

    @Test
    void deveRetornarPrecoDoBanho() {
        ServicoPet servico = new Banho(60.0f);
        assertEquals(60.0f, servico.getPreco());
        assertEquals("Banho", servico.getDescricao());
    }

    @Test
    void deveRetornarDescricaoComTosa() {
        ServicoPet servico = new Tosa(new Banho());
        assertEquals("Banho/Tosa", servico.getDescricao());
    }

    @Test
    void deveSomarPrecoBanhoMaisTosa() {
        ServicoPet servico = new Tosa(new Banho(50.0f));
        assertEquals(90.0f, servico.getPreco());
    }

    @Test
    void deveRetornarDescricaoComVariosExtras() {
        ServicoPet servico =
                new CorteUnhas(
                        new EscovacaoPelagem(
                                new Tosa(
                                        new Banho()
                                )
                        )
                );

        assertEquals(
                "Banho/Tosa/Escovação de Pelagem/Corte de Unhas",
                servico.getDescricao()
        );
    }

    @Test
    void deveRetornarPrecoComVariosExtras() {
        ServicoPet servico =
                new CorteUnhas(
                        new EscovacaoPelagem(
                                new Tosa(
                                        new Banho()
                                )
                        )
                );

        assertEquals(130.0f, servico.getPreco());
    }
}