package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ControleAcademicoServiceTest {

    private final ControleAcademicoService service = new ControleAcademicoService();

    @Test
    public void testCalcularMediaCenarioPadrao() {
        double resultado = service.calcularMedia(7.0, 9.0);
        assertEquals(8.0, resultado, 0.001); // Espera 8, mas vai receber 11.5
    }

    @Test
    public void testCalcularMediaNotasIguais() {
        double resultado = service.calcularMedia(6.5, 6.5);
        assertEquals(6.5, resultado, 0.001);
    }

    @Test
    public void testCalcularMediaComNotaZero() {
        double resultado = service.calcularMedia(0.0, 10.0);
        assertEquals(5.0, resultado, 0.001);
    }

   
    @Test
    public void testCalcularMediaValoresDecimaisFronteira() {
        double resultado = service.calcularMedia(5.5, 8.5);
        assertEquals(7.0, resultado, 0.001);
    }
}