package br.edu.senac.portalutilitarios.controller.imc;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import br.edu.senac.portalutilitarios.service.imc.ImcService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/imc")
public class ImcController {
    private final ImcService imcService;

    public ImcController(ImcService imcService) {
        this.imcService = imcService;
    }

    @PostMapping("/calcular")
    public ResultadoResponse calcular(@RequestBody ImcRequest request) {
        // Recebe o JSON do formulário, delega a regra ao serviço e retorna o DTO à tela.
        if (request == null || request.peso() == null || request.altura() == null) {
            return new ResultadoResponse(false, "Dados Inválidos", "-", "Informe peso e altura.", "danger");
        }
        return imcService.calcular(request.peso(), request.altura());
    }

    public record ImcRequest(Double peso, Double altura) {
    }
}
