package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.model.Revisao;
import br.com.fiap.fordposvenda.repository.RevisaoRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class RevisaoService extends CrudService<Revisao> {
    private final RevisaoRepository repository;
    public RevisaoService(RevisaoRepository repository) { this.repository = repository; }
    protected JpaRepository<Revisao, Long> repository() { return repository; }
    protected String entityName() { return "Revisao"; }
}
