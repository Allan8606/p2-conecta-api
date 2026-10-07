package br.com.p2conecta.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdministradorRequest(
        @NotBlank(message = "O nome é obrigatório.")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório.")
        @Email(message = "E-mail inválido.")
        @Size(max = 120, message = "O E-mail deve ter no máximo 120 caracteres.")
        String email,

        @NotBlank(message = "A senha é obrigatória.")
        @Size(max = 255, message = "A senha deve ter no máximo 255 caracteres.")
        String senha
) {

}
