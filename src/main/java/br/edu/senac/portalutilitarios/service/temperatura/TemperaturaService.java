package br.edu.senac.portalutilitarios.service.temperatura;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class TemperaturaService {
    public ResultadoResponse converter(double valor, String origem, String destino) {
        if (!Double.isFinite(valor)) {
            return erro("Informe uma temperatura válida.");
        }

        String escalaOrigem = normalizarEscala(origem);
        String escalaDestino = normalizarEscala(destino);
        if (escalaOrigem.isEmpty() || escalaDestino.isEmpty()) {
            return erro("Selecione Celsius, Fahrenheit ou Kelvin.");
        }
        if (abaixoDoZeroAbsoluto(valor, escalaOrigem)) {
            return erro("A temperatura não pode ser inferior ao zero absoluto.");
        }

        // Converte primeiro para Celsius para manter uma única regra entre as escalas.
        double emCelsius = switch (escalaOrigem) {
            case "C" -> valor;
            case "F" -> (valor - 32) * 5.0 / 9.0;
            case "K" -> valor - 273.15;
            default -> throw new IllegalStateException("Escala validada sem conversão.");
        };

        double resultado = switch (escalaDestino) {
            case "C" -> emCelsius;
            case "F" -> emCelsius * 9.0 / 5.0 + 32;
            case "K" -> Math.max(0, emCelsius + 273.15);
            default -> throw new IllegalStateException("Escala validada sem conversão.");
        };
        if (!Double.isFinite(resultado)) {
            return erro("O resultado está fora do intervalo numérico permitido.");
        }

        String unidade = escalaDestino.equals("K") ? " K" : "° " + escalaDestino;
        String valorFormatado = String.format(Locale.US, "%.2f%s", resultado, unidade);
        String detalhes = String.format(Locale.US, "Convertido de %.2f (%s) para %s", valor, escalaOrigem, escalaDestino);
        return new ResultadoResponse(true, "Temperatura Convertida", valorFormatado, detalhes, "info");
    }

    private String normalizarEscala(String escala) {
        if (escala == null) {
            return "";
        }
        String normalizada = escala.trim().toUpperCase(Locale.ROOT);
        return switch (normalizada) {
            case "C", "F", "K" -> normalizada;
            default -> "";
        };
    }

    private boolean abaixoDoZeroAbsoluto(double valor, String escala) {
        return switch (escala) {
            case "C" -> valor < -273.15;
            case "F" -> valor < -459.67;
            case "K" -> valor < 0;
            default -> true;
        };
    }

    private ResultadoResponse erro(String detalhes) {
        return new ResultadoResponse(false, "Dados Inválidos", "-", detalhes, "danger");
    }
}
