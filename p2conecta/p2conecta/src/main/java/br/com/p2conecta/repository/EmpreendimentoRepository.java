package br.com.p2conecta.repository;

import br.com.p2conecta.model.EmpreendimentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpreendimentoRepository extends JpaRepository<EmpreendimentoEntity, Long> {
}