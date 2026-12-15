package br.com.pferreira.produto_service.service;

import br.com.pferreira.produto_service.dto.ProdutoRequest;
import br.com.pferreira.produto_service.dto.ProdutoResponse;
import br.com.pferreira.produto_service.exception.RecursoNaoEncontradoException;
import br.com.pferreira.produto_service.exception.RegraNegocioException;
import br.com.pferreira.produto_service.model.Produto;
import br.com.pferreira.produto_service.repository.IProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * @author Pedro Ferreira
 */

@Service
@RequiredArgsConstructor
public class ProdutoService {

  private final IProdutoRepository repository;

  public ProdutoResponse criar(ProdutoRequest request) {
    String codigoNormalizado = request.codigo().trim().toUpperCase();

    if (repository.existsByCodigo(codigoNormalizado)) {
      throw new RegraNegocioException("Já existe um produto cadastrado com o código: " + codigoNormalizado);
    }

    Produto produto = Produto.builder()
            .codigo(codigoNormalizado)
            .nome(request.nome())
            .descricao(request.descricao())
            .preco(request.preco())
            .quantidadeEstoque(request.quantidadeEstoque())
            .ativo(true)
            .build();

    return ProdutoResponse.fromEntity(repository.save(produto));
  }

  public ProdutoResponse buscarPorId(String id) {
    Produto produto = repository.findByIdAndAtivoTrue(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com o ID: " + id));
    return ProdutoResponse.fromEntity(produto);
  }

  public ProdutoResponse buscarPorCodigo(String codigo) {
    String codigoNormalizado = codigo.trim().toUpperCase();
    Produto produto = repository.findByCodigoAndAtivoTrue(codigoNormalizado)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com o código: " + codigoNormalizado));
    return ProdutoResponse.fromEntity(produto);
  }

  public Page<ProdutoResponse> listar(Pageable pageable) {
    return repository.findAllByAtivoTrue(pageable)
            .map(ProdutoResponse::fromEntity);
  }

  public ProdutoResponse atualizar(String id, ProdutoRequest request) {
    Produto produto = repository.findByIdAndAtivoTrue(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com o ID: " + id));

    String codigoNormalizado = request.codigo().trim().toUpperCase();

    if (!produto.getCodigo().equals(codigoNormalizado) && repository.existsByCodigo(codigoNormalizado)) {
      throw new RegraNegocioException("Código já utilizado por outro produto: " + codigoNormalizado);
    }

    produto.setCodigo(codigoNormalizado);
    produto.setNome(request.nome());
    produto.setDescricao(request.descricao());
    produto.setPreco(request.preco());
    produto.setQuantidadeEstoque(request.quantidadeEstoque());

    return ProdutoResponse.fromEntity(repository.save(produto));
  }

  public void baixarEstoque(String codigo, Integer quantidade) {
    if (quantidade == null || quantidade <= 0) {
      throw new RegraNegocioException("A quantidade para baixa deve ser maior que zero.");
    }

    String codigoNormalizado = codigo.trim().toUpperCase();
    Produto produto = repository.findByCodigoAndAtivoTrue(codigoNormalizado)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com o código: " + codigoNormalizado));

    if (produto.getQuantidadeEstoque() < quantidade) {
      throw new RegraNegocioException("Estoque insuficiente para o produto " + codigoNormalizado + ". Disponível: " + produto.getQuantidadeEstoque());
    }

    produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
    repository.save(produto);
  }

  public void deletar(String id) {
    Produto produto = repository.findByIdAndAtivoTrue(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com o ID: " + id));
    produto.setAtivo(false);
    repository.save(produto);
  }
}