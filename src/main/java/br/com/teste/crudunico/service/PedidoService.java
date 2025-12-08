package br.com.teste.crudunico.service;

import br.com.teste.crudunico.dto.pedido.PedidoRequestDTO;
import br.com.teste.crudunico.entity.Cliente;
import br.com.teste.crudunico.entity.ItemPedido;
import br.com.teste.crudunico.entity.Pedido;
import br.com.teste.crudunico.entity.Produto;
import br.com.teste.crudunico.mapper.PedidoMapper;
import br.com.teste.crudunico.repository.PedidoRepository;
import br.com.teste.crudunico.repository.ClienteRepository;
import br.com.teste.crudunico.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PedidoService extends AbstractCrudService<Pedido, Long> {

    private final PedidoMapper pedidoMapper;
    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository repository, PedidoMapper pedidoMapper,
                         ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        super(repository);
        this.pedidoMapper = pedidoMapper;
        this.clienteRepository = clienteRepository;
        this.pedidoRepository = repository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Pedido salvar(PedidoRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new NoSuchElementException("Cliente com ID " + dto.clienteId() + " não encontrado."));

        Pedido pedido = pedidoMapper.toEntity(dto);

        pedido.setCliente(cliente);


        if (pedido.getItens() != null) {
            for (ItemPedido item : pedido.getItens()) {

                Produto produto = produtoRepository.findById(item.getProdutoId())
                        .orElseThrow(() -> new NoSuchElementException("Produto com ID " + item.getProdutoId() + " não encontrado."));

                item.setPrecoUnitario(produto.getPreco());
            }
        }

        pedido.setValorTotal(calcularValorTotal(pedido));

        return pedidoRepository.save(pedido);
    }


    @Transactional
    public Pedido salvarAtualizacao(Pedido pedido) {

        if (pedido.getItens() != null) {
            for (ItemPedido item : pedido.getItens()) {

                Produto produto = produtoRepository.findById(item.getProdutoId())
                        .orElseThrow(() -> new NoSuchElementException("Produto com ID " + item.getProdutoId() + " não encontrado."));

                item.setPrecoUnitario(produto.getPreco());
            }
        }

        pedido.setValorTotal(calcularValorTotal(pedido));

        return pedidoRepository.save(pedido);
    }

    public Double calcularValorTotal(Pedido pedido) {
        if (pedido.getItens() != null) {

            double total = pedido.getItens().stream()
                    .mapToDouble(ItemPedido::getSubtotal)
                    .sum();
            return total;
        }
        return 0.0;
    }


    public List<Pedido> buscarPedidosPorCliente(Cliente cliente) {
        return pedidoRepository.findByCliente(cliente);
    }

}
