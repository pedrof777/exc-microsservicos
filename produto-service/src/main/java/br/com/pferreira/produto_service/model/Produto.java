package br.com.pferreira.produto_service.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Pedro Ferreira
 */

@Document(collection = "tb_produtos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {

  @Id
  private String id;

  @Indexed(unique = true)
  private String codigo;

  private String nome;

  private String descricao;

  private BigDecimal preco;

  private Integer quantidadeEstoque;

  @Builder.Default
  private Boolean ativo = true;

  @CreatedDate
  private LocalDateTime criadoEm;
}
