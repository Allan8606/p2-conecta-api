package br.com.p2conecta.dto.response;

import lombok.Builder;

@Builder
public record AdministradorResponse(
        Long id,
        String nome,
        String email
) {
}
