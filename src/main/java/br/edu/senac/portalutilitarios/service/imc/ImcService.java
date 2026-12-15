package br.edu.senac.portalutilitarios.service.imc;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ImcService {
    public ResultadoResponse calcular(double peso, double altura) {
        if (!Double.isFinite(peso) || !Double.isFinite(altura) || peso <= 0 || altura <= 0) {
            return new ResultadoResponse(false, "Dados Inválidos", "-", "Peso e altura devem ser números finitos maiores que zero.", "danger");
        }

        double imc = peso / (altura * altura);
        if (!Double.isFinite(imc)) {
            return new ResultadoResponse(false, "Dados Inválidos", "-", "Não foi possível calcular o IMC com esses valores.", "danger");
        }

        String classificacao;
        String cor;

        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
            cor = "info";
        } else if (imc < 25.0) {
            classificacao = "Peso normal (Eutrófico)";
            cor = "success";
        } else if (imc < 30.0) {
            classificacao = "Sobrepeso";
            cor = "warning";
        } else if (imc < 35.0) {
            classificacao = "Obesidade Grau I";
            cor = "danger";
        } else if (imc < 40.0) {
            classificacao = "Obesidade Grau II";
            cor = "danger";
        } else {
            classificacao = "Obesidade Grau III (Mórbida)";
            cor = "dark";
        }

        String valorFormatado = String.format(Locale.US, "%.2f kg/m²", imc);
        return new ResultadoResponse(true, "Índice de Massa Corporal", valorFormatado, classificacao, cor);
    }
}
