package br.com.p2conecta.service;


import br.com.p2conecta.config.PasswordConfig;
import br.com.p2conecta.dto.request.EmpreendedorRequest;
import br.com.p2conecta.dto.response.EmpreendedorResponse;
import br.com.p2conecta.enuns.Role;
import br.com.p2conecta.exception.RecursoNaoEncontradoException;
import br.com.p2conecta.exception.RegraNegocioException;
import br.com.p2conecta.mapper.EmpreendedorMapper;
import br.com.p2conecta.model.EmpreendedorEntity;
import br.com.p2conecta.repository.EmpreendedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpreendedorService {

    private final EmpreendedorRepository empreendedorRepository;
    private final PasswordEncoder passwordEncoder;

    //Cadastrar
    public EmpreendedorResponse cadastrar(EmpreendedorRequest request){
        if (empreendedorRepository.existsByEmail(request.email())){
            throw new RegraNegocioException("Empreendedor já cadsatrado com esse e-mail.");
        }

        EmpreendedorEntity entity = EmpreendedorMapper.toEntity(request);
        entity.setSenha(passwordEncoder.encode(request.senha()));
        entity.setRole(Role.EMPREENDEDOR);

        EmpreendedorEntity save = empreendedorRepository.save(entity);
        return EmpreendedorMapper.toResponse(save);
    }

    //Listar todos
    public List<EmpreendedorResponse> listarTodos(){
        return empreendedorRepository.findAll()
                .stream()
                .map(EmpreendedorMapper::toResponse)
                .toList();
    }
    
    //Buscar Por ID
    public EmpreendedorResponse buscarPorId(Long id){
        EmpreendedorEntity empreendedorEntity = buscarEmpreendedor(id);
        return EmpreendedorMapper.toResponse(empreendedorEntity);
    }
    
    //Editar
    public EmpreendedorResponse editar(Long id, EmpreendedorRequest request){
        EmpreendedorEntity empreendedorEntity = buscarEmpreendedor(id);
        empreendedorEntity.setNome(request.nome());
        empreendedorEntity.setEmail(request.email());
        empreendedorEntity.setSenha(passwordEncoder.encode(request.senha()));

        EmpreendedorEntity save = empreendedorRepository.save(empreendedorEntity);
        return EmpreendedorMapper.toResponse(save);
    }

    //Deletar
    public void deletar(Long id){
        EmpreendedorEntity empreendedorEntity = buscarEmpreendedor(id);
        empreendedorRepository.delete(empreendedorEntity);
    }
    
    
    
    //Método auxiliar
    private EmpreendedorEntity buscarEmpreendedor(Long id){
        return empreendedorRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Empreendedor não localizado."));
    }


}
