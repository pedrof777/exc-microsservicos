package br.com.pferreira.cliente_service.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author Pedro Ferreira
 */

@Entity
@Table(name = "tb_clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false, length = 150)
  private String nome;

  @Column(nullable = false, unique = true, length = 11)
  private String cpf;

  @Column(nullable = false, unique = true, length = 150)
  private String email;

  @Column(length = 20)
  private String telefone;

  @Column(nullable = false)
  @Builder.Default
  private Boolean ativo = true;

  @CreationTimestamp
  @Column(name = "criado_em", nullable = false, updatable = false)
  private LocalDateTime criadoEm;
}
