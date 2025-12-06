package br.com.teste.crudunico.dto.produto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProdutoRequestDTO(
        @NotNull(message = "O produto é obrigatório")
        @Size(min = 3, max = 100)
        String nome,

        @NotNull(message = "O preço é obrigatório")
        @Positive(message = "O preço deve ser maior que zero")
        Double preco,

        @NotNull(message = "O estoque é obrigatório")
        @Min(value = 1)
        Integer estoque
) {}

