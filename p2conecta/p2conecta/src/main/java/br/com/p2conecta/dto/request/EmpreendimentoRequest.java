package br.com.p2conecta.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record EmpreendimentoRequest(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        String descricao,

        @Size(max =200, message = "O endereço deve ter no máximo 200 caracteres.")
        String endereco,

        @NotBlank(message = "O contato é obrigatório")
        @Size(max = 120, message = "O contato deve ter no máximo 120 caracteres.")
        String contato,

        @NotNull(message = "O empreendedor é obrigatório.")
        Long empreendedorId,

        List<String> imagens
) {
}
