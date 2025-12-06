package br.com.teste.crudunico.mapper;

import br.com.teste.crudunico.dto.itempedido.ItemPedidoDTO;
import br.com.teste.crudunico.entity.ItemPedido;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ItemPedidoMapper {

    ItemPedido toEntity(ItemPedidoDTO dto);

    ItemPedidoDTO toDto(ItemPedido item);
}