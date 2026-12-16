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

As telas de Calculadora e IMC enviam JSON pelos endpoints `POST /api/calculadora/operar`
e `POST /api/imc/calcular`. Temperatura e Signos usam `POST /api/temperatura/converter`
e `POST /api/signos/consultar`. Esses endpoints retornam o contrato `ResultadoResponse`;
os endpoints GET existentes em `/api/temperatura` e `/api/signos` são mantidos.

## Importar no Eclipse
File > Import > Maven > Existing Maven Projects > selecionar esta pasta > Finish.
Java 21 necessário. Executar `PortalUtilitariosApplication` como Spring Boot App.
URL local: http://localhost:8080

**Atenção:** o horóscopo chinês usa o ano civil como aproximação e não considera a data do Ano-Novo lunar.

Consulte `documentacao/` para os dois guias de trabalho.
