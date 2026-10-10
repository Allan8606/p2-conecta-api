package br.com.p2conecta.repository;

import br.com.p2conecta.model.PontoTuristicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PontoTuristicoRepository extends JpaRepository<PontoTuristicoEntity, Long> {
    boolean existsByNome( String nome);

    boolean existsByNomeAndIdNot(String nome, Long id);
}