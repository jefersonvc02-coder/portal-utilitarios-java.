package br.edu.senac.portalutilitarios.service.signos;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class SignosService {
    private static final String[] ANIMAIS_CHINESES = {
            "Macaco", "Galo", "Cão", "Porco", "Rato", "Boi",
            "Tigre", "Coelho", "Dragão", "Serpente", "Cavalo", "Cabra"
    };

    public ResultadoResponse descobrirSignos(LocalDate dataNascimento) {
        if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
            return new ResultadoResponse(false, "Data Inválida", "-", "Informe uma data de nascimento válida no passado.", "danger");
        }

        // A data recebida da tela gera os signos e volta para ela no DTO padronizado.
        String signoOcidental = calcularOcidental(dataNascimento.getDayOfMonth(), dataNascimento.getMonthValue());
        String horoscopoChines = calcularChines(dataNascimento.getYear());
        String valorPrincipal = signoOcidental + " | " + horoscopoChines;
        String detalhes = String.format(
                "Nascido em %02d/%02d/%d — Ocidental: %s | Chinês: %s",
                dataNascimento.getDayOfMonth(),
                dataNascimento.getMonthValue(),
                dataNascimento.getYear(),
                signoOcidental,
                horoscopoChines);
        return new ResultadoResponse(true, "Perfil Astrológico", valorPrincipal, detalhes, "success");
    }

    private String calcularOcidental(int dia, int mes) {
        return switch (mes) {
            case 1 -> dia <= 20 ? "Capricórnio" : "Aquário";
            case 2 -> dia <= 18 ? "Aquário" : "Peixes";
            case 3 -> dia <= 20 ? "Peixes" : "Áries";
            case 4 -> dia <= 20 ? "Áries" : "Touro";
            case 5 -> dia <= 20 ? "Touro" : "Gêmeos";
            case 6 -> dia <= 20 ? "Gêmeos" : "Câncer";
            case 7 -> dia <= 22 ? "Câncer" : "Leão";
            case 8 -> dia <= 22 ? "Leão" : "Virgem";
            case 9 -> dia <= 22 ? "Virgem" : "Libra";
            case 10 -> dia <= 22 ? "Libra" : "Escorpião";
            case 11 -> dia <= 21 ? "Escorpião" : "Sagitário";
            case 12 -> dia <= 21 ? "Sagitário" : "Capricórnio";
            default -> "Desconhecido";
        };
    }

    private String calcularChines(int ano) {
        // O ciclo usa o ano civil como aproximação, sem considerar a data do Ano-Novo lunar.
        return ANIMAIS_CHINESES[Math.floorMod(ano, ANIMAIS_CHINESES.length)];
    }
}
