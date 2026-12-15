package br.com.pferreira.cliente_service.dto;

import br.com.pferreira.cliente_service.model.Cliente;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author Pedro Ferreira
 */

public record ClienteResponse(
        UUID id,
        String nome,
        String cpf,
        String email,
        String telefone,
        LocalDateTime criadoEM
) {

  public static ClienteResponse fromEntity(Cliente cliente){
    return new ClienteResponse(
            cliente.getId(),
            cliente.getNome(),
            cliente.getCpf(),
            cliente.getEmail(),
            cliente.getTelefone(),
            cliente.getCriadoEm()
    );
  }
}
