package br.com.p2conecta.service;


import br.com.p2conecta.dto.request.EmpreendimentoRequest;
import br.com.p2conecta.dto.response.EmpreendimentoResponse;
import br.com.p2conecta.exception.RecursoNaoEncontradoException;
import br.com.p2conecta.exception.RegraNegocioException;
import br.com.p2conecta.mapper.EmpreendimentoMapper;
import br.com.p2conecta.model.EmpreendedorEntity;
import br.com.p2conecta.model.EmpreendimentoEntity;
import br.com.p2conecta.repository.EmpreendedorRepository;
import br.com.p2conecta.repository.EmpreendimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpreendimentoService {

    private final EmpreendimentoRepository empreendimentoRepository;
    private final EmpreendedorRepository empreendedorRepository;

    // CADASTRAR
    public EmpreendimentoResponse cadastrar(EmpreendimentoRequest request) {
        Authentication autenticacao = obterAutenticacao();

        EmpreendedorEntity empreendedor;

        if (autenticacao.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))) {

            // Administrador pode cadastrar para qualquer empreendedor
            empreendedor = buscarEmpreendedor(request.empreendedorId());

        } else {
            // Empreendedor só pode cadastrar para si mesmo
            empreendedor = buscarEmpreendedorAutenticado();

            if (!empreendedor.getId().equals(request.empreendedorId())) {
                throw new RegraNegocioException(
                        "Você só pode cadastrar empreendimentos para si mesmo."
                );
            }
        }

        EmpreendimentoEntity empreendimento =
                EmpreendimentoMapper.toEntity(empreendedor, request);

        EmpreendimentoEntity salvo = empreendimentoRepository.save(empreendimento);

        return EmpreendimentoMapper.toResponse(salvo);
    }

    // LISTAR TODOS
    public List<EmpreendimentoResponse> listarTodos() {
        Authentication autenticacao = obterAutenticacao();

        if (autenticacao.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"))) {

            return empreendimentoRepository.findAll()
                    .stream()
                    .map(EmpreendimentoMapper::toResponse)
                    .toList();
        }

        EmpreendedorEntity empreendedor = buscarEmpreendedorAutenticado();

        return empreendimentoRepository
                .findByEmpreendedor_Id(empreendedor.getId())
                .stream()
                .map(EmpreendimentoMapper::toResponse)
                .toList();
    }

    // BUSCAR POR ID
    public EmpreendimentoResponse buscarPorId(Long id) {
        EmpreendimentoEntity empreendimento;

        if (ehAdministrador()) {
            empreendimento = buscarEmpreendimento(id);
        } else {
            EmpreendedorEntity empreendedor = buscarEmpreendedorAutenticado();

            empreendimento = empreendimentoRepository
                    .findByIdAndEmpreendedor_Id(id, empreendedor.getId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException(
                            "Empreendimento não encontrado."
                    ));
        }

        return EmpreendimentoMapper.toResponse(empreendimento);
    }

    // EDITAR
    public EmpreendimentoResponse editar(Long id, EmpreendimentoRequest request) {
        EmpreendimentoEntity empreendimento;

        if (ehAdministrador()) {
            empreendimento = buscarEmpreendimento(id);

            // Administrador pode alterar o empreendedor associado
            EmpreendedorEntity empreendedor =
                    buscarEmpreendedor(request.empreendedorId());

            empreendimento.setEmpreendedor(empreendedor);

        } else {
            EmpreendedorEntity empreendedorAutenticado =
                    buscarEmpreendedorAutenticado();

            empreendimento = empreendimentoRepository
                    .findByIdAndEmpreendedor_Id(id, empreendedorAutenticado.getId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException(
                            "Empreendimento não encontrado."
                    ));

            // O empreendedor não pode transferir o empreendimento
            if (!empreendedorAutenticado.getId().equals(request.empreendedorId())) {
                throw new RegraNegocioException(
                        "Você não pode transferir este empreendimento para outro empreendedor."
                );
            }
        }

        empreendimento.setNome(request.nome());
        empreendimento.setDescricao(request.descricao());
        empreendimento.setEndereco(request.endereco());
        empreendimento.setContato(request.contato());
        empreendimento.setImagens(
                request.imagens() != null
                        ? request.imagens()
                        : new ArrayList<>()
        );

        EmpreendimentoEntity salvo = empreendimentoRepository.save(empreendimento);

        return EmpreendimentoMapper.toResponse(salvo);
    }

    // DELETAR
    public void deletar(Long id) {
        EmpreendimentoEntity empreendimento = buscarEmpreendimento(id);
        empreendimentoRepository.delete(empreendimento);
    }

    // MÉTODOS AUXILIARES

    private Authentication obterAutenticacao() {
        Authentication autenticacao =
                SecurityContextHolder.getContext().getAuthentication();

        if (autenticacao == null || !autenticacao.isAuthenticated()
                || autenticacao.getPrincipal().equals("anonymousUser")) {
            throw new RegraNegocioException("Usuário não autenticado.");
        }

        return autenticacao;
    }

    private boolean ehAdministrador() {
        return obterAutenticacao().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"));
    }

    private EmpreendedorEntity buscarEmpreendedorAutenticado() {
        String email = obterAutenticacao().getName();

        return empreendedorRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Empreendedor não encontrado."
                ));
    }

    private EmpreendimentoEntity buscarEmpreendimento(Long id) {
        return empreendimentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Empreendimento não encontrado."
                ));
    }

    private EmpreendedorEntity buscarEmpreendedor(Long id) {
        return empreendedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Empreendedor não encontrado."
                ));
    }
}