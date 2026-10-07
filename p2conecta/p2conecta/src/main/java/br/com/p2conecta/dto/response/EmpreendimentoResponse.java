package br.com.p2conecta.dto.response;

import lombok.Builder;

@Builder
public record EmpreendimentoResponse(
        Long id,
        String nome,
        String descricao,
        String endereco,
        String contato,
        EmpreendedorResponse empreendedor
) {
}
