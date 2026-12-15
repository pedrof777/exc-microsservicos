package br.com.pferreira.produto_service.repository;

import br.com.pferreira.produto_service.model.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

/**
 * @author Pedro Ferreira
 */

public interface IProdutoRepository extends MongoRepository<Produto, String> {

  boolean existsByCodigo(String codigo);
  Optional<Produto> findByIdAndAtivoTrue(String id);
  Optional<Produto> findByCodigoAndAtivoTrue(String codigo);
  Page<Produto> findAllByAtivoTrue(Pageable pageable);

}
