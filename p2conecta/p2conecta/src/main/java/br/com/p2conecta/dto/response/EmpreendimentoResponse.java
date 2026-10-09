package br.com.p2conecta.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record EmpreendimentoResponse(
        Long id,
        String nome,
        String descricao,
        String endereco,
        String contato,
        EmpreendedorResponse empreendedor,
        List<String> imagens
) {
}
