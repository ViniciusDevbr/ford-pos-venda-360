package br.com.fiap.fordposvenda.service;

import br.com.fiap.fordposvenda.model.Funcionario;
import br.com.fiap.fordposvenda.repository.FuncionarioRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class FuncionarioService extends CrudService<Funcionario> {
    private final FuncionarioRepository repository;
    public FuncionarioService(FuncionarioRepository repository) { this.repository = repository; }
    protected JpaRepository<Funcionario, Long> repository() { return repository; }
    protected String entityName() { return "Funcionario"; }
}
