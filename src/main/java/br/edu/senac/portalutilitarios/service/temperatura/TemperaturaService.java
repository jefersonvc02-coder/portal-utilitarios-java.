package br.edu.senac.portalutilitarios.service.temperatura;

import org.springframework.stereotype.Service;
import br.edu.senac.portalutilitarios.dto.ResultadoResponse;

@Service
public class TemperaturaService {
    public ResultadoResponse converter(double valor, String origem, String destino) {
         if (origem.equalsIgnoreCase(destino)) {
             return new ResultadoResponse(true, "Mesma Escala", String.format("%.2f° %s", valor, destino.toUpperCase()), "Nenhuma conversão necessária.", "secondary");
         }
 // Etapa 1: Normalizar entrada para Celsius
         double emCelsius = switch (origem.toUpperCase()) {
             case "C" -> valor;
             case "F" -> (valor - 32) * 5.0 / 9.0;
             case "K" -> valor - 273.15;
             default -> throw new IllegalArgumentException("Escala de origem inválida");
         };
 // Etapa 2: Converter de Celsius para a escala de destino
         double resultadoFinal = switch (destino.toUpperCase()) {
             case "C" -> emCelsius;
             case "F" -> (emCelsius * 9.0 / 5.0) + 32;
             case "K" -> emCelsius + 273.15;
             default -> throw new IllegalArgumentException("Escala de destino inválida");
         };
         String unidade = destino.equalsIgnoreCase("K") ? " K" : "° " +destino.toUpperCase();
         String valorFormatado = String.format("%.2f%s", resultadoFinal, unidade);
         String detalhes = String.format("Convertido de %.2f (%s) para %s", valor,origem.toUpperCase(), destino.toUpperCase());
        return new ResultadoResponse(true, "Temperatura Convertida", valorFormatado, detalhes, "info");
 }
}

