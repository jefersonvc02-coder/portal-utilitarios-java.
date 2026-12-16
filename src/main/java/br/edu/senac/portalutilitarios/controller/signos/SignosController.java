package br.edu.senac.portalutilitarios.controller.signos;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import br.edu.senac.portalutilitarios.service.signos.SignosService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/signos")
public class SignosController {
    private final SignosService signosService;

    public SignosController(SignosService signosService) {
        this.signosService = signosService;
    }

    @PostMapping("/consultar")
    public ResultadoResponse consultar(@RequestBody(required = false) SignosRequest request) {
        if (request == null || request.nascimento() == null) {
            return new ResultadoResponse(false, "Data Inválida", "-", "Informe uma data de nascimento.", "danger");
        }

        // Encaminha a data ISO recebida no JSON ao serviço e retorna seu DTO à tela.
        return signosService.descobrirSignos(request.nascimento());
    }

    public record SignosRequest(LocalDate nascimento) {
    }
}
