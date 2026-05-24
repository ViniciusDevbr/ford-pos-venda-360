package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.model.Revisao;
import br.com.fiap.fordposvenda.service.RevisaoService;
import br.com.fiap.fordposvenda.service.CrudService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/revisoes")
@Tag(name = "Revisões", description = "CRUD de Revisões")
public class RevisaoController extends CrudController<Revisao> {
    private final RevisaoService service;
    public RevisaoController(RevisaoService service) { this.service = service; }
    protected CrudService<Revisao> service() { return service; }
    protected String basePath() { return "/api/revisoes"; }
}
