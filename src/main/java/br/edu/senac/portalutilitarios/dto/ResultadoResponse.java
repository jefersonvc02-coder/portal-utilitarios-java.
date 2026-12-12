package br.edu.senac.portalutilitarios.dto;

/**
 * Contrato padronizado de resposta entre Controller e interface JavaScript.
 * A equipe de integração deve manter estes campos estáveis.
 */
public record ResultadoResponse(
        boolean sucesso,
        String titulo,
        String valorPrincipal,
        String detalhes,
        String corBadge) {
}
