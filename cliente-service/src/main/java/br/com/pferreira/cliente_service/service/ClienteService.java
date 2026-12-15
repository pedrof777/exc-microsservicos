package br.com.pferreira.cliente_service.service;

import br.com.pferreira.cliente_service.dto.ClienteRequest;
import br.com.pferreira.cliente_service.dto.ClienteResponse;
import br.com.pferreira.cliente_service.exception.RecursoNaoEncontradoException;
import br.com.pferreira.cliente_service.exception.RegraNegocioException;
import br.com.pferreira.cliente_service.model.Cliente;
import br.com.pferreira.cliente_service.repository.IClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * @author Pedro Ferreira
 */

@Service
@RequiredArgsConstructor
public class ClienteService {

  private final IClienteRepository clienteRepository;

  @Transactional
  public ClienteResponse criar(ClienteRequest request){
    String cpfLimpo = request.cpf().replaceAll("\\D","");

    if (clienteRepository.existsByCpf(cpfLimpo)){
      throw new RegraNegocioException("Já existe um cliente cadastrado com o CPF informado.");
    }
    if (clienteRepository.existsByEmail(request.email())){
      throw new RegraNegocioException("Já existe um cliente cadastrado com o e-mail informado.");
    }

    Cliente cliente = Cliente.builder()
            .nome(request.nome())
            .cpf(cpfLimpo)
            .email(request.email())
            .telefone(request.telefone())
            .ativo(true)
            .build();
    return ClienteResponse.fromEntity(clienteRepository.save(cliente));
  }

  @Transactional(readOnly = true)
  public ClienteResponse buscarPorId(UUID id){
    Cliente cliente = clienteRepository.findByIdAndAtivoTrue(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com o ID: " + id));
    return ClienteResponse.fromEntity(cliente);
  }

  @Transactional(readOnly = true)
  public boolean isClienteAtivo(UUID id){
    return clienteRepository.findByIdAndAtivoTrue(id).isPresent();
  }

  @Transactional(readOnly = true)
  public Page<ClienteResponse> listar(Pageable pageable){
    return clienteRepository.findAllByAtivoTrue(pageable)
            .map(ClienteResponse::fromEntity);
  }

  @Transactional
  public ClienteResponse atualizar(UUID id, ClienteRequest request){
    Cliente cliente = clienteRepository.findByIdAndAtivoTrue(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com o iD: " + id));

    String cpfLimpo = request.cpf().replaceAll("\\D", "");

    if (!cliente.getCpf().equals(cpfLimpo) && clienteRepository.existsByCpf(cpfLimpo)){
      throw new RegraNegocioException("CPF informado já está cadastrado para outro cliente.");
    }
    if (!cliente.getEmail().equalsIgnoreCase(request.email()) && clienteRepository.existsByEmail(request.email())){
      throw new RegraNegocioException("E-mail informado já está cadastrado para outro cliente.");
    }
    cliente.setNome(request.nome());
    cliente.setCpf(cpfLimpo);
    cliente.setEmail(request.email());
    cliente.setTelefone(request.telefone());
    return ClienteResponse.fromEntity(clienteRepository.save(cliente));
  }

  @Transactional
  public void deletar(UUID id){
    Cliente cliente = clienteRepository.findByIdAndAtivoTrue(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com o ID: " + id));
    cliente.setAtivo(false);
    clienteRepository.save(cliente);
  }
}
