package br.com.teste.crudunico.mapper;

import br.com.teste.crudunico.dto.cliente.ClienteRequestDTO;
import br.com.teste.crudunico.dto.cliente.ClienteResponseDTO;
import br.com.teste.crudunico.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import java.util.List;

@Mapper(componentModel = "spring") // Torna o Mapper um Spring Bean injetável
public interface ClienteMapper {

    Cliente toEntity(ClienteRequestDTO dto);

    ClienteResponseDTO toResponseDTO(Cliente cliente);

    List<ClienteResponseDTO> toResponseDTOList(List<Cliente> clientes);

    void updateEntityFromDto(ClienteRequestDTO dto, @MappingTarget Cliente entity);
}