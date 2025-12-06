package br.com.teste.crudunico.repository;

import br.com.teste.crudunico.entity.Cliente;
import br.com.teste.crudunico.entity.Pedido;
import java.util.List;

public interface PedidoRepository extends BaseRepository<Pedido, Long> {
    List<Pedido> findByCliente(Cliente cliente);
}