package br.com.pferreira.produto_service.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * @author Pedro Ferreira
 */

public record ProdutoRequest(
        @NotBlank(message = "O código do produto é obrigatório")
        @Size(min = 2, max = 50, message = "O código deve ter entre 2 e 50 caracteres")
        String codigo,

        @NotBlank(message = "O nome do produto é obrigatório")
        @Size(min = 3, max = 150, message = "O nome deve ter entre 3 e 150 caracteres")
        String nome,

        @Size(max = 500, message = "A descrição não pode ultrapassar 500 caracteres")
        String descricao,

        @NotNull(message = "O preço é obrigatório")
        @Positive(message = "O preço deve ser maior que zero")
        BigDecimal preco,

        @NotNull(message = "A quantidade em estoque é obrigatória ")
        @PositiveOrZero(message = "A quantidade em estoque não pode ser negativa")
        Integer quantidadeEstoque
) {}
