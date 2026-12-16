package br.edu.senac.portalutilitarios.service.temperatura;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TemperaturaServiceTest {
    private final TemperaturaService service = new TemperaturaService();

    @Test
    void converteCelsiusParaFahrenheit() {
        ResultadoResponse resultado = service.converter(100, "c", "f");

        assertTrue(resultado.sucesso());
        assertEquals("212.00° F", resultado.valorPrincipal());
    }

    @Test
    void rejeitaEscalaInvalidaEAbaixoDoZeroAbsoluto() {
        assertFalse(service.converter(10, "X", "C").sucesso());
        assertFalse(service.converter(-1, "K", "C").sucesso());
    }

    @Test
    void converteZeroAbsolutoParaKelvinSemResultadoNegativo() {
        ResultadoResponse resultado = service.converter(-459.67, "F", "K");

        assertTrue(resultado.sucesso());
        assertEquals("0.00 K", resultado.valorPrincipal());
    }
}
