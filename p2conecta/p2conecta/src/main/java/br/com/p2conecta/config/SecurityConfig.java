package br.com.p2conecta.config;

import br.com.p2conecta.security.AutenticacaoFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final AutenticacaoFilter autenticacaoFilter;

    // Erro: usuário não autenticado
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return (request, response, exception) -> {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            response.getWriter().write("""
                {
                    "status": 401,
                    "erro": "Não autenticado",
                    "mensagens": [
                        "Você precisa realizar login ou informar um token válido."
                    ]
                }
                """);
        };
    }

    // Erro: usuário autenticado, mas sem permissão
    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return (request, response, exception) -> {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            response.getWriter().write("""
                {
                    "status": 403,
                    "erro": "Acesso negado",
                    "mensagens": [
                        "Você não tem permissão para realizar esta operação."
                    ]
                }
                """);
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        return http
                .csrf(AbstractHttpConfigurer::disable)

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // Tratamento de erros do Spring Security
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(authenticationEntryPoint())
                        .accessDeniedHandler(accessDeniedHandler())
                )

                .authorizeHttpRequests(auth -> auth

                        // Login e cadastro inicial de administrador
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/login",
                                "/api/administradores"
                        ).permitAll()

                        // Empreendedores: somente administrador
                        .requestMatchers(
                                "/api/empreendedores",
                                "/api/empreendedores/**"
                        ).hasRole("ADMINISTRADOR")

                        // Empreendimentos: cadastro
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api-empreendimentos",
                                "/api-empreendimentos/**"
                        ).hasAnyRole("ADMINISTRADOR", "EMPREENDEDOR")

                        // Empreendimentos: consulta
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api-empreendimentos",
                                "/api-empreendimentos/**"
                        ).hasAnyRole("ADMINISTRADOR", "EMPREENDEDOR")

                        // Empreendimentos: edição
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api-empreendimentos",
                                "/api-empreendimentos/**"
                        ).hasAnyRole("ADMINISTRADOR", "EMPREENDEDOR")

                        // Empreendimentos: exclusão somente administrador
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api-empreendimentos",
                                "/api-empreendimentos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Eventos: somente administrador cadastra
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/eventos",
                                "/api/eventos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Eventos: somente administrador edita
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/eventos",
                                "/api/eventos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Eventos: somente administrador exclui
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/eventos",
                                "/api/eventos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Pontos turísticos: somente administrador consulta
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/pontos-turisticos",
                                "/api/pontos-turisticos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Pontos turísticos: somente administrador cadastra
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/pontos-turisticos",
                                "/api/pontos-turisticos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Pontos turísticos: somente administrador edita
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/pontos-turisticos",
                                "/api/pontos-turisticos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Pontos turísticos: somente administrador exclui
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/pontos-turisticos",
                                "/api/pontos-turisticos/**"
                        ).hasRole("ADMINISTRADOR")

                        // Demais rotas exigem autenticação
                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        autenticacaoFilter,
                        UsernamePasswordAuthenticationFilter.class
                )

                .build();
    }
}