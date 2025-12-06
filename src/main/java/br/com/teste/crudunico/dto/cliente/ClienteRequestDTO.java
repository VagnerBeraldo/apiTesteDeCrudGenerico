package br.com.teste.crudunico.dto.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClienteRequestDTO(
        @NotNull(message = "O nome é obrigatório")
        @Size(min = 3, max = 100)
        String nome,

        @NotNull(message = "O email é obrigatório")
        @Email(message = "O email deve ser válido.")
        String email
) {}

