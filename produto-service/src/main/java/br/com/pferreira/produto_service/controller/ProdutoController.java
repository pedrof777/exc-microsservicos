package br.com.pferreira.produto_service.controller;

import br.com.pferreira.produto_service.dto.ProdutoRequest;
import br.com.pferreira.produto_service.dto.ProdutoResponse;
import br.com.pferreira.produto_service.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * @author Pedro Ferreira
 */

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

  private final ProdutoService service;

  @PostMapping
  public ResponseEntity<ProdutoResponse> criar(@RequestBody @Valid ProdutoRequest request, UriComponentsBuilder uriBuilder) {
    ProdutoResponse response = service.criar(request);
    URI uri = uriBuilder.path("/produtos/{id}").buildAndExpand(response.id()).toUri();
    return ResponseEntity.created(uri).body(response);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProdutoResponse> buscarPorId(@PathVariable String id) {
    return ResponseEntity.ok(service.buscarPorId(id));
  }

  @GetMapping("/codigo/{codigo}")
  public ResponseEntity<ProdutoResponse> buscarPorCodigo(@PathVariable String codigo) {
    return ResponseEntity.ok(service.buscarPorCodigo(codigo));
  }

  @GetMapping
  public ResponseEntity<Page<ProdutoResponse>> listar(@PageableDefault(size = 10, sort = "nome") Pageable pageable) {
    return ResponseEntity.ok(service.listar(pageable));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProdutoResponse> atualizar(@PathVariable String id, @RequestBody @Valid ProdutoRequest request) {
    return ResponseEntity.ok(service.atualizar(id, request));
  }

  @PatchMapping("/codigo/{codigo}/baixar-estoque")
  public ResponseEntity<Void> baixarEstoque(@PathVariable String codigo, @RequestParam Integer quantidade) {
    service.baixarEstoque(codigo, quantidade);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletar(@PathVariable String id) {
    service.deletar(id);
    return ResponseEntity.noContent().build();
  }
}
