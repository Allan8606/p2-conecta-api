package br.com.p2conecta.repository;

import br.com.p2conecta.model.EmpreendedorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpreendedorRepository extends JpaRepository<EmpreendedorEntity, Long> {
}