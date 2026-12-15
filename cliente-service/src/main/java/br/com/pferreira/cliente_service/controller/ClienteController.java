package br.com.pferreira.cliente_service.controller;

import br.com.pferreira.cliente_service.dto.ClienteRequest;
import br.com.pferreira.cliente_service.dto.ClienteResponse;
import br.com.pferreira.cliente_service.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

/**
 * @author Pedro Ferreira
 */

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

  private final ClienteService clienteService;

  @PostMapping
  public ResponseEntity<ClienteResponse> criar(@RequestBody @Valid ClienteRequest clienteRequest, UriComponentsBuilder uriBuilder){
    ClienteResponse clienteResponse = clienteService.criar(clienteRequest);
    URI uri = uriBuilder.path("/clientes/{id}").buildAndExpand(clienteResponse.id()).toUri();
    return ResponseEntity.created(uri).body(clienteResponse);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ClienteResponse> buscarPorId(@PathVariable UUID id){
    return ResponseEntity.ok(clienteService.buscarPorId(id));
  }

  @GetMapping("/isAtivo/{id}")
  public ResponseEntity<Boolean> isAtivo(@PathVariable UUID id){
    return ResponseEntity.ok(clienteService.isClienteAtivo(id));
  }

  @GetMapping
  public ResponseEntity<Page<ClienteResponse>> listar(@PageableDefault(sort = "nome")Pageable pageable){
    return ResponseEntity.ok(clienteService.listar(pageable));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ClienteResponse> atualizar(@PathVariable UUID id, @RequestBody @Valid ClienteRequest clienteRequest){
    return ResponseEntity.ok(clienteService.atualizar(id, clienteRequest));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletar(@PathVariable UUID id){
    clienteService.deletar(id);
    return ResponseEntity.noContent().build();
  }
}
