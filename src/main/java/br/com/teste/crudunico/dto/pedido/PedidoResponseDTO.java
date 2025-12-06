package br.com.teste.crudunico.dto.pedido;

import br.com.teste.crudunico.dto.cliente.ClienteSimplesDTO;
import br.com.teste.crudunico.dto.itempedido.ItemPedidoDTO;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponseDTO(
        Long id,
        LocalDateTime dataPedido,

        // Usa o DTO Simples para não expor todos os campos do Cliente
        ClienteSimplesDTO cliente,

        List<ItemPedidoDTO> itens,

        Double valorTotal
) {}