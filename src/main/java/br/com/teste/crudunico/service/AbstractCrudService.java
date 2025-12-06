package br.com.teste.crudunico.service;

import br.com.teste.crudunico.repository.BaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;

public abstract class AbstractCrudService<T, ID extends Serializable> {

    private final BaseRepository<T, ID> repository;

    public AbstractCrudService(BaseRepository<T, ID> repository) {
        this.repository = repository;
    }

    // --- Métodos CRUD Reutilizáveis ---

    public T salvar(T entity) {
        return repository.save(entity);
    }

    public Optional<T> buscarPorId(ID id) {
        return repository.findById(id);
    }

    public List<T> buscarTodos() {
        return repository.findAll();
    }

    public Page<T> buscarTodos(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public void deletarPorId(ID id) {
        repository.deleteById(id);
    }

    public boolean existe(ID id) {
        return repository.existsById(id);
    }
}