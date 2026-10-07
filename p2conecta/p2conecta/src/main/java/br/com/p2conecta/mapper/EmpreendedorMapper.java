package br.com.p2conecta.mapper;

import br.com.p2conecta.dto.request.EmpreendedorRequest;
import br.com.p2conecta.dto.response.EmpreendedorResponse;
import br.com.p2conecta.model.EmpreendedorEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class EmpreendedorMapper {

    public EmpreendedorEntity toEntity(EmpreendedorRequest request){
        return EmpreendedorEntity.builder()
                .nome(request.nome())
                .email(request.email())
                .senha(request.senha())
                .build();
    }

    public EmpreendedorResponse toResponse(EmpreendedorEntity entity){
        return EmpreendedorResponse
                .builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .email(entity.getEmail())
                .build();
    }
}



