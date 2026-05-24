package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.model.Atendimento;
import br.com.fiap.fordposvenda.repository.AtendimentoRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AtendimentoService extends CrudService<Atendimento> {
    private final AtendimentoRepository repository;
    public AtendimentoService(AtendimentoRepository repository) { this.repository = repository; }
    protected JpaRepository<Atendimento, Long> repository() { return repository; }
    protected String entityName() { return "Atendimento"; }
}
