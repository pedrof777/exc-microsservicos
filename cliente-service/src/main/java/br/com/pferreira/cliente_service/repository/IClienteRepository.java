package br.com.pferreira.cliente_service.repository;

import br.com.pferreira.cliente_service.model.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Pedro Ferreira
 */

public interface IClienteRepository extends JpaRepository<Cliente, UUID> {

  boolean existsByCpf(String cpf);
  boolean existsByEmail(String email);
  Optional<Cliente> findByIdAndAtivoTrue(UUID id);
  Page<Cliente> findAllByAtivoTrue(Pageable pageable);
}
