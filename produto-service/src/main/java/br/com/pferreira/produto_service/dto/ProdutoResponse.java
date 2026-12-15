package br.com.pferreira.produto_service.dto;

import br.com.pferreira.produto_service.model.Produto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Pedro Ferreira
 */

public record ProdutoResponse(
        String id,
        String codigo,
        String nome,
        String descricao,
        BigDecimal preco,
        Integer quantidadeProduto,
        LocalDateTime criadoEm
) {

  public static ProdutoResponse fromEntity(Produto produto){
    return new ProdutoResponse(
            produto.getId(),
            produto.getCodigo(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getQuantidadeEstoque(),
            produto.getCriadoEm()
    );
  }
}
