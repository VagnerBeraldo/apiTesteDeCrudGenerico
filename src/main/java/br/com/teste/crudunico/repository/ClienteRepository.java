package br.com.teste.crudunico.repository;

import br.com.teste.crudunico.entity.Cliente;
import java.util.Optional;

public interface ClienteRepository extends BaseRepository<Cliente, Long> {

    Optional<Cliente> findByEmail(String email);
}

