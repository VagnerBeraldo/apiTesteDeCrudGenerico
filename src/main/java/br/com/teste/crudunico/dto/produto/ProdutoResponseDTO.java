package br.com.teste.crudunico.dto.produto;

public record ProdutoResponseDTO(
        Long id,
        String nome,
        Double preco,
        Integer estoque
) {}