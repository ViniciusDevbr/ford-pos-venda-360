package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.model.CampanhaFidelidade;
import br.com.fiap.fordposvenda.repository.CampanhaFidelidadeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CampanhaFidelidadeService extends CrudService<CampanhaFidelidade> {
    private final CampanhaFidelidadeRepository repository;
    public CampanhaFidelidadeService(CampanhaFidelidadeRepository repository) { this.repository = repository; }
    protected JpaRepository<CampanhaFidelidade, Long> repository() { return repository; }
    protected String entityName() { return "CampanhaFidelidade"; }
}
