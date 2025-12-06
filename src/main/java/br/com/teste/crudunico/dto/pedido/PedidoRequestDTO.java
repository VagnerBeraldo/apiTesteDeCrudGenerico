package br.com.teste.crudunico.dto.pedido;

import br.com.teste.crudunico.dto.itempedido.ItemPedidoDTO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record PedidoRequestDTO(

        @NotNull(message = "O ID do cliente é obrigatório")
        Long clienteId,

        @NotEmpty(message = "O pedido deve conter pelo menos um item")
        List<ItemPedidoDTO> itens

) {}