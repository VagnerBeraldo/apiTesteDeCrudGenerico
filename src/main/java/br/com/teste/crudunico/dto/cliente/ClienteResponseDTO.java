package br.com.teste.crudunico.dto.cliente;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String email
) {}