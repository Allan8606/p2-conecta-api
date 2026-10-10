package br.com.p2conecta.service;

import br.com.p2conecta.dto.request.LoginRequest;
import br.com.p2conecta.dto.response.LoginResponse;
import br.com.p2conecta.enuns.Role;
import br.com.p2conecta.exception.RegraNegocioException;
import br.com.p2conecta.model.AdministradorEntity;
import br.com.p2conecta.model.EmpreendedorEntity;
import br.com.p2conecta.repository.AdministradorRepository;
import br.com.p2conecta.repository.EmpreendedorRepository;
import br.com.p2conecta.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AutenticacaoService {

    private final AdministradorRepository administradorRepository;
    private final EmpreendedorRepository empreendedorRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;


    private String buscarSenhaPorRole(Role role, String email) {

        return switch (role) {
            case ADMINISTRADOR -> administradorRepository.findByEmail(email)
                    .map(AdministradorEntity::getSenha)
                    .orElseThrow(() -> new RegraNegocioException(
                            "E-mail ou senha inválidos."
                    ));

            case EMPREENDEDOR -> empreendedorRepository.findByEmail(email)
                    .map(EmpreendedorEntity::getSenha)
                    .orElseThrow(() -> new RegraNegocioException(
                            "E-mail ou senha inválidos."
                    ));
        };
    }

    private void validarSenha(String senhaInformada, String senhaArmazenada) {
        if (!passwordEncoder.matches(senhaInformada, senhaArmazenada)) {
            throw new RegraNegocioException("E-mail ou senha inválidos.");
        }
    }

    public LoginResponse autenticar(LoginRequest request) {
        String senhaArmazenada = buscarSenhaPorRole(
                request.role(),
                request.email()
        );

        validarSenha(request.senha(), senhaArmazenada);

        String token = tokenService.gerarToken(
                request.email(),
                request.role()
        );

        return new LoginResponse(token, request.role().name());
    }

}