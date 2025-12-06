package br.com.teste.crudunico.mapper;

import br.com.teste.crudunico.dto.cliente.ClienteSimplesDTO;
import br.com.teste.crudunico.dto.pedido.PedidoRequestDTO;
import br.com.teste.crudunico.dto.pedido.PedidoResponseDTO;
import br.com.teste.crudunico.entity.Cliente;
import br.com.teste.crudunico.entity.Pedido;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import java.util.List;

@Mapper(componentModel = "spring", uses = {ItemPedidoMapper.class})
public interface PedidoMapper {

    @Mapping(target = "id", ignore = true) // ID é gerado pelo banco
    @Mapping(target = "dataPedido", ignore = true) // dataPedido é gerada pelo Service/Entidade
    @Mapping(target = "cliente", ignore = true) // O Service irá buscar e setar o Cliente

    Pedido toEntity(PedidoRequestDTO dto);


    PedidoResponseDTO toResponseDTO(Pedido pedido);

    List<PedidoResponseDTO> toResponseDTOList(List<Pedido> pedidos);


    ClienteSimplesDTO toClienteSimplesDTO(Cliente cliente);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataPedido", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    void updateEntityFromDto(PedidoRequestDTO dto, @MappingTarget Pedido entity);
}