package br.com.p2conecta.service;


import br.com.p2conecta.dto.request.EmpreendimentoRequest;
import br.com.p2conecta.dto.response.EmpreendimentoResponse;
import br.com.p2conecta.exception.RecursoNaoEncontradoException;
import br.com.p2conecta.mapper.EmpreendimentoMapper;
import br.com.p2conecta.model.EmpreendedorEntity;
import br.com.p2conecta.model.EmpreendimentoEntity;
import br.com.p2conecta.repository.EmpreendedorRepository;
import br.com.p2conecta.repository.EmpreendimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpreendimentoService {

    private final EmpreendimentoRepository empreendimentoRepository;
    private final EmpreendedorRepository empreendedorRepository;

    //CADASTRAR
    public EmpreendimentoResponse cadastrar (EmpreendimentoRequest request){
        EmpreendedorEntity empreendedor = buscarEmpreendedor(request.empreendedorId());

        EmpreendimentoEntity empreendimento = EmpreendimentoMapper.toEntity(empreendedor, request);
        EmpreendimentoEntity save = empreendimentoRepository.save(empreendimento);
        return EmpreendimentoMapper.toResponse(save);
    }

    //Listar todos
    public List<EmpreendimentoResponse> listarTodos(){
        return empreendimentoRepository.findAll()
                .stream()
                .map(EmpreendimentoMapper::toResponse)
                .toList();
    }

    //Buscar por ID
    public EmpreendimentoResponse buscarPorId(Long id){
        EmpreendimentoEntity empreendimento = buscarEmpreendimento(id);
        return EmpreendimentoMapper.toResponse(empreendimento);
    }

    //Editar
    public EmpreendimentoResponse editar (Long id, EmpreendimentoRequest request){
        EmpreendimentoEntity empreendimento = buscarEmpreendimento(id);
        EmpreendedorEntity empreendedor = buscarEmpreendedor(request.empreendedorId());

        empreendimento.setNome(request.nome());
        empreendimento.setDescricao(request.descricao());
        empreendimento.setEndereco(request.endereco());
        empreendimento.setContato(request.contato());
        empreendimento.setEmpreendedor(empreendedor);
        empreendimento.setImagens(
                request.imagens() != null
                        ? request.imagens()
                        : new ArrayList<>()
        );

        EmpreendimentoEntity empreendimentoSalvo = empreendimentoRepository.save(empreendimento);
        return EmpreendimentoMapper.toResponse(empreendimentoSalvo);
    }

    //Deletar
    public void deletar(Long id){
        EmpreendimentoEntity empreendimento = buscarEmpreendimento(id);
        empreendimentoRepository.delete(empreendimento);
    }




    //Métodos auxiliares
    private EmpreendimentoEntity buscarEmpreendimento(Long id) {
        return empreendimentoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Empreendimento não encontrado."));
    }

    private EmpreendedorEntity buscarEmpreendedor(Long id) {
        return empreendedorRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Empreendedor não encontrado"));
    }
}
