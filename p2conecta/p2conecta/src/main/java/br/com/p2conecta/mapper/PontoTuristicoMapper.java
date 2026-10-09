package br.com.p2conecta.mapper;

import br.com.p2conecta.dto.request.PontoTuristicoRequest;
import br.com.p2conecta.dto.response.PontoTuristicoResponse;
import br.com.p2conecta.model.PontoTuristicoEntity;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;

@UtilityClass
public class PontoTuristicoMapper {

    public PontoTuristicoEntity toEntity(PontoTuristicoRequest request){
        return PontoTuristicoEntity.builder()
                .nome(request.nome())
                .descricao(request.descricao())
                .localizacao(request.localizacao())
                .imagens(request.imagens() != null
                        ? request.imagens()
                        : new ArrayList<>())
                .build();
    }

    public PontoTuristicoResponse toResponse(PontoTuristicoEntity entity){
        return PontoTuristicoResponse.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .localizacao(entity.getLocalizacao())
                .imagens(entity.getImagens())
                .build();
    }

}
