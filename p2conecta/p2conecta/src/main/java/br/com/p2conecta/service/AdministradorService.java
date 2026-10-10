package br.com.p2conecta.service;

import br.com.p2conecta.dto.request.AdministradorRequest;
import br.com.p2conecta.dto.response.AdministradorResponse;
import br.com.p2conecta.exception.RecursoNaoEncontradoException;
import br.com.p2conecta.exception.RegraNegocioException;
import br.com.p2conecta.mapper.AdministradorMapper;
import br.com.p2conecta.model.AdministradorEntity;
import br.com.p2conecta.repository.AdministradorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdministradorService {

    private final AdministradorRepository administradorRepository;

    //Cadastrar
    public AdministradorResponse cadastrar(AdministradorRequest request){
        if (administradorRepository.existsByEmail(request.email())){
            throw new RegraNegocioException("Já existe um administrador cadastrado com esse e-mail");
        }
        AdministradorEntity entity = AdministradorMapper.toEntity(request);
        AdministradorEntity save = administradorRepository.save(entity);
        return AdministradorMapper.toResponse(save);
    }

    //Listar todos
    public List<AdministradorResponse> listarTodos(){
        return administradorRepository.findAll()
                .stream()
                .map(adminitrador -> AdministradorMapper.toResponse(adminitrador))
                .toList();
    }

    //Buscar por id
    public AdministradorResponse buscarPorId(Long id){
        AdministradorEntity administradorEntity = buscarAdministradorPorId(id);
        return AdministradorMapper.toResponse(administradorEntity);
    }

    //Editar
    public AdministradorResponse editar(Long id, AdministradorRequest request){
        AdministradorEntity administradorEncontrado = buscarAdministradorPorId(id);
        administradorEncontrado.setNome(request.nome());
        administradorEncontrado.setEmail(request.email());
        administradorEncontrado.setSenha(request.senha());
        AdministradorEntity save = administradorRepository.save(administradorEncontrado);

        return AdministradorMapper.toResponse(save);
    }

    //Deletar
    public void deletar(Long id){
        AdministradorEntity administradorEntity = buscarAdministradorPorId(id);
        administradorRepository.delete(administradorEntity);
    }




    //Método auxiliar para buscar por ID
    private AdministradorEntity buscarAdministradorPorId(Long id){
        AdministradorEntity administradorEntity = administradorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Administrador não localizado"));
        return administradorEntity;
    }

}
