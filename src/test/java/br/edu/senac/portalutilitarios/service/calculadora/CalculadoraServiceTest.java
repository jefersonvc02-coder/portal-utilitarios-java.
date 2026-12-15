package br.edu.senac.portalutilitarios.service.calculadora;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculadoraServiceTest {
    private final CalculadoraService service = new CalculadoraService();

    @Test
    void somaValores() {
        ResultadoResponse resultado = service.operar(7, 4, "somar");

        assertTrue(resultado.sucesso());
        assertEquals("11.00", resultado.valorPrincipal());
        assertEquals("7.0 + 4.0", resultado.detalhes());
    }

    @Test
    void executaSubtracaoMultiplicacaoEDivisao() {
        assertEquals("3.00", service.operar(7, 4, "subtrair").valorPrincipal());
        assertEquals("28.00", service.operar(7, 4, "multiplicar").valorPrincipal());
        assertEquals("1.75", service.operar(7, 4, "dividir").valorPrincipal());
    }

    @Test
    void rejeitaDivisaoPorZero() {
        ResultadoResponse resultado = service.operar(7, 0, "dividir");

        assertFalse(resultado.sucesso());
        assertEquals("Não é possível dividir por zero.", resultado.detalhes());
    }
}
