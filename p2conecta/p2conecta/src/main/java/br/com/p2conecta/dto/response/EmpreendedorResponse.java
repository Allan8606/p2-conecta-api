package br.com.p2conecta.dto.response;

import lombok.Builder;

@Builder
public record EmpreendedorResponse(
        Long id,
        String nome,
        String email
) {
}
