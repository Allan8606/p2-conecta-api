package br.com.p2conecta.repository;

import br.com.p2conecta.model.AdministradorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministradorRepository extends JpaRepository<AdministradorEntity, Long> {
}