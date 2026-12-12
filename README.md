# Portal de Utilitários SENAC — Estrutura para trabalho em grupos

Este pacote é um **esqueleto Maven de trabalho colaborativo**. As classes de processamento estão intencionalmente sem implementação. Cada grupo deve implementar somente sua regra de negócio no Service designado.

## Grupos
1. IMC: `service/imc/ImcService.java`
2. Calculadora: `service/calculadora/CalculadoraService.java`
3. Temperaturas: `service/temperatura/TemperaturaService.java`
4. Signos: `service/signos/SignosService.java`

## Integração
A equipe de integração será responsável por:
- Controllers REST em `controller/<modulo>/`;
- contrato DTO compartilhado em `dto/ResultadoResponse.java`;
- páginas e JavaScript em `src/main/resources/static/`;
- comunicação Fetch API e validação de respostas/erros.

## Importar no Eclipse
File > Import > Maven > Existing Maven Projects > selecionar esta pasta > Finish.
Java 21 necessário. Executar `PortalUtilitariosApplication` como Spring Boot App.
URL local: http://localhost:8080

**Atenção:** as telas são pontos de partida, não estão funcionais ainda. Os controllers também são marcadores de integração. O projeto compila, mas as rotinas só funcionarão após a implementação dos grupos e da equipe de integração.

Consulte `documentacao/` para os dois guias de trabalho.
