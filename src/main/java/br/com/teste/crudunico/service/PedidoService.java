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

        // 1. BUSCA O CLIENTE E LANÇA EXCEÇÃO SE NÃO ENCONTRADO
        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new NoSuchElementException("Cliente com ID " + dto.clienteId() + " não encontrado."));

        // 2. CONVERTE DTO PARA ENTIDADE (Mapeia a lista de itens)
        Pedido pedido = pedidoMapper.toEntity(dto);

        // 3. DEFINE A ENTIDADE CLIENTE COMPLETA (CORREÇÃO/REINSERÇÃO)
        pedido.setCliente(cliente);

        // 4. PREENCHE OS PREÇOS DOS PRODUTOS (LÓGICA DE NEGÓCIO)
        if (pedido.getItens() != null) {
            for (ItemPedido item : pedido.getItens()) {

                // Busca o Produto real no BD (Necessário para obter o preço e validar a existência)
                // Assumimos que o ItemPedido tem o método getProdutoId()
                Produto produto = produtoRepository.findById(item.getProdutoId())
                        .orElseThrow(() -> new NoSuchElementException("Produto com ID " + item.getProdutoId() + " não encontrado."));

                // Define o preço no item do pedido, essencial para o cálculo
                item.setPrecoUnitario(produto.getPreco());

                // Se a entidade ItemPedido tiver o campo Produto, defina aqui:
                // item.setProduto(produto);
            }
        }

        // 5. CALCULA O VALOR TOTAL (AGORA COM TODOS OS PREÇOS DEFINIDOS)
        pedido.setValorTotal(calcularValorTotal(pedido));

        // 6. SALVA A ENTIDADE
        // Como o objeto Pedido tem o ID=null, ele fará um INSERT
        return pedidoRepository.save(pedido);
    }


    // PedidoService.java

    @Transactional
    public Pedido salvarAtualizacao(Pedido pedido) {

        // 1. RE-BUSCAR E PREENCHER OS PREÇOS DOS PRODUTOS
        if (pedido.getItens() != null) {
            for (ItemPedido item : pedido.getItens()) {

                // Busca o preço atualizado do Produto
                Produto produto = produtoRepository.findById(item.getProdutoId())
                        .orElseThrow(() -> new NoSuchElementException("Produto com ID " + item.getProdutoId() + " não encontrado."));

                // Define o preço no item do pedido, garantindo que não seja null
                item.setPrecoUnitario(produto.getPreco());
            }
        }

        // 2. Recalcula o Valor Total
        pedido.setValorTotal(calcularValorTotal(pedido));

        // 3. Salva a Entidade (Update)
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