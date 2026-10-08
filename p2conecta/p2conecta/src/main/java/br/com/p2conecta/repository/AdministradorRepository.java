package br.com.p2conecta.repository;

import br.com.p2conecta.model.AdministradorEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministradorRepository extends JpaRepository<AdministradorEntity, Long> {
    boolean existsByEmail(String email);
}