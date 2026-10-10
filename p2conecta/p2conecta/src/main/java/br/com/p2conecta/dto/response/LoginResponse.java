package br.com.p2conecta.dto.response;

public record LoginResponse(
        String token,
        String tipo
) {}