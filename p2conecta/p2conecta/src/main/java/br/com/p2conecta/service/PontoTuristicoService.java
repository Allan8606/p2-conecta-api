package br.com.p2conecta.service;

import br.com.p2conecta.dto.request.PontoTuristicoRequest;
import br.com.p2conecta.dto.response.PontoTuristicoResponse;
import br.com.p2conecta.exception.RecursoNaoEncontradoException;
import br.com.p2conecta.exception.RegraNegocioException;
import br.com.p2conecta.mapper.PontoTuristicoMapper;
import br.com.p2conecta.model.PontoTuristicoEntity;
import br.com.p2conecta.repository.PontoTuristicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PontoTuristicoService {

    private final PontoTuristicoRepository pontoTuristicoRepository;

    //Cadastrar
    public PontoTuristicoResponse cadastrar(PontoTuristicoRequest request){


        if (pontoTuristicoRepository.existsByNome(request.nome())) {
            throw new RegraNegocioException("Já existe um ponto turistico cadastrado com esse nome");
        }
        PontoTuristicoEntity entity = PontoTuristicoMapper.toEntity(request);

        PontoTuristicoEntity save = pontoTuristicoRepository.save(entity);
        return PontoTuristicoMapper.toResponse(save);
    }

    //Listar todos
    public List<PontoTuristicoResponse> listarTodos(){
        return pontoTuristicoRepository.findAll()
                .stream()
                .map(PontoTuristicoMapper::toResponse)
                .toList();
    }

    //Buscar por id
    public PontoTuristicoResponse buscarPorId(Long id){
        PontoTuristicoEntity entity = buscarPontoTuristico(id);
        return PontoTuristicoMapper.toResponse(entity);
    }

    //Editar
    public PontoTuristicoResponse editar(Long id, PontoTuristicoRequest request){

        PontoTuristicoEntity pontoTuristico = buscarPontoTuristico(id);

        if (pontoTuristicoRepository.existsByNomeAndIdNot(
                request.nome(), id)) {
            throw new RegraNegocioException(
                    "Já existe outro ponto turístico cadastrado com esse nome."
            );
        }

        pontoTuristico.setNome(request.nome());
        pontoTuristico.setDescricao(request.descricao());
        pontoTuristico.setLocalizacao(request.localizacao());
        pontoTuristico.setImagens(request.imagens() != null ? request.imagens() : new ArrayList<>());

        PontoTuristicoEntity save = pontoTuristicoRepository.save(pontoTuristico);


        return PontoTuristicoMapper.toResponse(save);
    }

    //Deletar
    public void deletar(Long id){
        PontoTuristicoEntity pontoTuristico = buscarPontoTuristico(id);
        pontoTuristicoRepository.delete(pontoTuristico);
    }




    //Método auxiliar para buscar por ID
    private PontoTuristicoEntity buscarPontoTuristico(Long id){
        PontoTuristicoEntity pontoTuristico = pontoTuristicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ponto turistico não localizado"));
        return pontoTuristico;
    }


}
