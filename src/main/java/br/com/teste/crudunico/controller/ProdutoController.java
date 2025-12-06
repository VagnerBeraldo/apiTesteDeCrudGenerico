package br.com.teste.crudunico.controller;

import br.com.teste.crudunico.entity.Produto;
import br.com.teste.crudunico.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }


    @PostMapping
    public ResponseEntity<Produto> criarProduto(@Valid @RequestBody Produto produto) {

        Produto novoProduto = produtoService.salvar(produto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novoProduto.getId())
                .toUri();

        return ResponseEntity.created(location).body(novoProduto);
    }


    @GetMapping
    public ResponseEntity<List<Produto>> buscarTodos() {
        return ResponseEntity.ok(produtoService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(@PathVariable Long id, @RequestBody Produto produto) {
        if (!produtoService.existe(id)) {
            return ResponseEntity.notFound().build();
        }

        produto.setId(id);

        Produto produtoAtualizado = produtoService.salvar(produto);

        return ResponseEntity.ok(produtoAtualizado);
    }


    @PatchMapping("/{id}/estoque")
    public ResponseEntity<Produto> adicionarEstoque(@PathVariable Long id, @RequestParam Integer quantidade) {

         return produtoService.adicionarEstoque(id, quantidade)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        if (!produtoService.existe(id)) {
            return ResponseEntity.notFound().build();
        }

        produtoService.deletarPorId(id);

        return ResponseEntity.noContent().build();
    }
}