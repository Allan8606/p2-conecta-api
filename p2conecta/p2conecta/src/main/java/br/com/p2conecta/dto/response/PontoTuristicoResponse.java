package br.com.p2conecta.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record PontoTuristicoResponse(
        Long id,
        String nome,
        String descricao,
        String localizacao,
        List<String> imagens
) {
}
