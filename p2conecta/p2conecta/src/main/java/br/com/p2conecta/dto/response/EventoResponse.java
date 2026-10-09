package br.com.p2conecta.dto.response;

import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record EventoResponse(
        Long id,
        String nome,
        LocalDate data,
        String local,
        String descricao,
        AdministradorResponse administrador,
        List<String> imagens

) {
}
