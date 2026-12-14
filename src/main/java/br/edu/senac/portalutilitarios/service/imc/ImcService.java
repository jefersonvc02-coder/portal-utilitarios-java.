package br.edu.senac.portalutilitarios.service.imc;

import org.springframework.stereotype.Service;

@Service
public class ImcService {
   public static void main(String[] args) {
        // Inicializa o leitor de entrada configurado para aceitar ponto decimal (ex: 1.80)
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== CALCULADORA DE IMC ===");

        // Solicita e lê o peso em quilogramas
        System.out.print("Digite seu peso (kg) [ex: 80.5]: ");
        double peso = sc.nextDouble();

        // Solicita e lê a altura em metros
        System.out.print("Digite sua altura (m) [ex: 1.75]: ");
        double altura = sc.nextDouble();

        // Valida se os valores informados são positivos
        if (peso <= 0 || altura <= 0) {
            System.out.println("\n[ERRO] Dados Inválidos: Peso e altura devem ser maiores que zero.");
            return; // Encerra a execução caso os dados sejam inválidos
        }

        // Calcula o Índice de Massa Corporal (peso dividido pela altura ao quadrado)
        double imc = peso / (altura * altura);
        String classificacao;

        // Define a faixa de classificação conforme a tabela padrão
        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc < 25.0) {
            classificacao = "Peso normal (Eutrófico)";
        } else if (imc < 30.0) {
            classificacao = "Sobrepeso";
        } else if (imc < 35.0) {
            classificacao = "Obesidade Grau I";
        } else if (imc < 40.0) {
            classificacao = "Obesidade Grau II";
        } else {
            classificacao = "Obesidade Grau III (Mórbida)";
        }

        // Exibe o resultado formatado com duas casas decimais
        System.out.println("\n--- RESULTADO ---");
        System.out.printf(Locale.US, "IMC: %.2f kg/m²%n", imc);
        System.out.println("Classificação: " + classificacao);
    }
}  /**
     * GRUPO 1 — IMC
     * Responsabilidade: implementar somente as regras de cálculo e classificação do IMC.
     * Não criar rotas HTTP nem manipular HTML/JavaScript nesta classe.
     *
     * Método de referência para implementação:
     * calcular(peso, altura) -> ResultadoResponse
     */

