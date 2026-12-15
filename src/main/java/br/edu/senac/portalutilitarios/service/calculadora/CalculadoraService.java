package br.edu.senac.portalutilitarios.service.calculadora;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class CalculadoraService {
    public ResultadoResponse operar(double numero1, double numero2, String operacao) {
        if (!Double.isFinite(numero1) || !Double.isFinite(numero2)) {
            return erro("Informe dois números válidos.");
        }

        String simbolo;
        double resultado;
        String operacaoNormalizada = operacao == null ? "" : operacao.trim().toLowerCase(Locale.ROOT);

        switch (operacaoNormalizada) {
            case "somar" -> {
                simbolo = "+";
                resultado = numero1 + numero2;
            }
            case "subtrair" -> {
                simbolo = "-";
                resultado = numero1 - numero2;
            }
            case "multiplicar" -> {
                simbolo = "×";
                resultado = numero1 * numero2;
            }
            case "dividir" -> {
                if (numero2 == 0) {
                    return erro("Não é possível dividir por zero.");
                }
                simbolo = "÷";
                resultado = numero1 / numero2;
            }
            default -> {
                return erro("Selecione uma operação válida.");
            }
        }

        if (!Double.isFinite(resultado)) {
            return erro("O resultado está fora do intervalo numérico permitido.");
        }

        String valorFormatado = String.format(Locale.US, "%.2f", resultado);
        String detalhes = numero1 + " " + simbolo + " " + numero2;
        return new ResultadoResponse(true, "Resultado da calculadora", valorFormatado, detalhes, "success");
    }

    private ResultadoResponse erro(String detalhes) {
        return new ResultadoResponse(false, "Não foi possível calcular", "-", detalhes, "danger");
    }
}
