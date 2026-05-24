package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.service.CrudService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

public abstract class CrudController<T> {
    protected abstract CrudService<T> service();
    protected abstract String basePath();

    @GetMapping
    public List<T> listar() { return service().listar(); }

    @GetMapping("/{id}")
    public T buscarPorId(@PathVariable Long id) { return service().buscarPorId(id); }

    @PostMapping
    public ResponseEntity<T> criar(@Valid @RequestBody T entity) {
        T salvo = service().criar(entity);
        return ResponseEntity.created(URI.create(basePath())).body(salvo);
    }

    @PutMapping("/{id}")
    public T atualizar(@PathVariable Long id, @Valid @RequestBody T entity) { return service().atualizar(id, entity); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) { service().excluir(id); return ResponseEntity.noContent().build(); }
}
