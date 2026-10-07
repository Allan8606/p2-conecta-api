package br.com.p2conecta.mapper;

import br.com.p2conecta.dto.request.AdministradorRequest;
import br.com.p2conecta.dto.response.AdministradorResponse;
import br.com.p2conecta.model.AdministradorEntity;
import lombok.experimental.UtilityClass;
import org.springframework.stereotype.Component;

@UtilityClass
public class AdministradorMapper {

    public AdministradorEntity toEntity(AdministradorRequest request){
        return AdministradorEntity
                .builder()
                .nome(request.nome())
                .email(request.email())
                .senha(request.senha())
                .build();
    }

    public AdministradorResponse toResponse(AdministradorEntity entity){

        return AdministradorResponse
                .builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .email(entity.getEmail())
                .build();
    }

}
