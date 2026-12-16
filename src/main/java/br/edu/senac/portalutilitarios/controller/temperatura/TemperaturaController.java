package br.edu.senac.portalutilitarios.controller.temperatura;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import br.edu.senac.portalutilitarios.service.temperatura.TemperaturaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/temperatura")
public class TemperaturaController {
    private final TemperaturaService temperaturaService;

    public TemperaturaController(TemperaturaService temperaturaService) {
        this.temperaturaService = temperaturaService;
    }

    @PostMapping("/converter")
    public ResultadoResponse converter(@RequestBody(required = false) ConversaoRequest request) {
        if (request == null || request.valor() == null) {
            return new ResultadoResponse(false, "Dados Inválidos", "-", "Informe uma temperatura.", "danger");
        }

        // Recebe o formulário em JSON, encaminha os dados ao serviço e devolve o DTO à tela.
        return temperaturaService.converter(request.valor(), request.origem(), request.destino());
    }

    public record ConversaoRequest(Double valor, String origem, String destino) {
    }
}
