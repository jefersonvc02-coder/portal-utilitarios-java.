package br.edu.senac.portalutilitarios.service.signos;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SignosServiceTest {
    private final SignosService service = new SignosService();

    @Test
    void retornaSignosOcidentalEChines() {
        var resultado = service.descobrirSignos(LocalDate.of(2000, 3, 21));

        assertTrue(resultado.sucesso());
        assertEquals("Áries | Dragão", resultado.valorPrincipal());
    }

    @Test
    void rejeitaDataNulaOuFutura() {
        assertFalse(service.descobrirSignos(null).sucesso());
        assertFalse(service.descobrirSignos(LocalDate.now().plusDays(1)).sucesso());
    }
}
