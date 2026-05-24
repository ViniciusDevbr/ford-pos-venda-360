package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.model.Atendimento;
import br.com.fiap.fordposvenda.service.AtendimentoService;
import br.com.fiap.fordposvenda.service.CrudService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/atendimentos")
@Tag(name = "Atendimentos", description = "CRUD de Atendimentos")
public class AtendimentoController extends CrudController<Atendimento> {
    private final AtendimentoService service;
    public AtendimentoController(AtendimentoService service) { this.service = service; }
    protected CrudService<Atendimento> service() { return service; }
    protected String basePath() { return "/api/atendimentos"; }
}
