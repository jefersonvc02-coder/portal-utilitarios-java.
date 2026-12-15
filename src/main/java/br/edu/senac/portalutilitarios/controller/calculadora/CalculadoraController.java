package br.edu.senac.portalutilitarios.controller.calculadora;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import br.edu.senac.portalutilitarios.service.calculadora.CalculadoraService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calculadora")
public class CalculadoraController {
    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @PostMapping("/operar")
    public ResultadoResponse operar(@RequestBody OperacaoRequest request) {
        // Recebe o JSON do formulário, delega a regra ao serviço e retorna o DTO à tela.
        if (request == null || request.numero1() == null || request.numero2() == null) {
            return new ResultadoResponse(false, "Dados Inválidos", "-", "Informe os dois números.", "danger");
        }
        return calculadoraService.operar(request.numero1(), request.numero2(), request.operacao());
    }

    public record OperacaoRequest(Double numero1, Double numero2, String operacao) {
    }
}
