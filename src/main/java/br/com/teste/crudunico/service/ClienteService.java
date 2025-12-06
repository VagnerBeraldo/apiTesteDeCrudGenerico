package br.com.teste.crudunico.service;

import br.com.teste.crudunico.entity.Cliente;
import br.com.teste.crudunico.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ClienteService extends AbstractCrudService<Cliente, Long> {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository repository) {
        super(repository);
        this.clienteRepository = repository;
    }

    // --- Lógica Específica de Cliente ---
    public Optional<Cliente> buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email);
    }
}

