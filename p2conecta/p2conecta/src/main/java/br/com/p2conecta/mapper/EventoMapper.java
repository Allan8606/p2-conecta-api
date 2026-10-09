package br.com.p2conecta.mapper;

import br.com.p2conecta.dto.request.EventoRequest;
import br.com.p2conecta.dto.response.EventoResponse;
import br.com.p2conecta.model.AdministradorEntity;
import br.com.p2conecta.model.EventoEntity;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;

@UtilityClass
public class EventoMapper {
    public EventoEntity toEntity(AdministradorEntity administrador, EventoRequest request){
        return EventoEntity.builder()
                .nome(request.nome())
                .data(request.data())
                .local(request.local())
                .descricao(request.descricao())
                .administrador(administrador)
                .imagens(request.imagens() != null ? request.imagens() : new ArrayList<>())
                .build();
    }

    public EventoResponse toResponse(EventoEntity entity){
        return EventoResponse
                .builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .data(entity.getData())
                .local(entity.getLocal())
                .descricao(entity.getDescricao())
                .administrador(AdministradorMapper.toResponse(entity.getAdministrador()))
                .imagens(entity.getImagens())
                .build();
    }
}
