package br.com.p2conecta.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EmpreendedorRequest(
        @NotBlank(message = "O nome é obrigatório.")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        @Email(message = "E-mail inválido")
        @NotBlank(message = "O e-mail é obrigatório.")
        @Size(max = 120, message = "O e-mail deve ter no máximo 120 caracteres.")
        String email,

        @NotBlank(message = "A senha é obrigatória.")
        @Size(max = 255, message = "A deve ter no máximo 255 caracteres.")
        String senha
) {
}
