package br.com.teste.crudunico.controller;

import br.com.teste.crudunico.dto.cliente.ClienteRequestDTO;
import br.com.teste.crudunico.dto.cliente.ClienteResponseDTO;
import br.com.teste.crudunico.entity.Cliente;
import br.com.teste.crudunico.mapper.ClienteMapper;
import br.com.teste.crudunico.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;
    private final ClienteMapper clienteMapper;

    public ClienteController(ClienteService clienteService, ClienteMapper clienteMapper) {
        this.clienteService = clienteService;
        this.clienteMapper = clienteMapper;
    }

    // --- Métodos CRUD Herdados (Reutilizados) ---
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> criarCliente(@Valid @RequestBody ClienteRequestDTO dto) {

        Cliente cliente = clienteMapper.toEntity(dto);

        Cliente novoCliente = clienteService.salvar(cliente);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novoCliente.getId())
                .toUri();

        ClienteResponseDTO responseDTO = clienteMapper.toResponseDTO(novoCliente);

        return ResponseEntity.created(location).body(responseDTO);
    }



    @GetMapping
    public ResponseEntity<List<Cliente>> buscarTodos() {

        return ResponseEntity.ok(clienteService.buscarTodos());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {

        return clienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {

        if (!clienteService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        cliente.setId(id);
        Cliente clienteAtualizado = clienteService.salvar(cliente); // Método 'salvar' (funciona como Update)
        return ResponseEntity.ok(clienteAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {

        if (!clienteService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        clienteService.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/email")
    public ResponseEntity<Cliente> buscarPorEmail(@RequestParam("valor") String email) {

        return clienteService.buscarPorEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}