package br.com.p2conecta.repository;

import br.com.p2conecta.model.EmpreendimentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmpreendimentoRepository extends JpaRepository<EmpreendimentoEntity, Long> {
    List<EmpreendimentoEntity> findByEmpreendedor_Id(Long empreendedorId);

    Optional<EmpreendimentoEntity> findByIdAndEmpreendedor_Id(
            Long id,
            Long empreendedorId
    );
}