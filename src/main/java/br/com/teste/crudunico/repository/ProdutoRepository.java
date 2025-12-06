package br.com.teste.crudunico.repository;


import br.com.teste.crudunico.entity.Produto;
import java.util.List;

public interface ProdutoRepository extends BaseRepository<Produto, Long> {

    List<Produto> findByEstoqueLessThan(Integer estoqueMinimo);
}


