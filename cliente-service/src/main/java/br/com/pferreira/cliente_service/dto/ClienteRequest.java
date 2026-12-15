package br.com.pferreira.cliente_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

/**
 * @author Pedro Ferreira
 */

public record ClienteRequest(
        @NotBlank(message = "O nome é obrigatório")
        @Size(min = 3, max = 150, message = " O nome deve ter entre 3 e 150 caracteres")
        String nome,

        @NotBlank(message = "O CPF é obrigatório")
        @CPF(message = "CPF inválido")
        String cpf,

        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Email inválido")
        String email,

        @Pattern(regexp = "^\\d{10,11}$", message = "O telfone deve conter apenas números e ter entre (10 e 11 dígitos)")
        String telefone
) {}
