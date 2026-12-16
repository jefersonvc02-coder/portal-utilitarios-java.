package br.edu.senac.portalutilitarios.service.signos;

import java.time.LocalDate;
import org.springframework.stereotype.Service;
import br.edu.senac.portalutilitarios.dto.ResultadoResponse;

@Service
public class SignosService {
    public ResultadoResponse descobrirSignos(LocalDate dataNascimento) {
         if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
         return new ResultadoResponse(false, "Data Inválida", "-","Informe uma data de nascimento válida no passado.", "danger");
        }
        
        String signoOcidental = calcularOcidental(dataNascimento.getDayOfMonth(), dataNascimento.getMonthValue());
        String horoscopoChines = calcularChines(dataNascimento.getYear());
        String titulo = "Perfil Astrológico";
        String valorPrincipal = signoOcidental + " | " + horoscopoChines;
        String detalhes = String.format("Nascido em %02d/%02d/%d — Ocidental: %s |Chinês: %s", dataNascimento.getDayOfMonth(), dataNascimento.getMonthValue(),dataNascimento.getYear(), signoOcidental, horoscopoChines);
        return new ResultadoResponse(true, titulo, valorPrincipal, detalhes,"success");
 }
    
 private String calcularOcidental(int dia, int mes) {
     return switch (mes) {
         case 1 -> (dia <= 20) ? "Capricórnio ♑" : "Aquário ♒";
         case 2 -> (dia <= 18) ? "Aquário ♒" : "Peixes ♓";
         case 3 -> (dia <= 20) ? "Peixes ♓" : "Áries ♈";
         case 4 -> (dia <= 20) ? "Áries ♈" : "Touro ♉";
         case 5 -> (dia <= 20) ? "Touro ♉" : "Gêmeos ♊";
         case 6 -> (dia <= 20) ? "Gêmeos ♊" : "Câncer ♋";
         case 7 -> (dia <= 22) ? "Câncer ♋" : "Leão ♌";
         case 8 -> (dia <= 22) ? "Leão ♌" : "Virgem ♍";
         case 9 -> (dia <= 22) ? "Virgem ♍" : "Libra ♎";
         case 10 -> (dia <= 22) ? "Libra ♎" : "Escorpião ♏";
         case 11 -> (dia <= 21) ? "Escorpião ♏" : "Sagitário ♐";
         case 12 -> (dia <= 21) ? "Sagitário ♐" : "Capricórnio ♑";
         default -> "Desconhecido";
     };
 }

 private String calcularChines(int ano) {
     String[] animais = {
         "Macaco ��", "Galo ��", "Cão ��", "Porco ��",
         "Rato ��", "Boi ��", "Tigre ��", "Coelho ��",
         "Dragão ��", "Serpente ��", "Cavalo ��", "Cabra ��"
        };
     return animais[ano % 12];
    }
}
