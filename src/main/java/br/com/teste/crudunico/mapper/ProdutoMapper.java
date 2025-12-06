package br.com.teste.crudunico.mapper;

import br.com.teste.crudunico.dto.produto.ProdutoRequestDTO;
import br.com.teste.crudunico.dto.produto.ProdutoResponseDTO;
import br.com.teste.crudunico.entity.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    Produto toEntity(ProdutoRequestDTO dto);

    ProdutoResponseDTO toResponseDTO(Produto produto);

    List<ProdutoResponseDTO> toResponseDTOList(List<Produto> produtos);

    // Nota: O método de update continua funcionando, pois o MapStruct
    // acessa os métodos de leitura (getters) do record.
    void updateEntityFromDto(ProdutoRequestDTO dto, @MappingTarget Produto entity);
}