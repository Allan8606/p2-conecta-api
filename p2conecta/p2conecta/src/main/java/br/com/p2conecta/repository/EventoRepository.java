package br.com.p2conecta.repository;

import br.com.p2conecta.model.EventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<EventoEntity, Long> {
    boolean existsByNome( String nome);

    boolean existsByNomeAndIdNot(String nome, Long id);
}