package br.com.fiap.fordposvenda.controller;

import br.com.fiap.fordposvenda.model.CampanhaFidelidade;
import br.com.fiap.fordposvenda.service.CampanhaFidelidadeService;
import br.com.fiap.fordposvenda.service.CrudService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campanhas")
@Tag(name = "Campanhas", description = "CRUD de Campanhas")
public class CampanhaFidelidadeController extends CrudController<CampanhaFidelidade> {
    private final CampanhaFidelidadeService service;
    public CampanhaFidelidadeController(CampanhaFidelidadeService service) { this.service = service; }
    protected CrudService<CampanhaFidelidade> service() { return service; }
    protected String basePath() { return "/api/campanhas"; }
}
