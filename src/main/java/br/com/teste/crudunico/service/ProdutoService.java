package br.com.teste.crudunico.service;

import br.com.teste.crudunico.entity.Produto;
import br.com.teste.crudunico.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService extends AbstractCrudService<Produto, Long> {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository repository) {
        super(repository);
        this.produtoRepository = repository;
    }

    public List<Produto> listarProdutosComEstoqueBaixo(Integer limite) {
        return produtoRepository.findByEstoqueLessThan(limite);
    }

    public Optional<Produto> adicionarEstoque(Long id, Integer quantidade) {
        return buscarPorId(id).map(produto -> {
            produto.setEstoque(produto.getEstoque() + quantidade);
            return salvar(produto);
        });
    }
}

