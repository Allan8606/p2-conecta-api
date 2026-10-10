package br.com.p2conecta.mapper;

import br.com.p2conecta.dto.request.EmpreendimentoRequest;
import br.com.p2conecta.dto.response.EmpreendimentoResponse;
import br.com.p2conecta.model.EmpreendedorEntity;
import br.com.p2conecta.model.EmpreendimentoEntity;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;

@UtilityClass
public class EmpreendimentoMapper {

    public EmpreendimentoEntity toEntity(EmpreendedorEntity empreendedor, EmpreendimentoRequest request){

        return EmpreendimentoEntity
                .builder()
                .nome(request.nome())
                .descricao(request.descricao())
                .endereco(request.endereco())
                .contato(request.contato())
                .empreendedor(empreendedor)
                .imagens(request.imagens() != null ? request.imagens() : new ArrayList<>())
                .build();
    }

    public EmpreendimentoResponse toResponse(EmpreendimentoEntity entity){
        return EmpreendimentoResponse
                .builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .endereco(entity.getEndereco())
                .contato(entity.getContato())
                .empreendedor(EmpreendedorMapper.toResponse(entity.getEmpreendedor()))
                .imagens(entity.getImagens())
                .build();
    }
}
