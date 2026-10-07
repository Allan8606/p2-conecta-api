package br.com.p2conecta.dto.response;

import lombok.Builder;

@Builder
public record PontoTuristicoResponse(
        Long id,
        String nome,
        String descricao,
        String localizacao
) {
}
