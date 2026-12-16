# PORTAL UTILITÁRIO — ACESSO MULTIMÁQUINAS (REDE)

## Objetivo
Rodar o Portal Utilitário em uma máquina e acessar por outras na mesma rede, usando a porta 8080.

## 1. Configuração (já no projeto)
`src/main/resources/application.properties`
```properties
server.port=8080
server.address=0.0.0.0
```

## 2. Descobrir o IP da máquina servidor
- Windows (CMD): `ipconfig`
- Linux: `hostname -I`

Use o IP da rede local (ex.: `192.168.x.x`). O IP pode mudar (IP livre/DHCP), então confira antes de usar.

## 3. Rodar (VS Code)
Na pasta do projeto:
```bash
mvn spring-boot:run
```
Aguarde: `Started PortalUtilitariosApplication`

## 4. Acessar
- Na máquina que está rodando o projeto (servidor): `http://localhost:8080`
- Nas outras máquinas (mesma rede): `http://IP-DA-MAQUINA:8080` (ex.: `http://192.168.x.x:8080`)

## 5. Observações
- Todas as máquinas na mesma rede/Wi‑Fi.
- Servidor ligado e app rodando.
- Porta 8080 liberada no firewall.
