package br.com.p2conecta.service;

import br.com.p2conecta.dto.request.EventoRequest;
import br.com.p2conecta.dto.response.EventoResponse;
import br.com.p2conecta.mapper.EventoMapper;
import br.com.p2conecta.model.AdministradorEntity;
import br.com.p2conecta.model.EventoEntity;
import br.com.p2conecta.repository.AdministradorRepository;
import br.com.p2conecta.repository.EventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository eventoRepository;
    private final AdministradorRepository administradorRepository;

    //Cadastrar
    public EventoResponse cadastrar(EventoRequest request){
        AdministradorEntity administrador = buscarAdministradorPorId(request.administradorId());

        if (eventoRepository.existsByNome(request.nome())) {
            throw new RuntimeException("Já existe um evento cadastrado com esse nome");
        }
        EventoEntity entity = EventoMapper.toEntity(administrador, request);

        EventoEntity save = eventoRepository.save(entity);
        return EventoMapper.toResponse(save);
    }

    //Listar todos
    public List<EventoResponse> listarTodos(){
        return eventoRepository.findAll()
                .stream()
                .map(EventoMapper::toResponse)
                .toList();
    }

    //Buscar por id
    public EventoResponse buscarPorId(Long id){
        EventoEntity eventoEntity = buscarEvento(id);
        return EventoMapper.toResponse(eventoEntity);
    }

    //Editar
    public EventoResponse editar(Long id, EventoRequest request){
        AdministradorEntity administrador = buscarAdministradorPorId(request.administradorId());
        EventoEntity evento = buscarEvento(id);

        evento.setNome(request.nome());
        evento.setData(request.data());
        evento.setLocal(request.local());
        evento.setDescricao(request.descricao());
        evento.setAdministrador(administrador);

        EventoEntity save = eventoRepository.save(evento);


        return EventoMapper.toResponse(save);
    }

    //Deletar
    public void deletar(Long id){
        EventoEntity eventoEntity = buscarEvento(id);
        eventoRepository.delete(eventoEntity);
    }




    //Método auxiliar para buscar por ID
    private AdministradorEntity buscarAdministradorPorId(Long id){
        AdministradorEntity administradorEntity = administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador não localizado"));
        return administradorEntity;
    }

    private EventoEntity buscarEvento(Long id){
        EventoEntity eventorEntity = eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não localizado"));
        return eventorEntity;
    }

}
