package br.com.teste.crudunico.controller;

import br.com.teste.crudunico.dto.pedido.PedidoRequestDTO;
import br.com.teste.crudunico.dto.pedido.PedidoResponseDTO;
import br.com.teste.crudunico.entity.Pedido;
import br.com.teste.crudunico.mapper.PedidoMapper;
import br.com.teste.crudunico.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoMapper pedidoMapper;

    public PedidoController(PedidoService pedidoService, PedidoMapper pedidoMapper) {
        this.pedidoService = pedidoService;
        this.pedidoMapper = pedidoMapper;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> criarPedido(@Valid @RequestBody PedidoRequestDTO dto) {

        Pedido novoPedido = pedidoService.salvar(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novoPedido.getId())
                .toUri();

        PedidoResponseDTO responseDTO = pedidoMapper.toResponseDTO(novoPedido);

        return ResponseEntity.created(location).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> buscarTodos() {
        List<Pedido> pedidos = pedidoService.buscarTodos();

        List<PedidoResponseDTO> responseDTOs = pedidoMapper.toResponseDTOList(pedidos);

        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(@PathVariable Long id) {
        return pedidoService.buscarPorId(id)
                // Mapeia a Entidade para o DTO
                .map(pedidoMapper::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> atualizarPedido(@PathVariable Long id,
                                                             @Valid @RequestBody PedidoRequestDTO dto) {

        return pedidoService.buscarPorId(id)
                .map(pedidoExistente -> {

                    pedidoMapper.updateEntityFromDto(dto, pedidoExistente);

                    Pedido pedidoAtualizado = pedidoService.salvarAtualizacao(pedidoExistente);

                    return ResponseEntity.ok(pedidoMapper.toResponseDTO(pedidoAtualizado));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPedido(@PathVariable Long id) {
        if (!pedidoService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        pedidoService.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }
}