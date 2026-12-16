package br.edu.senac.portalutilitarios.controller;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import br.edu.senac.portalutilitarios.dto.ResultadoResponse;
import br.edu.senac.portalutilitarios.service.imc.ImcService;
import br.edu.senac.portalutilitarios.service.calculadora.CalculadoraService;
import br.edu.senac.portalutilitarios.service.temperatura.TemperaturaService;
import br.edu.senac.portalutilitarios.service.signos.SignosService;

@RestController
@RequestMapping("/api")
public class UtilitariosController {
  
   private final ImcService imcService;
   private final CalculadoraService calculadoraService;
   private final TemperaturaService temperaturaService;
   private final SignosService signosService;
   public UtilitariosController(ImcService imcService, CalculadoraService calculadoraService, TemperaturaService temperaturaService,SignosService signosService) {
     this.imcService = imcService;
     this.calculadoraService = calculadoraService;
     this.temperaturaService = temperaturaService;
     this.signosService = signosService;
   }
 @GetMapping("/imc")
 public ResultadoResponse calcularImc(@RequestParam double peso, @RequestParam double altura) {
   return imcService.calcular(peso, altura);
  }
  
 @GetMapping("/calculadora")
 public ResultadoResponse calcularOperacao(@RequestParam double num1,@RequestParam double num2, @RequestParam String operacao) {
    return calculadoraService.operar(num1, num2, operacao);
 }
  
 @GetMapping("/temperatura")
 public ResultadoResponse converterTemperatura(@RequestParam double valor,@RequestParam String origem,@RequestParam String destino) {
   return temperaturaService.converter(valor, origem, destino);
 }
  
 @GetMapping("/signos")
 public ResultadoResponse consultarSignos( @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate nascimento) {
   return signosService.descobrirSignos(nascimento);
 }
  
}
