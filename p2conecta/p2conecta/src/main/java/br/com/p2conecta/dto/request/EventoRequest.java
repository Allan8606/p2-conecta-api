package br.com.p2conecta.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record EventoRequest(
        @NotBlank(message = "O nome é obrigatório.")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        @NotNull(message = "A data do evento é obrigatória.")
        @Future(message = "A data do evento deve ser no futuro.")
        LocalDate data,

        @NotBlank(message = "O local é obrigatório.")
        @Size(max = 150, message = "O local deve ter no máximo 150 caracteres.")
        String local,

        String descricao,

        @NotNull(message = "O administrador do evento é obrigatório.")
        Long administradorId,

        List<String> imagens

) {
}
