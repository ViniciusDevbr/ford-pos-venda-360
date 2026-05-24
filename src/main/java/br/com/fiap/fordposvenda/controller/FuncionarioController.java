package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.model.Funcionario;
import br.com.fiap.fordposvenda.service.FuncionarioService;
import br.com.fiap.fordposvenda.service.CrudService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/funcionarios")
@Tag(name = "Funcionarios", description = "CRUD de Funcionarios")
public class FuncionarioController extends CrudController<Funcionario> {
    private final FuncionarioService service;
    public FuncionarioController(FuncionarioService service) { this.service = service; }
    protected CrudService<Funcionario> service() { return service; }
    protected String basePath() { return "/api/funcionarios"; }
}
