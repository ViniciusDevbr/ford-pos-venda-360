package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public abstract class CrudService<T> {
    protected abstract JpaRepository<T, Long> repository();
    protected abstract String entityName();

    public List<T> listar() { return repository().findAll(); }
    public T buscarPorId(Long id) { return repository().findById(id).orElseThrow(() -> new ResourceNotFoundException(entityName()+" não encontrado(a) com id " + id)); }
    public T criar(T entity) { return repository().save(entity); }
    public T atualizar(Long id, T entity) { buscarPorId(id); return repository().save(entity); }
    public void excluir(Long id) { repository().delete(buscarPorId(id)); }
}
