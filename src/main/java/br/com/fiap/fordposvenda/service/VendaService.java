package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.model.Venda;
import br.com.fiap.fordposvenda.repository.VendaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class VendaService extends CrudService<Venda> {
    private final VendaRepository repository;
    public VendaService(VendaRepository repository) { this.repository = repository; }
    protected JpaRepository<Venda, Long> repository() { return repository; }
    protected String entityName() { return "Venda"; }
}
