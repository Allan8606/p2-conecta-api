package br.com.p2conecta.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PontoTuristicoRequest (
        @NotBlank(message = "O nome do ponto turístico é obrigatório.")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        String descricao,

        @NotBlank(message = "A localização do ponto turístico é obrigatória.")
        @Size(max = 200, message = "A localização deve ter no máximo 200 caracteres.")
        String localizacao
) {
}
